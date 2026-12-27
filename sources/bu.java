// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bu extends e implements m28 {
    public pn9 a;
    public au b;
    public boolean c;
    public TLRPC.GlobalPrivacySettings d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public bu() {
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
        this.simpleActionBar.setTitle(oo6.M0(2131754096, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        pn9 pn9Var = new pn9(context, null);
        this.a = pn9Var;
        pn9Var.z1();
        this.a.setLayoutManager(new yt((byte) 0, b, 0 == true ? 1 : 0));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        pn9 pn9Var2 = this.a;
        au auVar = new au(this);
        this.b = auVar;
        pn9Var2.setAdapter(auVar);
        kh3 kh3Var = new kh3();
        kh3Var.n(350L);
        kh3Var.o(c93.h);
        kh3Var.C = false;
        kh3Var.m = false;
        this.a.setItemAnimator(kh3Var);
        frameLayout.addView(this.a, hyg.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 4));
        getContactsController().B();
        TLRPC.GlobalPrivacySettings globalPrivacySettings = getContactsController().b0;
        this.d = globalPrivacySettings;
        if (globalPrivacySettings == null) {
            this.d = new TLRPC.TL_globalPrivacySettings();
        }
        h0(false);
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != q28.m0) {
            if (i == q28.P2) {
                h0(true);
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
                        byte b = ((zt) arrayList.get(U)).d;
                        if (b == 1) {
                            ((cnd) childAt).setChecked(this.d.keep_archived_unmuted);
                        } else if (b == 4) {
                            ((cnd) childAt).setChecked(this.d.keep_archived_folders);
                        } else if (b == 7) {
                            ((cnd) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                        }
                    }
                }
            }
        }
        this.c = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new zt(0, 0, oo6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new zt(1, 1, oo6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new zt(2, 2, oo6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().V0().size() > 1) {
            arrayList2.add(new zt(0, 3, oo6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new zt(1, 4, oo6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new zt(2, 5, oo6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new zt(0, 6, oo6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new zt(1, 7, oo6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new zt(2, 8, oo6.N0("ArchiveAndMuteInfo")));
        au auVar = this.b;
        if (auVar == null) {
            return;
        }
        if (z) {
            auVar.E(arrayList, arrayList2);
        } else {
            auVar.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, q28.m0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, q28.m0);
        super.onFragmentDestroy();
        if (this.c) {
            btc btcVar = new btc();
            btcVar.settings = this.d;
            getConnectionsManager().sendRequest(btcVar, new bj2((byte) 0));
            this.c = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
