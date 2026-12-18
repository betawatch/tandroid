// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ct extends e implements r18 {
    public bn9 a;
    public bt b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public ct() {
        super(null);
        this.c = false;
        this.e = -3;
        this.f = new ArrayList();
        this.h = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(on6.M0(2131754128, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.a = bn9Var;
        bn9Var.y1();
        this.a.setLayoutManager(new zs((byte) 0, b, 0 == true ? 1 : 0));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        bn9 bn9Var2 = this.a;
        bt btVar = new bt(this);
        this.b = btVar;
        bn9Var2.setAdapter(btVar);
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.a.setItemAnimator(pg3Var);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 3));
        getContactsController().B();
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
        this.d = globalPrivacySettings;
        if (globalPrivacySettings == null) {
            this.d = new TLRPC.TL_globalPrivacySettings();
        }
        g0(false);
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v18.m0) {
            if (i == v18.P2) {
                g0(true);
                return;
            }
            return;
        }
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
        this.d = globalPrivacySettings;
        if (globalPrivacySettings == null) {
            this.d = new TLRPC.TL_globalPrivacySettings();
        }
        if (this.a != null) {
            for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                View childAt = this.a.getChildAt(i3);
                this.a.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    ArrayList arrayList = this.h;
                    if (U < arrayList.size()) {
                        byte b = ((at) arrayList.get(U)).d;
                        if (b == 1) {
                            ((f3c) childAt).setChecked(this.d.keep_archived_unmuted);
                        } else if (b == 4) {
                            ((f3c) childAt).setChecked(this.d.keep_archived_folders);
                        } else if (b == 7) {
                            ((f3c) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                        }
                    }
                }
            }
        }
        this.c = false;
    }

    public final void g0(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new at(0, 0, on6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new at(1, 1, on6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new at(2, 2, on6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().T0().size() > 1) {
            arrayList2.add(new at(0, 3, on6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new at(1, 4, on6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new at(2, 5, on6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new at(0, 6, on6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new at(1, 7, on6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new at(2, 8, on6.N0("ArchiveAndMuteInfo")));
        bt btVar = this.b;
        if (btVar == null) {
            return;
        }
        if (z) {
            btVar.E(arrayList, arrayList2);
        } else {
            btVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.m0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.m0);
        super.onFragmentDestroy();
        if (this.c) {
            TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
            setglobalprivacysettings.settings = this.d;
            getConnectionsManager().sendRequest(setglobalprivacysettings, new hi2((byte) 0));
            this.c = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
