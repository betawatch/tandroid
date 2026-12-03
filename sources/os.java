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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class os extends e implements zr7 {
    public lc9 a;
    public ns b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public os() {
        super(null);
        this.c = false;
        this.e = -3;
        this.f = new ArrayList();
        this.h = new ArrayList();
    }

    public final void Z(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new ms(0, 0, of6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new ms(1, 1, of6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new ms(2, 2, of6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().T0().size() > 1) {
            arrayList2.add(new ms(0, 3, of6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new ms(1, 4, of6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new ms(2, 5, of6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new ms(0, 6, of6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new ms(1, 7, of6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new ms(2, 8, of6.N0("ArchiveAndMuteInfo")));
        ns nsVar = this.b;
        if (nsVar == null) {
            return;
        }
        if (z) {
            nsVar.E(arrayList, arrayList2);
        } else {
            nsVar.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(of6.M0(2131754128, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        lc9 lc9Var = new lc9(context, null);
        this.a = lc9Var;
        lc9Var.y1();
        this.a.setLayoutManager(new ls((byte) 0, b, 0 == true ? 1 : 0));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        lc9 lc9Var2 = this.a;
        ns nsVar = new ns(this);
        this.b = nsVar;
        lc9Var2.setAdapter(nsVar);
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.a.setItemAnimator(yd3Var);
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 3));
        getContactsController().B();
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
        this.d = globalPrivacySettings;
        if (globalPrivacySettings == null) {
            this.d = new TLRPC.TL_globalPrivacySettings();
        }
        Z(false);
        return this.fragmentView;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ds7.k0) {
            if (i == ds7.N2) {
                Z(true);
                return;
            }
            return;
        }
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
        this.d = globalPrivacySettings;
        if (globalPrivacySettings == null) {
            this.d = new TLRPC.TL_globalPrivacySettings();
        }
        if (this.a != null) {
            for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                View childAt = this.a.getChildAt(i3);
                this.a.getClass();
                int S = RecyclerView.S(childAt);
                if (S >= 0) {
                    ArrayList arrayList = this.h;
                    if (S < arrayList.size()) {
                        byte b = ((ms) arrayList.get(S)).d;
                        if (b == 1) {
                            ((tqb) childAt).setChecked(this.d.keep_archived_unmuted);
                        } else if (b == 4) {
                            ((tqb) childAt).setChecked(this.d.keep_archived_folders);
                        } else if (b == 7) {
                            ((tqb) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                        }
                    }
                }
            }
        }
        this.c = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ds7.k0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.k0);
        super.onFragmentDestroy();
        if (this.c) {
            TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
            setglobalprivacysettings.settings = this.d;
            getConnectionsManager().sendRequest(setglobalprivacysettings, new ng2((byte) 0));
            this.c = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
