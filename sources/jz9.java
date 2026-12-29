// default package

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jz9 extends e {
    public static final int[] d = {750000, 1000000, 1200000, 2000000};
    public final /* synthetic */ byte a;
    public ch9 b;
    public bh9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jz9(Bundle bundle, byte b) {
        super(bundle);
        this.a = b;
    }

    public static String h0(int i) {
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
                this.simpleActionBar.setTitle(fj6.M0(2131745513, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 13));
                FrameLayout frameLayout = new FrameLayout(context);
                this.fragmentView = frameLayout;
                ch9 ch9Var = new ch9(context, null);
                this.b = ch9Var;
                ch9Var.z1();
                this.b.setSectionsDrawBackground(true);
                this.b.setLayoutManager(new xb6());
                this.b.setVerticalScrollBarEnabled(false);
                ch9 ch9Var2 = this.b;
                t40 t40Var = new t40(context, (byte) 1);
                this.c = t40Var;
                ch9Var2.setAdapter(t40Var);
                this.b.setOnItemClickListener(new c99(this, (byte) 5));
                frameLayout.addView(this.b, euh.c(-1.0f, -1));
                break;
            default:
                setHasOwnBackground(true);
                this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
                this.simpleActionBar.setTitle(fj6.M0(2131753872, null));
                this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 4));
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.fragmentView = frameLayout2;
                ch9 ch9Var3 = new ch9(context, null);
                this.b = ch9Var3;
                ch9Var3.setSectionsDrawBackground(true);
                this.b.z1();
                this.b.setLayoutManager(new xb6());
                this.b.setVerticalScrollBarEnabled(false);
                ch9 ch9Var4 = this.b;
                t40 t40Var2 = new t40(context, (byte) 0);
                this.c = t40Var2;
                ch9Var4.setAdapter(t40Var2);
                this.b.setOnItemClickListener(new t(this, (byte) 6));
                frameLayout2.addView(this.b, euh.c(-1.0f, -1));
                break;
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        switch (this.a) {
        }
        return this.b;
    }

    public final void i0(int i, CharSequence[] charSequenceArr, yu9 yu9Var) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(i, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.e(charSequenceArr, new zi((Object) this, (Object) yu9Var, (byte) 10));
        showDialog(zeVar);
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
