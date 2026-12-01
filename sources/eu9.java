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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class eu9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public ub9 b;
    public tb9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eu9(Bundle bundle, byte b) {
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
            if (MediaController.v0(this.currentAccount) && i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.a.S = ue6.M0(2131753907, null);
                alertDialog$Builder.e(new CharSequence[]{ue6.M0(2131753906, null), ue6.M0(2131753905, null)}, new b30(this, (byte) 0));
                showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        tm0 tm0Var = lnd.b;
        boolean z = !MediaController.v0(this.currentAccount);
        synchronized (tm0Var) {
            tm0Var.e = z;
            tm0Var.d = true;
            tm0Var.c = true;
            xga.a.edit().putBoolean("audio_recorder_v2_enabled", z).apply();
        }
        ((c30) this.c).f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(ue6.M0(2131745702, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 10));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                ub9 ub9Var = new ub9(context, null);
                this.b = ub9Var;
                ub9Var.x1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new a86());
                this.b.setVerticalScrollBarEnabled(false);
                ub9 ub9Var2 = this.b;
                zx0 zx0Var = new zx0(context);
                this.c = zx0Var;
                ub9Var2.setAdapter(zx0Var);
                this.b.setOnItemClickListener(new l89(this, (byte) 3));
                frameLayout.addView(this.b, vxe.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(ue6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                ub9 ub9Var3 = new ub9(context, null);
                this.b = ub9Var3;
                ub9Var3.setSectionsDrawBackground(true);
                this.b.x1();
                this.b.setLayoutManager(new a86());
                this.b.setVerticalScrollBarEnabled(false);
                ub9 ub9Var4 = this.b;
                c30 c30Var = new c30(this, context, b);
                this.c = c30Var;
                ub9Var4.setAdapter(c30Var);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, vxe.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    public final void d0(int i, CharSequence[] charSequenceArr, af8 af8Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ue6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new nh((Object) this, (Object) af8Var, (byte) 10));
        showDialog(hdVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ub9 getListViewForSimpleGlass() {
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
