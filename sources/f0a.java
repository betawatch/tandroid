// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class f0a extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public bi9 b;
    public ai9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0a(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String Z(int i) {
        if (i % 1000000 == 0) {
            return (i / 1000000) + " Mbps";
        }
        if (i > 1000000) {
            return String.format(Locale.US, "%.1f Mbps", Float.valueOf(i / 1000000.0f));
        }
        return (i / 1000) + " kbps";
    }

    public final void a0(int i, CharSequence[] charSequenceArr, e0a e0aVar) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = wi6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new ii((Object) this, (Object) e0aVar, (byte) 10));
        showDialog(deVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 4;
        byte b2 = 0;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(wi6.M0(2131745574, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 11));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                bi9 bi9Var = new bi9(context, null);
                this.b = bi9Var;
                bi9Var.z1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new cc6());
                this.b.setVerticalScrollBarEnabled(false);
                bi9 bi9Var2 = this.b;
                z30 z30Var = new z30(context, b3);
                this.c = z30Var;
                bi9Var2.setAdapter(z30Var);
                this.b.setOnItemClickListener(new fe9(this, b));
                frameLayout.addView(this.b, o6f.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(wi6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, b));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                bi9 bi9Var3 = new bi9(context, null);
                this.b = bi9Var3;
                bi9Var3.setSectionsDrawBackground(true);
                this.b.z1();
                this.b.setLayoutManager(new cc6());
                this.b.setVerticalScrollBarEnabled(false);
                bi9 bi9Var4 = this.b;
                z30 z30Var2 = new z30(context, b2);
                this.c = z30Var2;
                bi9Var4.setAdapter(z30Var2);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, o6f.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bi9 getListViewForSimpleGlass() {
        switch (this.a) {
        }
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        byte b = this.a;
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        byte b = this.a;
        return true;
    }
}
