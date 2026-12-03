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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class uu9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public mc9 b;
    public lc9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uu9(Bundle bundle, byte b) {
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
        if (i != 1) {
            if (MediaController.u0(this.currentAccount) && i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.a.S = pf6.M0(2131753907, null);
                alertDialog$Builder.e(new CharSequence[]{pf6.M0(2131753906, null), pf6.M0(2131753905, null)}, new o30(this, (byte) 0));
                showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        fn0 fn0Var = lod.b;
        boolean z = !MediaController.u0(this.currentAccount);
        synchronized (fn0Var) {
            fn0Var.e = z;
            fn0Var.d = true;
            fn0Var.c = true;
            mha.a.edit().putBoolean("audio_recorder_v2_enabled", z).apply();
        }
        ((p30) this.c).f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(pf6.M0(2131745699, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 10));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                mc9 mc9Var = new mc9(context, null);
                this.b = mc9Var;
                mc9Var.y1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new v86());
                this.b.setVerticalScrollBarEnabled(false);
                mc9 mc9Var2 = this.b;
                ly0 ly0Var = new ly0(context);
                this.c = ly0Var;
                mc9Var2.setAdapter(ly0Var);
                this.b.setOnItemClickListener(new d99(this, (byte) 3));
                frameLayout.addView(this.b, tye.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(pf6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                mc9 mc9Var3 = new mc9(context, null);
                this.b = mc9Var3;
                mc9Var3.setSectionsDrawBackground(true);
                this.b.y1();
                this.b.setLayoutManager(new v86());
                this.b.setVerticalScrollBarEnabled(false);
                mc9 mc9Var4 = this.b;
                p30 p30Var = new p30(this, context, b);
                this.c = p30Var;
                mc9Var4.setAdapter(p30Var);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, tye.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    public final void d0(int i, CharSequence[] charSequenceArr, zf8 zf8Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = pf6.M0(i, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new vh((Object) this, (Object) zf8Var, (byte) 10));
        showDialog(pdVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final mc9 getListViewForSimpleGlass() {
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
