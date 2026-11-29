// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class if1 extends e {
    public hf1 a;
    public hf1 b;
    public r7 c;
    public wqb d;

    public final void Z() {
        String str;
        TLRPC.User f = aec.h(this.currentAccount).f();
        if (f == null || this.b.getText() == null || this.a.getText() == null) {
            return;
        }
        String obj = this.a.getText().toString();
        String obj2 = this.b.getText().toString();
        String str2 = f.first_name;
        if (str2 == null || !str2.equals(obj) || (str = f.last_name) == null || !str.equals(obj2)) {
            TL_account.updateProfile updateprofile = new TL_account.updateProfile();
            updateprofile.flags = 3;
            updateprofile.first_name = obj;
            f.first_name = obj;
            updateprofile.last_name = obj2;
            f.last_name = obj2;
            TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(aec.h(this.currentAccount).e()));
            if (Y1 != null) {
                Y1.first_name = updateprofile.first_name;
                Y1.last_name = updateprofile.last_name;
            }
            aec.h(this.currentAccount).u(true);
            op7.f(this.currentAccount).k(op7.j0, new Object[0]);
            op7.f(this.currentAccount).k(2, 1);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new dg2((byte) 0));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        wqb wqbVar = this.d;
        asb.l(this.actionBar, 3, brb.f8, wqbVar);
        final byte b = 1;
        asb.l(this.actionBar, 1, brb.v8, wqbVar);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(nd6.M0(2131751197, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 18));
        this.c = this.actionBar.u().h(1, R.drawable.ic_ab_done, hm.L(56.0f), nd6.M0(2131751287, null));
        TLRPC.User Y1 = ye7.t1(this.currentAccount).Y1(Long.valueOf(aec.h(this.currentAccount).e()));
        if (Y1 == null) {
            Y1 = aec.h(this.currentAccount).f();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((LinearLayout) this.fragmentView).setOrientation(1);
        this.fragmentView.setOnTouchListener(new p8((byte) 22));
        final byte b2 = 0;
        hf1 hf1Var = new hf1(this, context, (byte) 0);
        this.a = hf1Var;
        hf1Var.setTextSize(1, 18.0f);
        hf1 hf1Var2 = this.a;
        int i = brb.H6;
        asb.D(hf1Var2, i, wqbVar);
        hf1 hf1Var3 = this.a;
        int i2 = brb.G6;
        asb.X(hf1Var3, i2, wqbVar);
        this.a.setBackgroundDrawable(null);
        hf1 hf1Var4 = this.a;
        int i3 = brb.k6;
        int i4 = brb.l6;
        int i5 = brb.p7;
        asb.F(hf1Var4, i3, i4, i5, wqbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        this.a.setGravity(nd6.a0 ? 5 : 3);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(nd6.M0(2131750622, null));
        asb.v(this.a, i2, wqbVar);
        this.a.setCursorSize(hm.L(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, dve.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gf1
            public final /* synthetic */ if1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b2;
                if1 if1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            if1Var.b.requestFocus();
                            hf1 hf1Var5 = if1Var.b;
                            hf1Var5.setSelection(hf1Var5.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            if1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        hf1 hf1Var5 = new hf1(this, context, (byte) 1);
        this.b = hf1Var5;
        hf1Var5.setTextSize(1, 18.0f);
        asb.D(this.b, i, wqbVar);
        asb.X(this.b, i2, wqbVar);
        this.b.setBackgroundDrawable(null);
        asb.F(this.b, i3, i4, i5, wqbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        this.b.setGravity(nd6.a0 ? 5 : 3);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(nd6.M0(2131748754, null));
        asb.v(this.b, i2, wqbVar);
        this.b.setCursorSize(hm.L(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, dve.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: gf1
            public final /* synthetic */ if1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b;
                if1 if1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            if1Var.b.requestFocus();
                            hf1 hf1Var52 = if1Var.b;
                            hf1Var52.setSelection(hf1Var52.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            if1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (Y1 != null) {
            this.a.setText(Y1.first_name);
            hf1 hf1Var6 = this.a;
            hf1Var6.setSelection(hf1Var6.length());
            this.b.setText(Y1.last_name);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wqb getResourceProvider() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        hf1 hf1Var = this.a;
        int i = brb.k6;
        arrayList.add(new csb(hf1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        hf1 hf1Var2 = this.a;
        int i2 = brb.l6;
        arrayList.add(new csb(hf1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (ye7.f1().getBoolean("view_animations", true)) {
            return;
        }
        this.a.requestFocus();
        hm.E3(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            hm.d3(new vs0(this, (byte) 24), 100L);
        }
    }
}
