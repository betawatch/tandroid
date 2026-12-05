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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ee2 {
    public final b8 a;
    public final b8 b;
    public final b8 c;
    public final b8 d;
    public final b8 e;
    public final ce2 f;
    public final int g;
    public n8 h;
    public final de2 i;
    public long j;
    public int k;
    public int l;
    public final FrameLayout m;
    public final TextView n;
    public boolean o;

    public ee2(Context context, int i, up8 up8Var, boolean z, final de2 de2Var, hvb hvbVar) {
        final byte b = 1;
        this.g = i;
        this.i = de2Var;
        final byte b2 = 0;
        ce2 ce2Var = new ce2(z ? R.drawable.popup_fixed_alert : 0, 0, hvbVar, context);
        ce2Var.U = new Path();
        this.f = ce2Var;
        ce2Var.setFitItems(true);
        if (up8Var != null) {
            b8 c = s7.c(false, false, ce2Var, R.drawable.msg_arrow_back, ag6.M0(2131753741, null), false, hvbVar);
            this.a = c;
            c.setOnClickListener(new v70(up8Var, (byte) 1));
        }
        b8 c2 = s7.c(false, false, ce2Var, R.drawable.msg_tone_on, ag6.M0(2131744947, null), false, hvbVar);
        this.b = c2;
        c2.setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b3) {
                    case 0:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.r(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.r(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.o();
                        break;
                    case 4:
                        ee2Var.a();
                        pl.e3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.h();
                        ee2Var.a();
                        break;
                }
            }
        });
        b8 c3 = s7.c(false, false, ce2Var, R.drawable.msg_mute_1h, ag6.M0(2131748054, null), false, hvbVar);
        this.d = c3;
        c3.setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b3) {
                    case 0:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.r(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.r(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.o();
                        break;
                    case 4:
                        ee2Var.a();
                        pl.e3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.h();
                        ee2Var.a();
                        break;
                }
            }
        });
        b8 c4 = s7.c(false, false, ce2Var, R.drawable.msg_mute_1h, ag6.M0(2131748054, null), false, hvbVar);
        this.e = c4;
        final byte b3 = 2;
        c4.setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b32) {
                    case 0:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.r(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.r(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.o();
                        break;
                    case 4:
                        ee2Var.a();
                        pl.e3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.h();
                        ee2Var.a();
                        break;
                }
            }
        });
        s7.c(false, false, ce2Var, R.drawable.msg_mute_period, ag6.M0(2131748051, null), false, hvbVar).setOnClickListener(new ae2(this, context, hvbVar, i, de2Var, (byte) 0));
        final byte b4 = 3;
        s7.c(false, false, ce2Var, R.drawable.msg_customize, ag6.M0(2131747591, null), false, hvbVar).setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b4;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b32) {
                    case 0:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.r(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.r(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.o();
                        break;
                    case 4:
                        ee2Var.a();
                        pl.e3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.h();
                        ee2Var.a();
                        break;
                }
            }
        });
        b8 c5 = s7.c(false, false, ce2Var, 0, "", false, hvbVar);
        this.c = c5;
        final byte b5 = 4;
        c5.setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b5;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b32) {
                    case 0:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.r(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.r(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.o();
                        break;
                    case 4:
                        ee2Var.a();
                        pl.e3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.h();
                        ee2Var.a();
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.m = frameLayout;
        jwb.h(lvb.H8, hvbVar, frameLayout);
        ce2Var.a(frameLayout, j0f.o(-1, 8));
        TextView textView = new TextView(context);
        this.n = textView;
        textView.setPadding(pl.M(13.0f), pl.M(8.0f), pl.M(13.0f), pl.M(8.0f));
        textView.setTextSize(1, 13.0f);
        jwb.X(textView, lvb.E8, hvbVar);
        frameLayout.setTag(R.id.fit_width_tag, 1);
        textView.setTag(R.id.fit_width_tag, 1);
        ce2Var.a(textView, j0f.o(-2, -2));
        int i2 = lvb.I5;
        fg0 Y = lvb.Y(lvb.v0(i2, hvbVar), 0, 6);
        fwb M = jwb.M(i2);
        textView.setBackground(Y);
        jwb.j(textView, Y, null, M, hvbVar);
        final byte b6 = 5;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: zd2
            public final /* synthetic */ ee2 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b6;
                de2 de2Var2 = de2Var;
                ee2 ee2Var = this.b;
                switch (b32) {
                    case 0:
                        ee2Var.a();
                        de2Var2.p();
                        break;
                    case 1:
                        ee2Var.a();
                        de2Var2.r(ee2Var.l);
                        break;
                    case 2:
                        ee2Var.a();
                        de2Var2.r(ee2Var.k);
                        break;
                    case 3:
                        ee2Var.a();
                        de2Var2.o();
                        break;
                    case 4:
                        ee2Var.a();
                        pl.e3(new be2(de2Var2, (byte) 0));
                        break;
                    default:
                        de2Var2.h();
                        ee2Var.a();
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
            sb.append(ag6.M0(2131745364, null));
        }
        if (i4 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i4);
            sb.append(ag6.M0(2131745363, null));
        }
        if (i5 != 0) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(i5);
            sb.append(ag6.M0(2131745362, null));
        }
        return ag6.a0("MuteForButton", null, 2131748052, sb.toString());
    }

    public static void c(b8 b8Var, int i) {
        int w0 = lvb.w0(null, i, false);
        b8Var.c(i, i);
        b8Var.h(0.1f, i);
        if (b8Var.getTextView() == null || b8Var.getTextView().getCurrentTextColor() != w0) {
            b8Var.d(w0, w0);
            b8Var.setSelectorColor(lvb.p1(0.1f, w0));
        }
    }

    public final void a() {
        n8 n8Var = this.h;
        if (n8Var != null) {
            n8Var.d(true);
            this.h.d(true);
        }
        this.i.dismiss();
        this.j = System.currentTimeMillis();
    }

    public final void d(e eVar, View view, float f, float f2, boolean z) {
        float measuredWidth;
        float measuredHeight;
        if (eVar.getFragmentView() != null) {
            ce2 ce2Var = this.f;
            n8 n8Var = new n8(ce2Var, -2, -2);
            this.h = n8Var;
            n8Var.e = true;
            n8Var.c = (short) 220;
            n8Var.setOutsideTouchable(true);
            this.h.setClippingEnabled(true);
            this.h.setAnimationStyle(R.style.PopupContextAnimation);
            this.h.setFocusable(true);
            ce2Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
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
                measuredWidth = f - pl.O(8.0f);
                measuredHeight = pl.O(16.0f);
            } else {
                measuredWidth = f - (ce2Var.getMeasuredWidth() / 2.0f);
                measuredHeight = ce2Var.getMeasuredHeight() / 2.0f;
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
            pl.e3(new l40((Object) this, j, j2, (Object) hashSet, (byte) 1));
            return;
        }
        int i4 = this.g;
        boolean p2 = kh7.s1(i4).p2(j, j2, null);
        b8 b8Var = this.c;
        b8 b8Var2 = this.b;
        if (p2) {
            b8Var.j(ag6.M0(2131743444, null), R.drawable.msg_unmute, null);
            i = lvb.x6;
            b8Var2.setVisibility(8);
        } else {
            b8Var.j(ag6.M0(2131748049, null), R.drawable.msg_mute, null);
            int i5 = lvb.q7;
            b8Var2.setVisibility(0);
            if (kh7.s1(i4).q2(j, j2)) {
                b8Var2.j(ag6.M0(2131744949, null), R.drawable.msg_tone_off, null);
            } else {
                b8Var2.j(ag6.M0(2131744947, null), R.drawable.msg_tone_on, null);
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
            SharedPreferences sharedPreferences = kh7.s1(i4).Z3;
            i3 = sharedPreferences.getInt("last_selected_mute_until_time", 0);
            i2 = sharedPreferences.getInt("last_selected_mute_until_time2", 0);
        }
        b8 b8Var3 = this.d;
        if (i3 != 0) {
            this.l = i3;
            b8Var3.setVisibility(0);
            b8Var3.getImageView().setImageDrawable(e0c.a(i3));
            b8Var3.setText(b(i3));
        } else {
            b8Var3.setVisibility(8);
        }
        b8 b8Var4 = this.e;
        if (i2 != 0) {
            this.k = i2;
            b8Var4.setVisibility(0);
            b8Var4.getImageView().setImageDrawable(e0c.a(i2));
            b8Var4.setText(b(i2));
        } else {
            b8Var4.setVisibility(8);
        }
        c(b8Var, i);
        FrameLayout frameLayout = this.m;
        TextView textView = this.n;
        if (hashSet == null || hashSet.isEmpty()) {
            frameLayout.setVisibility(8);
            textView.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
            textView.setVisibility(0);
            textView.setText(pl.P2(ag6.G(hashSet.size(), "TopicNotificationsExceptions", new Object[0]), lvb.n6, 1, null, null));
        }
    }
}
