// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cp9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public a89 b;
    public z79 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cp9(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String e0(int i) {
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
                this.simpleActionBar.setTitle(md6.M0(2131745513, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new yk8(this, (byte) 17));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                a89 a89Var = new a89(context, null);
                this.b = a89Var;
                a89Var.z1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new h66());
                this.b.setVerticalScrollBarEnabled(false);
                a89 a89Var2 = this.b;
                n40 n40Var = new n40(context, (byte) 1);
                this.c = n40Var;
                a89Var2.setAdapter(n40Var);
                this.b.setOnItemClickListener(new k09(this, (byte) 5));
                frameLayout.addView(this.b, f2i.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(md6.M0(2131753872, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                a89 a89Var3 = new a89(context, null);
                this.b = a89Var3;
                a89Var3.setSectionsDrawBackground(true);
                this.b.z1();
                this.b.setLayoutManager(new h66());
                this.b.setVerticalScrollBarEnabled(false);
                a89 a89Var4 = this.b;
                n40 n40Var2 = new n40(context, (byte) 0);
                this.c = n40Var2;
                a89Var4.setAdapter(n40Var2);
                this.b.setOnItemClickListener(new t(this, (byte) 6));
                frameLayout2.addView(this.b, f2i.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    public final void g0(int i, CharSequence[] charSequenceArr, bl9 bl9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(i, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.e(charSequenceArr, new bj((Object) this, (Object) bl9Var, (byte) 10));
        showDialog(bfVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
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
