// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Path;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uf2 {
    public final c8 a;
    public final c8 b;
    public final c8 c;
    public final c8 d;
    public final c8 e;
    public final sf2 f;
    public final int g;
    public o8 h;
    public final tf2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public uf2(Context context, int i, uy8 uy8Var, boolean z, final tf2 tf2Var, f6c f6cVar) {
        final byte b = 1;
        this.g = i;
        this.i = tf2Var;
        final byte b2 = 0;
        sf2 sf2Var = new sf2(z ? R.drawable.popup_fixed_alert : 0, 0, f6cVar, context);
        sf2Var.a0 = new Path();
        this.f = sf2Var;
        sf2Var.setFitItems(true);
        if (uy8Var != null) {
            c8 c = t7.c(false, false, sf2Var, R.drawable.msg_arrow_back, on6.M0(2131753742, null), false, f6cVar);
            this.a = c;
            c.setOnClickListener(new r80(uy8Var, (byte) 1));
        }
        c8 c2 = t7.c(false, false, sf2Var, R.drawable.msg_tone_on, on6.M0(2131744873, null), false, f6cVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: qf2
            public final /* synthetic */ uf2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                tf2 tf2Var2 = tf2Var;
                uf2 uf2Var = this.b;
                switch (b3) {
                    case 0:
                        uf2Var.a();
                        tf2Var2.w();
                        break;
                    case 1:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.l);
                        break;
                    case 2:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.k);
                        break;
                    case 3:
                        uf2Var.a();
                        tf2Var2.s();
                        break;
                    case 4:
                        uf2Var.a();
                        cm.f3(new fq1(tf2Var2, (byte) 29));
                        break;
                    default:
                        tf2Var2.a();
                        uf2Var.a();
                        break;
                }
            }
        });
        c8 c3 = t7.c(false, false, sf2Var, R.drawable.msg_mute_1h, on6.M0(2131747986, null), false, f6cVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) { // from class: qf2
            public final /* synthetic */ uf2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                tf2 tf2Var2 = tf2Var;
                uf2 uf2Var = this.b;
                switch (b3) {
                    case 0:
                        uf2Var.a();
                        tf2Var2.w();
                        break;
                    case 1:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.l);
                        break;
                    case 2:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.k);
                        break;
                    case 3:
                        uf2Var.a();
                        tf2Var2.s();
                        break;
                    case 4:
                        uf2Var.a();
                        cm.f3(new fq1(tf2Var2, (byte) 29));
                        break;
                    default:
                        tf2Var2.a();
                        uf2Var.a();
                        break;
                }
            }
        });
        c8 c4 = t7.c(false, false, sf2Var, R.drawable.msg_mute_1h, on6.M0(2131747986, null), false, f6cVar);
        this.e = c4;
        final byte b3 = 2;
        c4.setOnClickListener(new View.OnClickListener(this) { // from class: qf2
            public final /* synthetic */ uf2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                tf2 tf2Var2 = tf2Var;
                uf2 uf2Var = this.b;
                switch (b32) {
                    case 0:
                        uf2Var.a();
                        tf2Var2.w();
                        break;
                    case 1:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.l);
                        break;
                    case 2:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.k);
                        break;
                    case 3:
                        uf2Var.a();
                        tf2Var2.s();
                        break;
                    case 4:
                        uf2Var.a();
                        cm.f3(new fq1(tf2Var2, (byte) 29));
                        break;
                    default:
                        tf2Var2.a();
                        uf2Var.a();
                        break;
                }
            }
        });
        t7.c(false, false, sf2Var, R.drawable.msg_mute_period, on6.M0(2131747983, null), false, f6cVar).setOnClickListener(new rf2(this, context, f6cVar, i, tf2Var, (byte) 0));
        final byte b4 = 3;
        t7.c(false, false, sf2Var, R.drawable.msg_customize, on6.M0(2131747523, null), false, f6cVar).setOnClickListener(new View.OnClickListener(this) { // from class: qf2
            public final /* synthetic */ uf2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                tf2 tf2Var2 = tf2Var;
                uf2 uf2Var = this.b;
                switch (b32) {
                    case 0:
                        uf2Var.a();
                        tf2Var2.w();
                        break;
                    case 1:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.l);
                        break;
                    case 2:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.k);
                        break;
                    case 3:
                        uf2Var.a();
                        tf2Var2.s();
                        break;
                    case 4:
                        uf2Var.a();
                        cm.f3(new fq1(tf2Var2, (byte) 29));
                        break;
                    default:
                        tf2Var2.a();
                        uf2Var.a();
                        break;
                }
            }
        });
        c8 c5 = t7.c(false, false, sf2Var, 0, "", false, f6cVar);
        this.c = c5;
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener(this) { // from class: qf2
            public final /* synthetic */ uf2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                tf2 tf2Var2 = tf2Var;
                uf2 uf2Var = this.b;
                switch (b32) {
                    case 0:
                        uf2Var.a();
                        tf2Var2.w();
                        break;
                    case 1:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.l);
                        break;
                    case 2:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.k);
                        break;
                    case 3:
                        uf2Var.a();
                        tf2Var2.s();
                        break;
                    case 4:
                        uf2Var.a();
                        cm.f3(new fq1(tf2Var2, (byte) 29));
                        break;
                    default:
                        tf2Var2.a();
                        uf2Var.a();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        m7c.h(j6c.B8, f6cVar, frameLayout);
        sf2Var.a(frameLayout, zdf.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(cm.M(13.0f), cm.M(8.0f), cm.M(13.0f), cm.M(8.0f));
        textView.setTextSize(1, 13.0f);
        m7c.X(textView, j6c.y8, f6cVar);
        frameLayout.setTag(R.id.fit_width_tag, 1);
        textView.setTag(R.id.fit_width_tag, 1);
        sf2Var.a(textView, zdf.o(-2, -2));
        int i2 = j6c.C5;
        w2a V = j6c.V(j6c.u0(i2, f6cVar), 0, 6);
        i7c M = m7c.M(i2);
        textView.setBackground(V);
        m7c.j(textView, V, null, M, f6cVar);
        final byte b6 = 5;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: qf2
            public final /* synthetic */ uf2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                tf2 tf2Var2 = tf2Var;
                uf2 uf2Var = this.b;
                switch (b32) {
                    case 0:
                        uf2Var.a();
                        tf2Var2.w();
                        break;
                    case 1:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.l);
                        break;
                    case 2:
                        uf2Var.a();
                        tf2Var2.B(uf2Var.k);
                        break;
                    case 3:
                        uf2Var.a();
                        tf2Var2.s();
                        break;
                    case 4:
                        uf2Var.a();
                        cm.f3(new fq1(tf2Var2, (byte) 29));
                        break;
                    default:
                        tf2Var2.a();
                        uf2Var.a();
                        break;
                }
            }
        });
    }

    public static String b(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = (i3 - (i4 * 3600)) / 60;
        if (i2 != 0) {
            sb.append(i2);
            sb.append(on6.M0(2131745296, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(on6.M0(2131745295, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(on6.M0(2131745294, null));
        }
        return on6.a0("MuteForButton", null, 2131747984, sb.toString());
    }

    public static void c(c8 c8Var, int i) {
        int v0 = j6c.v0(null, i, false);
        c8Var.c(i, i);
        c8Var.i(0.1f, i);
        if (c8Var.getTextView() == null || c8Var.getTextView().getCurrentTextColor() != v0) {
            c8Var.d(v0, v0);
            c8Var.setSelectorColor(j6c.p1(0.1f, v0));
        }
    }

    public final void a() {
        o8 o8Var = this.h;
        if (o8Var != null) {
            o8Var.d(true);
            this.h.d(true);
        }
        this.i.dismiss();
        this.j = System.currentTimeMillis();
    }

    public final void d(e eVar, View view, float f, float f2, boolean z) {
        float measuredWidth;
        float measuredHeight;
        if (eVar.getFragmentView() != null) {
            sf2 sf2Var = this.f;
            o8 o8Var = new o8(sf2Var, -2, -2);
            this.h = o8Var;
            o8Var.e = true;
            o8Var.c = (short) 220;
            o8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(R.style.PopupContextAnimation);
            this.h.setFocusable(true);
            sf2Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
            this.h.setInputMethodMode(2);
            this.h.getContentView().setFocusableInTouchMode(true);
            while (view != eVar.getFragmentView()) {
                if (view.getParent() == null) {
                    return;
                }
                f += view.getX();
                f2 += view.getY();
                view = (View) view.getParent();
            }
            if (z) {
                measuredWidth = f - cm.O(8.0f);
                measuredHeight = cm.O(16.0f);
            } else {
                measuredWidth = f - (sf2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = sf2Var.getMeasuredHeight() / 2.0f;
            }
            this.h.showAtLocation(eVar.getFragmentView(), 0, (int) measuredWidth, (int) (f2 - measuredHeight));
            this.h.b();
        }
    }

    public final void e(long j, long j2, HashSet hashSet) {
        int i;
        int i2;
        int i3;
        if (System.currentTimeMillis() - this.j < 200) {
            cm.f3(new g50((Object) this, j, j2, (Object) hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean p2 = ep7.s1(i4).p2(j, j2, null);
        c8 c8Var = this.c;
        c8 c8Var2 = this.b;
        if (p2) {
            c8Var.k(on6.M0(2131743370, null), R.drawable.msg_unmute, null);
            i = j6c.r6;
            c8Var2.setVisibility(8);
        } else {
            c8Var.k(on6.M0(2131747981, null), R.drawable.msg_mute, null);
            int i5 = j6c.k7;
            c8Var2.setVisibility(0);
            if (ep7.s1(i4).q2(j, j2)) {
                c8Var2.k(on6.M0(2131744875, null), R.drawable.msg_tone_off, null);
            } else {
                c8Var2.k(on6.M0(2131744873, null), R.drawable.msg_tone_on, null);
            }
            i = i5;
        }
        if (this.o) {
            this.a.setVisibility(8);
        }
        if (p2 || this.o) {
            i2 = 0;
            i3 = 0;
        } else {
            SharedPreferences sharedPreferences = ep7.s1(i4).c4;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        }
        c8 c8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            c8Var3.setVisibility(0);
            c8Var3.getImageView().setImageDrawable(mbc.a(i3));
            c8Var3.setText(b(i3));
        } else {
            c8Var3.setVisibility(8);
        }
        c8 c8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            c8Var4.setVisibility(0);
            c8Var4.getImageView().setImageDrawable(mbc.a(i2));
            c8Var4.setText(b(i2));
        } else {
            c8Var4.setVisibility(8);
        }
        c(c8Var, i);
        FrameLayout frameLayout = this.m;
        TextView textView = this.n;
        if (hashSet == null || hashSet.isEmpty()) {
            frameLayout.setVisibility(8);
            textView.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(cm.Q2(on6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), j6c.h6, 1, null, null));
        }
    }
}
