// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class nt extends e implements ax7 {
    public ch9 a;
    public wa3 b;
    public boolean c;
    public o3c d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public nt() {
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
        this.simpleActionBar.setTitle(fj6.M0(2131754096, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.a = ch9Var;
        ch9Var.z1();
        this.a.setLayoutManager(new lt((byte) 0, b, 0 == true ? 1 : 0));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        ch9 ch9Var2 = this.a;
        wa3 wa3Var = new wa3(this, b);
        this.b = wa3Var;
        ch9Var2.setAdapter(wa3Var);
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.a.setItemAnimator(re3Var);
        frameLayout.addView(this.a, euh.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 4));
        getContactsController().B();
        o3c o3cVar = getContactsController().b0;
        this.d = o3cVar;
        if (o3cVar == null) {
            this.d = new p3c();
        }
        h0(false);
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.m0) {
            if (i == ex7.P2) {
                h0(true);
                return;
            }
            return;
        }
        o3c o3cVar = getContactsController().b0;
        this.d = o3cVar;
        if (o3cVar == null) {
            this.d = new p3c();
        }
        if (this.a != null) {
            for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                View childAt = this.a.getChildAt(i3);
                this.a.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    ArrayList arrayList = this.h;
                    if (U < arrayList.size()) {
                        byte b = ((mt) arrayList.get(U)).d;
                        if (b == 1) {
                            ((tie) childAt).setChecked(this.d.keep_archived_unmuted);
                        } else if (b == 4) {
                            ((tie) childAt).setChecked(this.d.keep_archived_folders);
                        } else if (b == 7) {
                            ((tie) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                        }
                    }
                }
            }
        }
        this.c = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new mt(0, 0, fj6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new mt(1, 1, fj6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new mt(2, 2, fj6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().V0().size() > 1) {
            arrayList2.add(new mt(0, 3, fj6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new mt(1, 4, fj6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new mt(2, 5, fj6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new mt(0, 6, fj6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new mt(1, 7, fj6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new mt(2, 8, fj6.N0("ArchiveAndMuteInfo")));
        wa3 wa3Var = this.b;
        if (wa3Var == null) {
            return;
        }
        if (z) {
            wa3Var.E(arrayList, arrayList2);
        } else {
            wa3Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ex7.m0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ex7.m0);
        super.onFragmentDestroy();
        if (this.c) {
            jpd jpdVar = new jpd();
            jpdVar.settings = this.d;
            getConnectionsManager().sendRequest(jpdVar, new bg1((byte) 2));
            this.c = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
