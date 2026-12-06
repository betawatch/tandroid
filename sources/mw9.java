// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mw9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public ce9 b;
    public be9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw9(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String b0(int i) {
        if (i % 1000000 == 0) {
            return (i / 1000000) + " Mbps";
        }
        if (i > 1000000) {
            return String.format(Locale.US, "%.1f Mbps", Float.valueOf(i / 1000000.0f));
        }
        return (i / 1000) + " kbps";
    }

    public final void c0(int i) {
        if (i == 1) {
            eqd.a.b(!MediaController.v0(this.currentAccount));
            ((v30) this.c).f();
        } else if (MediaController.v0(this.currentAccount) && i == 2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fg6.M0(2131753907, null);
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            alertDialog$Builder.e(new CharSequence[]{fg6.M0(2131753906, null), fg6.M0(2131753905, null)}, new u30(this, (byte) 0));
            showDialog(wdVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(fg6.M0(2131745657, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 10));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                ce9 ce9Var = new ce9(context, null);
                this.b = ce9Var;
                ce9Var.y1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new l96());
                this.b.setVerticalScrollBarEnabled(false);
                ce9 ce9Var2 = this.b;
                ry0 ry0Var = new ry0(context);
                this.c = ry0Var;
                ce9Var2.setAdapter(ry0Var);
                this.b.setOnItemClickListener(new ua9(this, (byte) 3));
                frameLayout.addView(this.b, n0f.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(fg6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                ce9 ce9Var3 = new ce9(context, null);
                this.b = ce9Var3;
                ce9Var3.setSectionsDrawBackground(true);
                this.b.y1();
                this.b.setLayoutManager(new l96());
                this.b.setVerticalScrollBarEnabled(false);
                ce9 ce9Var4 = this.b;
                v30 v30Var = new v30(this, context, b);
                this.c = v30Var;
                ce9Var4.setAdapter(v30Var);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, n0f.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    public final void d0(int i, CharSequence[] charSequenceArr, lw9 lw9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fg6.M0(i, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new ci((Object) this, (Object) lw9Var, (byte) 10));
        showDialog(wdVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ce9 getListViewForSimpleGlass() {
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
