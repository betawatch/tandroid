package org.telegram.ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f0 extends to9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // zo9
    public final int b() {
        return this.e.R0;
    }

    @Override // zo9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ThemeActivity themeActivity = this.e;
        if (i == themeActivity.e0 || i == themeActivity.O || i == themeActivity.f0 || i == themeActivity.c0 || i == themeActivity.T || i == themeActivity.U || i == themeActivity.Q || i == themeActivity.P) {
            return 1;
        }
        if (i == themeActivity.j0 || i == themeActivity.d0 || i == themeActivity.C0 || i == themeActivity.I0 || i == themeActivity.O0) {
            return 2;
        }
        if (i == themeActivity.z0 || i == themeActivity.Z || i == themeActivity.g0 || i == themeActivity.S || i == themeActivity.l0 || i == themeActivity.v0 || i == themeActivity.s0 || i == themeActivity.N || i == themeActivity.Q0 || i == themeActivity.G0 || i == themeActivity.J0 || i == themeActivity.K0 || i == themeActivity.L0) {
            return 3;
        }
        if (i == themeActivity.V || i == themeActivity.W || i == themeActivity.X || i == themeActivity.Y) {
            return 4;
        }
        if (i == themeActivity.a0 || i == themeActivity.h0 || i == themeActivity.k0 || i == themeActivity.y || i == themeActivity.q0 || i == themeActivity.x || i == themeActivity.t0 || i == themeActivity.r0 || i == themeActivity.A0 || i == themeActivity.D0 || i == themeActivity.P0 || i == themeActivity.M0 || i == themeActivity.N0 || i == themeActivity.m0) {
            return 5;
        }
        if (i == themeActivity.i0) {
            return 6;
        }
        if (i == themeActivity.b0 || i == themeActivity.K || i == themeActivity.I) {
            return 7;
        }
        i2 = themeActivity.raiseToListenRow;
        if (i == i2) {
            return 7;
        }
        i3 = themeActivity.pauseOnRecordRow;
        if (i == i3 || i == themeActivity.H) {
            return 7;
        }
        i4 = themeActivity.pauseOnMediaRow;
        if (i == i4 || i == themeActivity.J) {
            return 7;
        }
        i5 = themeActivity.sensitiveContentRow;
        if (i == i5) {
            return 7;
        }
        i6 = themeActivity.textSizeRow;
        if (i == i6) {
            return 8;
        }
        if (i == themeActivity.u0) {
            return 9;
        }
        i7 = themeActivity.nightThemeRow;
        if (i == i7) {
            return 10;
        }
        i8 = themeActivity.browserRow;
        if (i == i8) {
            return 10;
        }
        if (i == themeActivity.w0) {
            return 11;
        }
        if (i == themeActivity.y0) {
            return 12;
        }
        i9 = themeActivity.bubbleRadiusRow;
        if (i == i9) {
            return 13;
        }
        i10 = themeActivity.backgroundRow;
        if (i == i10 || i == themeActivity.F0) {
            return 14;
        }
        i11 = themeActivity.createNewThemeRow;
        if (i == i11) {
            return 14;
        }
        i12 = themeActivity.liteModeRow;
        if (i == i12) {
            return 14;
        }
        i13 = themeActivity.stickersRow;
        if (i == i13 || i == themeActivity.H0) {
            return 14;
        }
        if (i == themeActivity.B0) {
            return 15;
        }
        if (i == themeActivity.E0) {
            return 16;
        }
        if (i == themeActivity.x0) {
            return 17;
        }
        if (i == themeActivity.L || i == themeActivity.M) {
            return 19;
        }
        i14 = themeActivity.appIconSelectorRow;
        if (i == i14) {
            return 20;
        }
        i15 = themeActivity.changeUserColor;
        if (i == i15) {
            return 21;
        }
        if (i == themeActivity.n0) {
            return 22;
        }
        return i == themeActivity.o0 ? 23 : 1;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = vp9Var.f;
        View view = vp9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            b7c b7cVar = (b7c) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (l8c.o == 0 || l8c.J == null) {
                    b7cVar.c(xo6.M0(2131753738, null), xo6.M0(2131753737, null), false, false);
                    return;
                } else {
                    b7cVar.c(xo6.M0(2131753738, null), l8c.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.e0) {
                int i15 = l8c.r;
                int i16 = i15 / 60;
                b7cVar.c(xo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.f0) {
                int i17 = l8c.s;
                int i18 = i17 / 60;
                b7cVar.c(xo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.c0) {
                b7cVar.c(xo6.M0(2131753735, "AutoNightUpdateLocation"), l8c.w, false, false);
                return;
            }
            if (i == themeActivity.U) {
                int i19 = pq7.f1().getInt("sortContactsBy", 0);
                b7cVar.c(xo6.M0(2131744815, "SortBy"), i19 == 0 ? xo6.M0(2131751523, "Default") : i19 == 1 ? xo6.M0(2131744811, "FirstName") : xo6.M0(2131744810, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.T) {
                b7cVar.b(xo6.M0(2131748903, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.O) {
                int i20 = yxa.o1;
                b7cVar.c(xo6.M0(2131751290, "DistanceUnits"), i20 == 0 ? xo6.M0(2131751289, "DistanceUnitsAutomatic") : i20 == 1 ? xo6.M0(2131751288, "DistanceUnitsKilometers") : xo6.M0(2131751287, "DistanceUnitsMiles"), themeActivity.W0, themeActivity.L0 >= 0);
                themeActivity.W0 = false;
                return;
            } else if (i == themeActivity.P) {
                b7cVar.c(xo6.M0(2131745358, null), hea.a().a, themeActivity.X0, false);
                return;
            } else {
                if (i == themeActivity.Q) {
                    b7cVar.c(xo6.M0(2131748070, null), xo6.M0(yxa.p0 ? 2131748068 : 2131748069, null), themeActivity.V0, false);
                    themeActivity.V0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            s5c s5cVar = (s5c) view;
            s5cVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                s5cVar.setText(xo6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (l8c.q * 100.0f))));
                return;
            }
            if (i == themeActivity.d0) {
                s5cVar.setText(ThemeActivity.F0());
                return;
            }
            if (i == themeActivity.C0) {
                s5cVar.setText(xo6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                s5cVar.setText(xo6.M0(2131748501, "LiteModeInfo"));
                return;
            } else {
                s5cVar.setFixedSize(12);
                s5cVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            tbc tbcVar = (tbc) view;
            if (i == themeActivity.V) {
                tbcVar.a(xo6.M0(2131753747, "AutoNightDisabled"), l8c.o == 0, true);
                return;
            }
            if (i == themeActivity.W) {
                tbcVar.a(xo6.M0(2131753741, "AutoNightScheduled"), l8c.o == 1, true);
                return;
            } else if (i == themeActivity.X) {
                tbcVar.a(xo6.M0(2131753750, "AutoNightAdaptive"), l8c.o == 2, themeActivity.Y != -1);
                return;
            } else {
                if (i == themeActivity.Y) {
                    tbcVar.a(xo6.M0(2131753740, "AutoNightSystemDefault"), l8c.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            xr5 xr5Var = (xr5) view;
            if (i == themeActivity.a0) {
                xr5Var.setText(xo6.M0(2131753742, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.h0) {
                xr5Var.setText(xo6.M0(2131753749, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.k0) {
                xr5Var.setText(xo6.M0(2131753743, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                xr5Var.setText(xo6.M0(2131745542, "SETTINGS"));
                return;
            }
            if (i == themeActivity.q0) {
                if (themeActivity.f == 3) {
                    xr5Var.setText(xo6.M0(2131752782, "BuildMyOwnTheme"));
                    return;
                } else {
                    xr5Var.setText(xo6.M0(2131751934, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                xr5Var.setText(xo6.M0(2131743637, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.t0) {
                xr5Var.setText(xo6.M0(2131752149, "ChatList"));
                return;
            }
            if (i == themeActivity.r0) {
                xr5Var.setText(xo6.M0(2131752783, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.A0) {
                xr5Var.setText(xo6.M0(2131752146, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.D0) {
                xr5Var.setText(xo6.M0(2131745204, "SelectTheme"));
                return;
            }
            if (i == themeActivity.P0) {
                xr5Var.setText(xo6.M0(2131754193, null));
                return;
            }
            if (i == themeActivity.N0) {
                xr5Var.setText(xo6.M0(2131747327, "OtherSettings"));
                return;
            } else if (i == themeActivity.M0) {
                xr5Var.setText(xo6.M0(2131748296, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.m0) {
                    xr5Var.setText(xo6.M0(2131748107, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((b21) view).setProgress(l8c.q);
            return;
        }
        if (i14 == 7) {
            g5c g5cVar = (g5c) view;
            if (i == themeActivity.b0) {
                g5cVar.f(xo6.M0(2131753745, "AutoNightLocation"), l8c.p, true);
                return;
            }
            if (i == themeActivity.R) {
                g5cVar.f(xo6.M0(2131751080, "EnableAnimations"), pq7.f1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.K) {
                g5cVar.f(xo6.M0(2131745185, "SendByEnter"), pq7.f1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.I) {
                g5cVar.g(xo6.M0(2131745986, "RaiseToSpeak"), xo6.M0(2131745985, "RaiseToSpeakInfo"), yxa.m0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                g5cVar.g(xo6.M0(2131745988, "RaiseToListen"), xo6.M0(2131745987, "RaiseToListenInfo"), yxa.n0, true, true);
                return;
            }
            if (i == themeActivity.J) {
                g5cVar.g(xo6.M0(2131747815, "NextMediaTap"), xo6.M0(2131747814, "NextMediaTapInfo"), yxa.o0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                g5cVar.g(xo6.M0(2131746993, null), xo6.M0(2131746992, "PauseMusicOnRecordInfo"), yxa.z0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                g5cVar.f(xo6.M0(2131746994, null), yxa.A0, true);
                return;
            }
            if (i == themeActivity.H) {
                g5cVar.g(xo6.M0(2131751361, "DirectShare"), xo6.M0(2131751360, "DirectShareInfo"), yxa.s0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                g5cVar.g(xo6.M0(2131744883, null), xo6.M0(2131744882, null), themeActivity.getMessagesController().l5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((yi3) view).a();
                return;
            }
            if (i14 == 19) {
                bk9 bk9Var = (bk9) view;
                if (i == themeActivity.L) {
                    bk9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    bk9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((hk8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                ((c9c) view).d(xo6.M0(themeActivity.p0 == 1 ? 2131748103 : 2131748105, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    u48 u48Var = (u48) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            u48Var.b(xo6.M0(2131748848, null), xo6.M0(2131748847, null), R.drawable.msg2_language, themeActivity.getMessagesController().V2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = l8c.o != 0;
                        String A0 = z ? l8c.A0() : xo6.M0(2131753737, "AutoNightThemeOff");
                        if (z) {
                            int i21 = l8c.o;
                            A0 = yz6.m(i21 == 1 ? xo6.M0(2131753741, "AutoNightScheduled") : i21 == 3 ? xo6.M0(2131753740, "AutoNightSystemDefault") : xo6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                        }
                        u48Var.b(xo6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
                        break;
                    }
                    break;
                case 11:
                    if (this.d) {
                        themeActivity.c.I1(themeActivity.b.getMeasuredWidth());
                        this.d = false;
                        break;
                    }
                    break;
                case 12:
                    uo9 uo9Var = (uo9) view;
                    g0 g0Var = (g0) uo9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((di6) uo9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - cn.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        c5c c5cVar = (c5c) view;
        c5cVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            c5cVar.setSubtitle(null);
            int i22 = l8c.k6;
            c5cVar.g(i22, i22);
            String M0 = xo6.M0(2131752493, null);
            i11 = themeActivity.changeUserColor;
            c5cVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.F0) {
            c5cVar.setSubtitle(null);
            int i23 = l8c.k6;
            c5cVar.g(i23, i23);
            c5cVar.o(R.drawable.msg_theme, xo6.M0(2131751204, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            c5cVar.setSubtitle(null);
            int i24 = l8c.k6;
            c5cVar.g(i24, i24);
            c5cVar.o(R.drawable.msg_colors, xo6.M0(2131751635, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            c5cVar.g(l8c.D5, l8c.A6);
            c5cVar.o(R.drawable.msg2_animations, xo6.M0(2131748502, null), true);
            c5cVar.setSubtitle(xo6.M0(2131748501, null));
            c5cVar.x = (byte) 60;
            c5cVar.s = 64;
            c5cVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            c5cVar.g(l8c.D5, l8c.A6);
            c5cVar.o(R.drawable.msg2_sticker, xo6.M0(2131744307, null), true);
            c5cVar.setSubtitle(xo6.M0(2131744306, null));
            c5cVar.s = 64;
            c5cVar.x = (byte) 60;
            c5cVar.y = 20;
            return;
        }
        if (i == themeActivity.H0) {
            c5cVar.g(l8c.D5, l8c.A6);
            c5cVar.o(R.drawable.msg2_speech, xo6.M0(2131744754, null), false);
            c5cVar.setSubtitle(xo6.M0(2131744780, null));
            c5cVar.s = 64;
            c5cVar.x = (byte) 60;
            c5cVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, tbc] */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.view.View, rk8] */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View, yi3] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, java.lang.Object, qt, uo9] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, z8c] */
    /* JADX WARN: Type inference failed for: r1v8, types: [w8c] */
    /* JADX WARN: Type inference failed for: r1v9, types: [v0c] */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        ?? tbcVar;
        View view;
        int i2;
        hx5 hx5Var;
        int i3;
        int i4;
        h8c h8cVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new b7c(context);
                break;
            case 2:
                view = new s5c(context);
                break;
            case 3:
                view = new qva(context, (dg9) null);
                break;
            case 4:
                tbcVar = new tbc(context);
                tbcVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                tbcVar.a = textView;
                n9c.X(textView, l8c.A6, null);
                j19.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((xo6.a0 ? 5 : 3) | 16);
                boolean z = xo6.a0;
                tbcVar.addView(textView, mgf.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                tbcVar.b = imageView;
                n9c.s(imageView, l8c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                tbcVar.addView(imageView, mgf.d(19, 14.0f, (xo6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = tbcVar;
                break;
            case 5:
                view = new xr5(context);
                break;
            case 6:
                view = new y8c(this, context);
                break;
            case 7:
                view = new g5c(context);
                break;
            case 8:
                view = new g9c(themeActivity, context);
                break;
            case 9:
                tbcVar = new z8c(context, (byte) 0);
                tbcVar.b = new ve2[2];
                tbcVar.setOrientation(0);
                tbcVar.setPadding(cn.M(21.0f), cn.M(10.0f), cn.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    ve2[] ve2VarArr = (ve2[]) tbcVar.b;
                    if (i5 >= ve2VarArr.length) {
                        view = tbcVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        ve2 ve2Var = new ve2(context, (byte) 0);
                        ve2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ve2Var.e = textPaint;
                        ve2Var.setWillNotDraw(false);
                        ve2Var.c = z2;
                        ve2Var.setContentDescription(xo6.M0(z2 ? 2131752147 : 2131752148, null));
                        textPaint.setTextSize(cn.M(13.0f));
                        ue2 ue2Var = new ue2(ve2Var, context);
                        ve2Var.d = ue2Var;
                        ue2Var.setSize(cn.M(20.0f));
                        ve2Var.addView(ue2Var, mgf.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = yxa.l1;
                        ue2Var.a(!z2 ? z3 : !z3, false);
                        ve2VarArr[i5] = ve2Var;
                        tbcVar.addView(((ve2[]) tbcVar.b)[i5], mgf.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((ve2[]) tbcVar.b)[i5].setOnClickListener(new x6(r0, tbcVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new u48(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                a9c a9cVar = new a9c(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = a9cVar;
                a9cVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new hp9(-1, cn.M(148.0f)));
                view = view2;
                break;
            case 12:
                final b9c b9cVar = new b9c(context, h8cVar, b);
                b9cVar.setFocusable(false);
                b9cVar.setItemAnimator(null);
                b9cVar.setLayoutAnimation(null);
                b9cVar.setPadding(cn.M(11.0f), 0, cn.M(11.0f), 0);
                b9cVar.setClipToPadding(false);
                di6 di6Var = new di6();
                di6Var.i1(0);
                b9cVar.setLayoutManager(di6Var);
                final g0 g0Var = new g0(themeActivity, context);
                b9cVar.setAdapter(g0Var);
                b9cVar.setOnItemClickListener(new io9() { // from class: org.telegram.ui.e0
                    @Override // io9
                    public final void d(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        k8c B0 = b2 == 1 ? l8c.J : l8c.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new hbc(B0, false, 1, false, b2 == 1));
                        } else {
                            j8c j8cVar = (j8c) g0Var2.e.get(i6);
                            int i7 = B0.c0;
                            int i8 = j8cVar.a;
                            if (i7 != i8) {
                                l8c.K1(B0, b2 == 1, i8, view3);
                                h64.r(B0, j8cVar.a);
                                l8c.M1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new hbc(B0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = cn.M(52.0f);
                        int i9 = left - M;
                        b9c b9cVar2 = b9cVar;
                        if (i9 < 0) {
                            b9cVar2.C0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > b9cVar2.getMeasuredWidth()) {
                                b9cVar2.C0(i10 - b9cVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = b9cVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = b9cVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                b9cVar.setOnItemLongClickListener((ko9) new l9a((Object) this, (Object) g0Var, (byte) 15));
                b9cVar.setLayoutParams(new hp9(-1, cn.M(62.0f)));
                view = b9cVar;
                break;
            case 13:
                tbcVar = new w8c(themeActivity, context);
                view = tbcVar;
                break;
            case 14:
            case 18:
            default:
                view = new c5c(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                tbcVar = new v0c(context, i2);
                view = tbcVar;
                break;
            case 16:
                hx5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                tbcVar = new rk8(context, hx5Var, 0);
                tbcVar.setImportantForAccessibility(4);
                view = tbcVar;
                break;
            case 17:
                tbcVar = new yi3(context, themeActivity, themeActivity.f);
                tbcVar.setFocusable(false);
                tbcVar.setLayoutParams(new hp9(-1, -2));
                view = tbcVar;
                break;
            case 19:
                view = new bk9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                tbcVar = new qt(context, null);
                tbcVar.i3 = new ArrayList();
                tbcVar.k3 = i3;
                tbcVar.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
                tbcVar.setFocusable(false);
                tbcVar.setItemAnimator(null);
                tbcVar.setLayoutAnimation(null);
                di6 di6Var2 = new di6(0, false);
                tbcVar.j3 = di6Var2;
                tbcVar.setLayoutManager(di6Var2);
                tbcVar.setAdapter(new lt(tbcVar, b));
                tbcVar.i(new mt(tbcVar, b));
                tbcVar.setOnItemClickListener(new kt((Object) tbcVar, themeActivity, context, b));
                tbcVar.H1();
                view = tbcVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new hk8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                sk7 sk7Var = new sk7(context);
                sk7Var.setDelegate(new l9a((Object) this, (Object) sk7Var, (byte) 14));
                view = sk7Var;
                break;
            case 23:
                c9c c9cVar = new c9c(context);
                c9cVar.H = -1;
                c9cVar.I = 1.0f;
                view = c9cVar;
                break;
        }
        return new eo9(view);
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        if (vp9Var.f == 4) {
            ((tbc) vp9Var.a).setTypeChecked(vp9Var.b() == l8c.o);
        }
    }
}
