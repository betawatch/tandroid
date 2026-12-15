// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jy9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public eg9 b;
    public dg9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jy9(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String a0(int i) {
        if (i % 1000000 == 0) {
            return (i / 1000000) + " Mbps";
        }
        if (i > 1000000) {
            return String.format(Locale.US, "%.1f Mbps", Float.valueOf(i / 1000000.0f));
        }
        return (i / 1000) + " kbps";
    }

    public final void b0(int i, CharSequence[] charSequenceArr, iy9 iy9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ii6.M0(i, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        alertDialog$Builder.e(charSequenceArr, new ii((Object) this, (Object) iy9Var, (byte) 10));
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
                this.simpleActionBar.setTitle(ii6.M0(2131745624, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 10));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                eg9 eg9Var = new eg9(context, null);
                this.b = eg9Var;
                eg9Var.y1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new ob6());
                this.b.setVerticalScrollBarEnabled(false);
                eg9 eg9Var2 = this.b;
                z30 z30Var = new z30(context, b3);
                this.c = z30Var;
                eg9Var2.setAdapter(z30Var);
                this.b.setOnItemClickListener(new hc9(this, b));
                frameLayout.addView(this.b, j3f.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(ii6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, b));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                eg9 eg9Var3 = new eg9(context, null);
                this.b = eg9Var3;
                eg9Var3.setSectionsDrawBackground(true);
                this.b.y1();
                this.b.setLayoutManager(new ob6());
                this.b.setVerticalScrollBarEnabled(false);
                eg9 eg9Var4 = this.b;
                z30 z30Var2 = new z30(context, b2);
                this.c = z30Var2;
                eg9Var4.setAdapter(z30Var2);
                this.b.setOnItemClickListener(new u(this, (byte) 5));
                frameLayout2.addView(this.b, j3f.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final eg9 getListViewForSimpleGlass() {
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
