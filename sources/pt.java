// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pt extends e implements fq7 {
    public a89 a;
    public d83 b;
    public boolean c;
    public iwb d;
    public int e;
    public final ArrayList f;
    public final ArrayList h;

    public pt() {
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
        this.simpleActionBar.setTitle(md6.M0(2131754096, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, b));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        a89 a89Var = new a89(context, null);
        this.a = a89Var;
        a89Var.z1();
        this.a.setLayoutManager(new nt((byte) 0, b, 0 == true ? 1 : 0));
        this.a.setVerticalScrollBarEnabled(false);
        this.a.setSectionsDrawBackground(true);
        this.a.setLayoutAnimation(null);
        a89 a89Var2 = this.a;
        d83 d83Var = new d83(this, b);
        this.b = d83Var;
        a89Var2.setAdapter(d83Var);
        wb3 wb3Var = new wb3();
        wb3Var.n(350L);
        wb3Var.o(q33.h);
        wb3Var.C = false;
        wb3Var.m = false;
        this.a.setItemAnimator(wb3Var);
        frameLayout.addView(this.a, f2i.c(-1.0f, -1));
        this.a.setOnItemClickListener(new t(this, (byte) 4));
        getContactsController().B();
        iwb iwbVar = getContactsController().b0;
        this.d = iwbVar;
        if (iwbVar == null) {
            this.d = new jwb();
        }
        e0(false);
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.m0) {
            if (i == jq7.P2) {
                e0(true);
                return;
            }
            return;
        }
        iwb iwbVar = getContactsController().b0;
        this.d = iwbVar;
        if (iwbVar == null) {
            this.d = new jwb();
        }
        if (this.a != null) {
            for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                View childAt = this.a.getChildAt(i3);
                this.a.getClass();
                int U = RecyclerView.U(childAt);
                if (U >= 0) {
                    ArrayList arrayList = this.h;
                    if (U < arrayList.size()) {
                        byte b = ((ot) arrayList.get(U)).d;
                        if (b == 1) {
                            ((ase) childAt).setChecked(this.d.keep_archived_unmuted);
                        } else if (b == 4) {
                            ((ase) childAt).setChecked(this.d.keep_archived_folders);
                        } else if (b == 7) {
                            ((ase) childAt).setChecked(this.d.archive_and_mute_new_noncontact_peers);
                        }
                    }
                }
            }
        }
        this.c = false;
    }

    public final void e0(boolean z) {
        ArrayList arrayList = this.f;
        arrayList.clear();
        ArrayList arrayList2 = this.h;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        arrayList2.add(new ot(0, 0, md6.N0("ArchiveSettingUnmutedFolders")));
        arrayList2.add(new ot(1, 1, md6.N0("ArchiveSettingUnmutedFoldersCheck")));
        arrayList2.add(new ot(2, 2, md6.N0("ArchiveSettingUnmutedFoldersInfo")));
        if (getMessagesController().V0().size() > 1) {
            arrayList2.add(new ot(0, 3, md6.N0("ArchiveSettingUnmutedChats")));
            arrayList2.add(new ot(1, 4, md6.N0("ArchiveSettingUnmutedChatsCheck")));
            arrayList2.add(new ot(2, 5, md6.N0("ArchiveSettingUnmutedChatsInfo")));
        }
        arrayList2.add(new ot(0, 6, md6.N0("NewChatsFromNonContacts")));
        arrayList2.add(new ot(1, 7, md6.N0("NewChatsFromNonContactsCheck")));
        arrayList2.add(new ot(2, 8, md6.N0("ArchiveAndMuteInfo")));
        d83 d83Var = this.b;
        if (d83Var == null) {
            return;
        }
        if (z) {
            d83Var.E(arrayList, arrayList2);
        } else {
            d83Var.f();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.m0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.m0);
        super.onFragmentDestroy();
        if (this.c) {
            qyd qydVar = new qyd();
            qydVar.settings = this.d;
            getConnectionsManager().sendRequest(qydVar, new gf1((byte) 2));
            this.c = false;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
