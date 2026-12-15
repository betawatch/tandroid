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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bt extends e implements qv7 {
    public gg9 a;
    public at b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public bt() {
        super(null);
        this.c = false;
        this.e = -3;
        this.f = new ArrayList();
        this.h = new ArrayList();
    }

    public final void a0(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new zs(0, 0, ki6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new zs(1, 1, ki6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new zs(2, 2, ki6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().T0().size() > 1) {
            arrayList2.add(new zs(0, 3, ki6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new zs(1, 4, ki6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new zs(2, 5, ki6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new zs(0, 6, ki6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new zs(1, 7, ki6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new zs(2, 8, ki6.N0("ArchiveAndMuteInfo")));
        at atVar = this.b;
        if (atVar == null) {
            return;
        }
        if (z) {
            atVar.E(arrayList, arrayList2);
        } else {
            atVar.f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(ki6.M0(2131754128, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        gg9 gg9Var = new gg9(context, null);
        this.a = gg9Var;
        gg9Var.y1();
        this.a.setLayoutManager(new ys((byte) 0, b, 0 == true ? 1 : 0));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        gg9 gg9Var2 = this.a;
        at atVar = new at(this);
        this.b = atVar;
        gg9Var2.setAdapter(atVar);
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.a.setItemAnimator(ve3Var);
        frameLayout.addView(this.a, l3f.c(-1.0f, -1));
        this.a.setOnItemClickListener(new u(this, (byte) 3));
        getContactsController().B();
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().Y;
        this.d = globalPrivacySettings;
        if (globalPrivacySettings == null) {
            this.d = new TLRPC.TL_globalPrivacySettings();
        }
        a0(false);
        return this.fragmentView;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != uv7.m0) {
            if (i == uv7.P2) {
                a0(true);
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
                int T = RecyclerView.T(childAt);
                if (T >= 0) {
                    ArrayList arrayList = this.h;
                    if (T < arrayList.size()) {
                        byte b = ((zs) arrayList.get(T)).d;
                        if (b == 1) {
                            ((evb) childAt).setChecked(this.d.keep_archived_unmuted);
                        } else if (b == 4) {
                            ((evb) childAt).setChecked(this.d.keep_archived_folders);
                        } else if (b == 7) {
                            ((evb) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                        }
                    }
                }
            }
        }
        this.c = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, uv7.m0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, uv7.m0);
        super.onFragmentDestroy();
        if (this.c) {
            TL_account.setGlobalPrivacySettings setglobalprivacysettings = new TL_account.setGlobalPrivacySettings();
            setglobalprivacysettings.settings = this.d;
            getConnectionsManager().sendRequest(setglobalprivacysettings, new eh2((byte) 0));
            this.c = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
