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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
            if (MediaController.v0(this.currentAccount) && i == 2) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                alertDialog$Builder.a.S = qf6.M0(2131753907, null);
                alertDialog$Builder.e(new CharSequence[]{qf6.M0(2131753906, null), qf6.M0(2131753905, null)}, new p30(this, (byte) 0));
                showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        gn0 gn0Var = kod.b;
        boolean z = !MediaController.v0(this.currentAccount);
        synchronized (gn0Var) {
            gn0Var.d = z;
            gn0Var.c = true;
            gn0Var.b = true;
            mha.a.edit().putBoolean("audio_recorder_v2_enabled", z).apply();
        }
        ((q30) this.c).f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(qf6.M0(2131745696, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 10));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                mc9 mc9Var = new mc9(context, null);
                this.b = mc9Var;
                mc9Var.y1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new w86());
                this.b.setVerticalScrollBarEnabled(false);
                mc9 mc9Var2 = this.b;
                my0 my0Var = new my0(context);
                this.c = my0Var;
                mc9Var2.setAdapter(my0Var);
                this.b.setOnItemClickListener(new d99(this, (byte) 3));
                frameLayout.addView(this.b, sye.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(qf6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                mc9 mc9Var3 = new mc9(context, null);
                this.b = mc9Var3;
                mc9Var3.setSectionsDrawBackground(true);
                this.b.y1();
                this.b.setLayoutManager(new w86());
                this.b.setVerticalScrollBarEnabled(false);
                mc9 mc9Var4 = this.b;
                q30 q30Var = new q30(this, context, b);
                this.c = q30Var;
                mc9Var4.setAdapter(q30Var);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, sye.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    public final void d0(int i, CharSequence[] charSequenceArr, zf8 zf8Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qf6.M0(i, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new wh((Object) this, (Object) zf8Var, (byte) 10));
        showDialog(qdVar);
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
