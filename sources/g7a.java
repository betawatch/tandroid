// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g7a extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public uo9 b;
    public to9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g7a(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String g0(int i) {
        if (i % 1000000 == 0) {
            return (i / 1000000) + " Mbps";
        }
        if (i > 1000000) {
            return String.format(Locale.US, "%.1f Mbps", Float.valueOf(i / 1000000.0f));
        }
        return (i / 1000) + " kbps";
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(xo6.M0(2131745543, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 11));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                uo9 uo9Var = new uo9(context, null);
                this.b = uo9Var;
                uo9Var.z1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new di6());
                this.b.setVerticalScrollBarEnabled(false);
                uo9 uo9Var2 = this.b;
                k50 k50Var = new k50(context, (byte) 1);
                this.c = k50Var;
                uo9Var2.setAdapter(k50Var);
                this.b.setOnItemClickListener(new ng9(this, (byte) 5));
                frameLayout.addView(this.b, mgf.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(xo6.M0(2131753872, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                uo9 uo9Var3 = new uo9(context, null);
                this.b = uo9Var3;
                uo9Var3.setSectionsDrawBackground(true);
                this.b.z1();
                this.b.setLayoutManager(new di6());
                this.b.setVerticalScrollBarEnabled(false);
                uo9 uo9Var4 = this.b;
                k50 k50Var2 = new k50(context, (byte) 0);
                this.c = k50Var2;
                uo9Var4.setAdapter(k50Var2);
                this.b.setOnItemClickListener(new t(this, (byte) 6));
                frameLayout2.addView(this.b, mgf.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final uo9 getListViewForSimpleGlass() {
        switch (this.a) {
        }
        return this.b;
    }

    public final void h0(int i, CharSequence[] charSequenceArr, ov9 ov9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xo6.M0(i, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        alertDialog$Builder.e(charSequenceArr, new jj((Object) this, (Object) ov9Var, (byte) 10));
        showDialog(efVar);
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
