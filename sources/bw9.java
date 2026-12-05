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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bw9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public td9 b;
    public sd9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw9(Bundle bundle, byte b) {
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
                alertDialog$Builder.a.S = ag6.M0(2131753907, null);
                alertDialog$Builder.e(new CharSequence[]{ag6.M0(2131753906, null), ag6.M0(2131753905, null)}, new p30(this, (byte) 0));
                showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        gn0 gn0Var = aqd.b;
        boolean z = !MediaController.v0(this.currentAccount);
        synchronized (gn0Var) {
            gn0Var.d = z;
            gn0Var.c = true;
            gn0Var.b = true;
            tia.a.edit().putBoolean("audio_recorder_v2_enabled", z).apply();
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
                this.simpleActionBar.setTitle(ag6.M0(2131745656, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 10));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                td9 td9Var = new td9(context, null);
                this.b = td9Var;
                td9Var.x1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new g96());
                this.b.setVerticalScrollBarEnabled(false);
                td9 td9Var2 = this.b;
                my0 my0Var = new my0(context);
                this.c = my0Var;
                td9Var2.setAdapter(my0Var);
                this.b.setOnItemClickListener(new la9(this, (byte) 3));
                frameLayout.addView(this.b, j0f.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(ag6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                td9 td9Var3 = new td9(context, null);
                this.b = td9Var3;
                td9Var3.setSectionsDrawBackground(true);
                this.b.x1();
                this.b.setLayoutManager(new g96());
                this.b.setVerticalScrollBarEnabled(false);
                td9 td9Var4 = this.b;
                q30 q30Var = new q30(this, context, b);
                this.c = q30Var;
                td9Var4.setAdapter(q30Var);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, j0f.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    public final void d0(int i, CharSequence[] charSequenceArr, aw9 aw9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ag6.M0(i, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new wh((Object) this, (Object) aw9Var, (byte) 10));
        showDialog(qdVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final td9 getListViewForSimpleGlass() {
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
