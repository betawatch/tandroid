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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jf1 extends e {
    public if1 a;
    public if1 b;
    public r7 c;
    public stb d;

    public final void Z() {
        String str;
        TLRPC.User f = ygc.h(this.currentAccount).f();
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
            TLRPC.User X1 = zg7.s1(this.currentAccount).X1(Long.valueOf(ygc.h(this.currentAccount).e()));
            if (X1 != null) {
                X1.first_name = updateprofile.first_name;
                X1.last_name = updateprofile.last_name;
            }
            ygc.h(this.currentAccount).u(true);
            es7.f(this.currentAccount).k(es7.j0, new Object[0]);
            es7.f(this.currentAccount).k(2, 1);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new ng2((byte) 0));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        stb stbVar = this.d;
        vub.l(this.actionBar, 3, xtb.f8, stbVar);
        final byte b = 1;
        vub.l(this.actionBar, 1, xtb.v8, stbVar);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(pf6.M0(2131751221, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 18));
        this.c = this.actionBar.w().h(1, R.drawable.ic_ab_done, ol.M(56.0f), pf6.M0(2131751311, null));
        TLRPC.User X1 = zg7.s1(this.currentAccount).X1(Long.valueOf(ygc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ygc.h(this.currentAccount).f();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((LinearLayout) this.fragmentView).setOrientation(1);
        this.fragmentView.setOnTouchListener(new p8((byte) 22));
        final byte b2 = 0;
        if1 if1Var = new if1(this, context, (byte) 0);
        this.a = if1Var;
        if1Var.setTextSize(1, 18.0f);
        if1 if1Var2 = this.a;
        int i = xtb.H6;
        vub.D(if1Var2, i, stbVar);
        if1 if1Var3 = this.a;
        int i2 = xtb.G6;
        vub.X(if1Var3, i2, stbVar);
        this.a.setBackgroundDrawable(null);
        if1 if1Var4 = this.a;
        int i3 = xtb.k6;
        int i4 = xtb.l6;
        int i5 = xtb.p7;
        vub.F(if1Var4, i3, i4, i5, stbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        this.a.setGravity(pf6.a0 ? 5 : 3);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(pf6.M0(2131750646, null));
        vub.v(this.a, i2, stbVar);
        this.a.setCursorSize(ol.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, tye.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: hf1
            public final /* synthetic */ jf1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b2;
                jf1 jf1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            jf1Var.b.requestFocus();
                            if1 if1Var5 = jf1Var.b;
                            if1Var5.setSelection(if1Var5.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            jf1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if1 if1Var5 = new if1(this, context, (byte) 1);
        this.b = if1Var5;
        if1Var5.setTextSize(1, 18.0f);
        vub.D(this.b, i, stbVar);
        vub.X(this.b, i2, stbVar);
        this.b.setBackgroundDrawable(null);
        vub.F(this.b, i3, i4, i5, stbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        this.b.setGravity(pf6.a0 ? 5 : 3);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(pf6.M0(2131748775, null));
        vub.v(this.b, i2, stbVar);
        this.b.setCursorSize(ol.M(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, tye.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: hf1
            public final /* synthetic */ jf1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b;
                jf1 jf1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            jf1Var.b.requestFocus();
                            if1 if1Var52 = jf1Var.b;
                            if1Var52.setSelection(if1Var52.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            jf1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (X1 != null) {
            this.a.setText(X1.first_name);
            if1 if1Var6 = this.a;
            if1Var6.setSelection(if1Var6.length());
            this.b.setText(X1.last_name);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final stb getResourceProvider() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        if1 if1Var = this.a;
        int i = xtb.k6;
        arrayList.add(new xub(if1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        if1 if1Var2 = this.a;
        int i2 = xtb.l6;
        arrayList.add(new xub(if1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (zg7.e1().getBoolean("view_animations", true)) {
            return;
        }
        this.a.requestFocus();
        ol.F3(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            ol.e3(new ss0(this, (byte) 24), 100L);
        }
    }
}
