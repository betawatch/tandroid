// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s5a extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public bn9 b;
    public an9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s5a(Bundle bundle, byte b) {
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
        byte b = 4;
        switch (this.a) {
            case 0:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(on6.M0(2131745588, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 11));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                bn9 bn9Var = new bn9(context, null);
                this.b = bn9Var;
                bn9Var.y1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new ug6());
                this.b.setVerticalScrollBarEnabled(false);
                bn9 bn9Var2 = this.b;
                j40 j40Var = new j40(context, (byte) 1);
                this.c = j40Var;
                bn9Var2.setAdapter(j40Var);
                this.b.setOnItemClickListener(new fj9(this, b));
                frameLayout.addView(this.b, zdf.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(on6.M0(2131753904, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, b));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                bn9 bn9Var3 = new bn9(context, null);
                this.b = bn9Var3;
                bn9Var3.setSectionsDrawBackground(true);
                this.b.y1();
                this.b.setLayoutManager(new ug6());
                this.b.setVerticalScrollBarEnabled(false);
                bn9 bn9Var4 = this.b;
                j40 j40Var2 = new j40(context, (byte) 0);
                this.c = j40Var2;
                bn9Var4.setAdapter(j40Var2);
                this.b.setOnItemClickListener(new t(this, (byte) 5));
                frameLayout2.addView(this.b, zdf.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        switch (this.a) {
        }
        return this.b;
    }

    public final void h0(int i, CharSequence[] charSequenceArr, xt9 xt9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(i, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        alertDialog$Builder.e(charSequenceArr, new ji((Object) this, (Object) xt9Var, (byte) 10));
        showDialog(eeVar);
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
