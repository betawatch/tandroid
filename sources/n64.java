// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n64 extends e {
    public long a;
    public bxb b;
    public boolean c;
    public boolean d;
    public boolean e;
    public j64 f;
    public mq0 h;

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 15));
        this.simpleActionBar.setTitle(fj6.M0(2131743396, null));
        FrameLayout frameLayout = new FrameLayout(context);
        j64 j64Var = new j64(this, new ga2(this, (byte) 27), new uu3((Object) this, (byte) 9), null);
        this.f = j64Var;
        j64Var.z1();
        this.f.setSectionsDrawBackground(true);
        frameLayout.addView(this.f, euh.e(-1, -1, ex7.D1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.b = getMessagesController().O0(Long.valueOf(-this.a));
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
