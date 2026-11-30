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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ke1 extends e {
    public je1 a;
    public je1 b;
    public r7 c;
    public kqb d;

    public final void X() {
        String str;
        TLRPC.User f = pdc.h(this.currentAccount).f();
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
            TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(pdc.h(this.currentAccount).e()));
            if (X1 != null) {
                X1.first_name = updateprofile.first_name;
                X1.last_name = updateprofile.last_name;
            }
            pdc.h(this.currentAccount).u(true);
            ep7.f(this.currentAccount).k(ep7.j0, new Object[0]);
            ep7.f(this.currentAccount).k(2, 1);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updateprofile, new gf2((byte) 0));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        kqb kqbVar = this.d;
        nrb.l(this.actionBar, 3, pqb.f8, kqbVar);
        final byte b = 1;
        nrb.l(this.actionBar, 1, pqb.v8, kqbVar);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(sc6.M0(2131751221, null));
        this.actionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 18));
        this.c = this.actionBar.u().h(1, R.drawable.ic_ab_done, gl.M(56.0f), sc6.M0(2131751311, null));
        TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(pdc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = pdc.h(this.currentAccount).f();
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.fragmentView = linearLayout;
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ((LinearLayout) this.fragmentView).setOrientation(1);
        this.fragmentView.setOnTouchListener(new p8((byte) 22));
        final byte b2 = 0;
        je1 je1Var = new je1(this, context, (byte) 0);
        this.a = je1Var;
        je1Var.setTextSize(1, 18.0f);
        je1 je1Var2 = this.a;
        int i = pqb.H6;
        nrb.D(je1Var2, i, kqbVar);
        je1 je1Var3 = this.a;
        int i2 = pqb.G6;
        nrb.X(je1Var3, i2, kqbVar);
        this.a.setBackgroundDrawable(null);
        je1 je1Var4 = this.a;
        int i3 = pqb.k6;
        int i4 = pqb.l6;
        int i5 = pqb.p7;
        nrb.F(je1Var4, i3, i4, i5, kqbVar);
        this.a.setMaxLines(1);
        this.a.setLines(1);
        this.a.setSingleLine(true);
        this.a.setGravity(sc6.a0 ? 5 : 3);
        this.a.setInputType(49152);
        this.a.setImeOptions(5);
        this.a.setHint(sc6.M0(2131750646, null));
        nrb.v(this.a, i2, kqbVar);
        this.a.setCursorSize(gl.M(20.0f));
        this.a.setCursorWidth(1.5f);
        linearLayout.addView(this.a, que.k(24.0f, 24.0f, 24.0f, 0.0f, -1, 36));
        this.a.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ie1
            public final /* synthetic */ ke1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b2;
                ke1 ke1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            ke1Var.b.requestFocus();
                            je1 je1Var5 = ke1Var.b;
                            je1Var5.setSelection(je1Var5.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            ke1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        je1 je1Var5 = new je1(this, context, (byte) 1);
        this.b = je1Var5;
        je1Var5.setTextSize(1, 18.0f);
        nrb.D(this.b, i, kqbVar);
        nrb.X(this.b, i2, kqbVar);
        this.b.setBackgroundDrawable(null);
        nrb.F(this.b, i3, i4, i5, kqbVar);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setSingleLine(true);
        this.b.setGravity(sc6.a0 ? 5 : 3);
        this.b.setInputType(49152);
        this.b.setImeOptions(6);
        this.b.setHint(sc6.M0(2131748778, null));
        nrb.v(this.b, i2, kqbVar);
        this.b.setCursorSize(gl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        linearLayout.addView(this.b, que.k(24.0f, 16.0f, 24.0f, 0.0f, -1, 36));
        this.b.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ie1
            public final /* synthetic */ ke1 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                byte b3 = b;
                ke1 ke1Var = this.b;
                switch (b3) {
                    case 0:
                        if (i6 == 5) {
                            ke1Var.b.requestFocus();
                            je1 je1Var52 = ke1Var.b;
                            je1Var52.setSelection(je1Var52.length());
                            break;
                        }
                        break;
                    default:
                        if (i6 == 6) {
                            ke1Var.c.performClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        if (X1 != null) {
            this.a.setText(X1.first_name);
            je1 je1Var6 = this.a;
            je1Var6.setSelection(je1Var6.length());
            this.b.setText(X1.last_name);
        }
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final kqb getResourceProvider() {
        return this.d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        je1 je1Var = this.a;
        int i = pqb.k6;
        arrayList.add(new prb(je1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        je1 je1Var2 = this.a;
        int i2 = pqb.l6;
        arrayList.add(new prb(je1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.b, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.b, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, i2));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        if (ce7.e1().getBoolean("view_animations", true)) {
            return;
        }
        this.a.requestFocus();
        gl.F3(this.a);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            gl.e3(new fv0(this, (byte) 22), 100L);
        }
    }
}
