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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cs9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public u99 b;
    public t99 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cs9(Bundle bundle, byte b) {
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
                alertDialog$Builder.a.S = nd6.M0(2131753883, null);
                alertDialog$Builder.e(new CharSequence[]{nd6.M0(2131753882, null), nd6.M0(2131753881, null)}, new r30(this, (byte) 0));
                showDialog(alertDialog$Builder.a);
                return;
            }
            return;
        }
        in0 in0Var = zkd.b;
        boolean z = !MediaController.v0(this.currentAccount);
        synchronized (in0Var) {
            in0Var.e = z;
            in0Var.d = true;
            in0Var.c = true;
            sea.a.edit().putBoolean("audio_recorder_v2_enabled", z).apply();
        }
        ((s30) this.c).f();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 4;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(nd6.M0(2131745680, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 11));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                u99 u99Var = new u99(context, null);
                this.b = u99Var;
                u99Var.t1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new v66());
                this.b.setVerticalScrollBarEnabled(false);
                u99 u99Var2 = this.b;
                ny0 ny0Var = new ny0(context);
                this.c = ny0Var;
                u99Var2.setAdapter(ny0Var);
                this.b.setOnItemClickListener(new u59(this, b));
                frameLayout.addView(this.b, dve.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(nd6.M0(2131753880, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, b));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                u99 u99Var3 = new u99(context, null);
                this.b = u99Var3;
                u99Var3.setSectionsDrawBackground(true);
                this.b.t1();
                this.b.setLayoutManager(new v66());
                this.b.setVerticalScrollBarEnabled(false);
                u99 u99Var4 = this.b;
                s30 s30Var = new s30(this, context, b2);
                this.c = s30Var;
                u99Var4.setAdapter(s30Var);
                this.b.setOnItemClickListener(new u(this, (byte) 6));
                frameLayout2.addView(this.b, dve.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    public final void d0(int i, CharSequence[] charSequenceArr, vr8 vr8Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = nd6.M0(i, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new oi((Object) this, (Object) vr8Var, (byte) 10));
        showDialog(ieVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final u99 getListViewForSimpleGlass() {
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
