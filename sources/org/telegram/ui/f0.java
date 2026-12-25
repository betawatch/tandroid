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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f0 extends tn9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // zn9
    public final int b() {
        return this.e.R0;
    }

    @Override // zn9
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

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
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
        int i14 = vo9Var.f;
        View view = vo9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            u5c u5cVar = (u5c) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (d7c.o == 0 || d7c.J == null) {
                    u5cVar.c(uo6.M0(2131753738, null), uo6.M0(2131753737, null), false, false);
                    return;
                } else {
                    u5cVar.c(uo6.M0(2131753738, null), d7c.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.e0) {
                int i15 = d7c.r;
                int i16 = i15 / 60;
                u5cVar.c(uo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.f0) {
                int i17 = d7c.s;
                int i18 = i17 / 60;
                u5cVar.c(uo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.c0) {
                u5cVar.c(uo6.M0(2131753735, "AutoNightUpdateLocation"), d7c.w, false, false);
                return;
            }
            if (i == themeActivity.U) {
                int i19 = cq7.g1().getInt("sortContactsBy", 0);
                u5cVar.c(uo6.M0(2131744818, "SortBy"), i19 == 0 ? uo6.M0(2131751523, "Default") : i19 == 1 ? uo6.M0(2131744814, "FirstName") : uo6.M0(2131744813, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.T) {
                u5cVar.b(uo6.M0(2131748906, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.O) {
                int i20 = xwa.o1;
                u5cVar.c(uo6.M0(2131751290, "DistanceUnits"), i20 == 0 ? uo6.M0(2131751289, "DistanceUnitsAutomatic") : i20 == 1 ? uo6.M0(2131751288, "DistanceUnitsKilometers") : uo6.M0(2131751287, "DistanceUnitsMiles"), themeActivity.W0, themeActivity.L0 >= 0);
                themeActivity.W0 = false;
                return;
            } else if (i == themeActivity.P) {
                u5cVar.c(uo6.M0(2131745361, null), hda.a().a, themeActivity.X0, false);
                return;
            } else {
                if (i == themeActivity.Q) {
                    u5cVar.c(uo6.M0(2131748073, null), uo6.M0(xwa.p0 ? 2131748071 : 2131748072, null), themeActivity.V0, false);
                    themeActivity.V0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            m4c m4cVar = (m4c) view;
            m4cVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                m4cVar.setText(uo6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (d7c.q * 100.0f))));
                return;
            }
            if (i == themeActivity.d0) {
                m4cVar.setText(ThemeActivity.F0());
                return;
            }
            if (i == themeActivity.C0) {
                m4cVar.setText(uo6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                m4cVar.setText(uo6.M0(2131748504, "LiteModeInfo"));
                return;
            } else {
                m4cVar.setFixedSize(12);
                m4cVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            kac kacVar = (kac) view;
            if (i == themeActivity.V) {
                kacVar.a(uo6.M0(2131753747, "AutoNightDisabled"), d7c.o == 0, true);
                return;
            }
            if (i == themeActivity.W) {
                kacVar.a(uo6.M0(2131753741, "AutoNightScheduled"), d7c.o == 1, true);
                return;
            } else if (i == themeActivity.X) {
                kacVar.a(uo6.M0(2131753750, "AutoNightAdaptive"), d7c.o == 2, themeActivity.Y != -1);
                return;
            } else {
                if (i == themeActivity.Y) {
                    kacVar.a(uo6.M0(2131753740, "AutoNightSystemDefault"), d7c.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            tr5 tr5Var = (tr5) view;
            if (i == themeActivity.a0) {
                tr5Var.setText(uo6.M0(2131753742, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.h0) {
                tr5Var.setText(uo6.M0(2131753749, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.k0) {
                tr5Var.setText(uo6.M0(2131753743, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                tr5Var.setText(uo6.M0(2131745545, "SETTINGS"));
                return;
            }
            if (i == themeActivity.q0) {
                if (themeActivity.f == 3) {
                    tr5Var.setText(uo6.M0(2131752782, "BuildMyOwnTheme"));
                    return;
                } else {
                    tr5Var.setText(uo6.M0(2131751934, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                tr5Var.setText(uo6.M0(2131743640, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.t0) {
                tr5Var.setText(uo6.M0(2131752149, "ChatList"));
                return;
            }
            if (i == themeActivity.r0) {
                tr5Var.setText(uo6.M0(2131752783, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.A0) {
                tr5Var.setText(uo6.M0(2131752146, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.D0) {
                tr5Var.setText(uo6.M0(2131745207, "SelectTheme"));
                return;
            }
            if (i == themeActivity.P0) {
                tr5Var.setText(uo6.M0(2131754193, null));
                return;
            }
            if (i == themeActivity.N0) {
                tr5Var.setText(uo6.M0(2131747330, "OtherSettings"));
                return;
            } else if (i == themeActivity.M0) {
                tr5Var.setText(uo6.M0(2131748299, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.m0) {
                    tr5Var.setText(uo6.M0(2131748110, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((z11) view).setProgress(d7c.q);
            return;
        }
        if (i14 == 7) {
            a4c a4cVar = (a4c) view;
            if (i == themeActivity.b0) {
                a4cVar.f(uo6.M0(2131753745, "AutoNightLocation"), d7c.p, true);
                return;
            }
            if (i == themeActivity.R) {
                a4cVar.f(uo6.M0(2131751080, "EnableAnimations"), cq7.g1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.K) {
                a4cVar.f(uo6.M0(2131745188, "SendByEnter"), cq7.g1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.I) {
                a4cVar.g(uo6.M0(2131745989, "RaiseToSpeak"), uo6.M0(2131745988, "RaiseToSpeakInfo"), xwa.m0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                a4cVar.g(uo6.M0(2131745991, "RaiseToListen"), uo6.M0(2131745990, "RaiseToListenInfo"), xwa.n0, true, true);
                return;
            }
            if (i == themeActivity.J) {
                a4cVar.g(uo6.M0(2131747818, "NextMediaTap"), uo6.M0(2131747817, "NextMediaTapInfo"), xwa.o0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                a4cVar.g(uo6.M0(2131746996, null), uo6.M0(2131746995, "PauseMusicOnRecordInfo"), xwa.z0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                a4cVar.f(uo6.M0(2131746997, null), xwa.A0, true);
                return;
            }
            if (i == themeActivity.H) {
                a4cVar.g(uo6.M0(2131751361, "DirectShare"), uo6.M0(2131751360, "DirectShareInfo"), xwa.s0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                a4cVar.g(uo6.M0(2131744886, null), uo6.M0(2131744885, null), themeActivity.getMessagesController().m5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((wi3) view).a();
                return;
            }
            if (i14 == 19) {
                bj9 bj9Var = (bj9) view;
                if (i == themeActivity.L) {
                    bj9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    bj9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((fj8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                ((u7c) view).d(uo6.M0(themeActivity.p0 == 1 ? 2131748106 : 2131748108, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    g48 g48Var = (g48) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            g48Var.b(uo6.M0(2131748851, null), uo6.M0(2131748850, null), R.drawable.msg2_language, themeActivity.getMessagesController().W2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = d7c.o != 0;
                        String A0 = z ? d7c.A0() : uo6.M0(2131753737, "AutoNightThemeOff");
                        if (z) {
                            int i21 = d7c.o;
                            A0 = jz6.n(i21 == 1 ? uo6.M0(2131753741, "AutoNightScheduled") : i21 == 3 ? uo6.M0(2131753740, "AutoNightSystemDefault") : uo6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                        }
                        g48Var.b(uo6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
                        break;
                    }
                    break;
                case 11:
                    if (this.d) {
                        themeActivity.c.J1(themeActivity.b.getMeasuredWidth());
                        this.d = false;
                        break;
                    }
                    break;
                case 12:
                    un9 un9Var = (un9) view;
                    g0 g0Var = (g0) un9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((bi6) un9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - cn.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        w3c w3cVar = (w3c) view;
        w3cVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            w3cVar.setSubtitle(null);
            int i22 = d7c.k6;
            w3cVar.g(i22, i22);
            String M0 = uo6.M0(2131752493, null);
            i11 = themeActivity.changeUserColor;
            w3cVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.F0) {
            w3cVar.setSubtitle(null);
            int i23 = d7c.k6;
            w3cVar.g(i23, i23);
            w3cVar.o(R.drawable.msg_theme, uo6.M0(2131751204, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            w3cVar.setSubtitle(null);
            int i24 = d7c.k6;
            w3cVar.g(i24, i24);
            w3cVar.o(R.drawable.msg_colors, uo6.M0(2131751635, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            w3cVar.g(d7c.D5, d7c.A6);
            w3cVar.o(R.drawable.msg2_animations, uo6.M0(2131748505, null), true);
            w3cVar.setSubtitle(uo6.M0(2131748504, null));
            w3cVar.x = (byte) 60;
            w3cVar.s = 64;
            w3cVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            w3cVar.g(d7c.D5, d7c.A6);
            w3cVar.o(R.drawable.msg2_sticker, uo6.M0(2131744310, null), true);
            w3cVar.setSubtitle(uo6.M0(2131744309, null));
            w3cVar.s = 64;
            w3cVar.x = (byte) 60;
            w3cVar.y = 20;
            return;
        }
        if (i == themeActivity.H0) {
            w3cVar.g(d7c.D5, d7c.A6);
            w3cVar.o(R.drawable.msg2_speech, uo6.M0(2131744757, null), false);
            w3cVar.setSubtitle(uo6.M0(2131744783, null));
            w3cVar.s = 64;
            w3cVar.x = (byte) 60;
            w3cVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, kac] */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.view.View, qj8] */
    /* JADX WARN: Type inference failed for: r1v11, types: [android.view.View, wi3] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [android.view.View, android.view.ViewGroup, androidx.recyclerview.widget.RecyclerView, java.lang.Object, qt, un9] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, r7c] */
    /* JADX WARN: Type inference failed for: r1v8, types: [o7c] */
    /* JADX WARN: Type inference failed for: r1v9, types: [ozb] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        ?? kacVar;
        View view;
        int i2;
        dx5 dx5Var;
        int i3;
        int i4;
        z6c z6cVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new u5c(context);
                break;
            case 2:
                view = new m4c(context);
                break;
            case 3:
                view = new qua(context, (hd9) null);
                break;
            case 4:
                kacVar = new kac(context);
                kacVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                kacVar.a = textView;
                f8c.X(textView, d7c.A6, null);
                k09.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((uo6.a0 ? 5 : 3) | 16);
                boolean z = uo6.a0;
                kacVar.addView(textView, eff.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                kacVar.b = imageView;
                f8c.s(imageView, d7c.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                kacVar.addView(imageView, eff.d(19, 14.0f, (uo6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = kacVar;
                break;
            case 5:
                view = new tr5(context);
                break;
            case 6:
                view = new q7c(this, context);
                break;
            case 7:
                view = new a4c(context);
                break;
            case 8:
                view = new y7c(themeActivity, context);
                break;
            case 9:
                kacVar = new r7c(context, (byte) 0);
                kacVar.b = new ue2[2];
                kacVar.setOrientation(0);
                kacVar.setPadding(cn.M(21.0f), cn.M(10.0f), cn.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    ue2[] ue2VarArr = (ue2[]) kacVar.b;
                    if (i5 >= ue2VarArr.length) {
                        view = kacVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        ue2 ue2Var = new ue2(context, (byte) 0);
                        ue2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ue2Var.e = textPaint;
                        ue2Var.setWillNotDraw(false);
                        ue2Var.c = z2;
                        ue2Var.setContentDescription(uo6.M0(z2 ? 2131752147 : 2131752148, null));
                        textPaint.setTextSize(cn.M(13.0f));
                        te2 te2Var = new te2(ue2Var, context);
                        ue2Var.d = te2Var;
                        te2Var.setSize(cn.M(20.0f));
                        ue2Var.addView(te2Var, eff.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = xwa.l1;
                        te2Var.a(!z2 ? z3 : !z3, false);
                        ue2VarArr[i5] = ue2Var;
                        kacVar.addView(((ue2[]) kacVar.b)[i5], eff.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((ue2[]) kacVar.b)[i5].setOnClickListener(new x6(r0, kacVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new g48(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                s7c s7cVar = new s7c(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = s7cVar;
                s7cVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new ho9(-1, cn.M(148.0f)));
                view = view2;
                break;
            case 12:
                final t7c t7cVar = new t7c(context, z6cVar, b);
                t7cVar.setFocusable(false);
                t7cVar.setItemAnimator(null);
                t7cVar.setLayoutAnimation(null);
                t7cVar.setPadding(cn.M(11.0f), 0, cn.M(11.0f), 0);
                t7cVar.setClipToPadding(false);
                bi6 bi6Var = new bi6();
                bi6Var.i1(0);
                t7cVar.setLayoutManager(bi6Var);
                final g0 g0Var = new g0(themeActivity, context);
                t7cVar.setAdapter(g0Var);
                t7cVar.setOnItemClickListener(new in9() { // from class: org.telegram.ui.e0
                    @Override // in9
                    public final void d(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        c7c B0 = b2 == 1 ? d7c.J : d7c.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new y9c(B0, false, 1, false, b2 == 1));
                        } else {
                            b7c b7cVar = (b7c) g0Var2.e.get(i6);
                            int i7 = B0.c0;
                            int i8 = b7cVar.a;
                            if (i7 != i8) {
                                d7c.K1(B0, b2 == 1, i8, view3);
                                f64.r(B0, b7cVar.a);
                                d7c.M1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new y9c(B0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = cn.M(52.0f);
                        int i9 = left - M;
                        t7c t7cVar2 = t7cVar;
                        if (i9 < 0) {
                            t7cVar2.C0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > t7cVar2.getMeasuredWidth()) {
                                t7cVar2.C0(i10 - t7cVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = t7cVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = t7cVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                t7cVar.setOnItemLongClickListener((kn9) new l8a((Object) this, (Object) g0Var, (byte) 15));
                t7cVar.setLayoutParams(new ho9(-1, cn.M(62.0f)));
                view = t7cVar;
                break;
            case 13:
                kacVar = new o7c(themeActivity, context);
                view = kacVar;
                break;
            case 14:
            case 18:
            default:
                view = new w3c(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                kacVar = new ozb(context, i2);
                view = kacVar;
                break;
            case 16:
                dx5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                kacVar = new qj8(context, dx5Var, 0);
                kacVar.setImportantForAccessibility(4);
                view = kacVar;
                break;
            case 17:
                kacVar = new wi3(context, themeActivity, themeActivity.f);
                kacVar.setFocusable(false);
                kacVar.setLayoutParams(new ho9(-1, -2));
                view = kacVar;
                break;
            case 19:
                view = new bj9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                kacVar = new qt(context, null);
                kacVar.i3 = new ArrayList();
                kacVar.k3 = i3;
                kacVar.setPadding(0, cn.M(12.0f), 0, cn.M(12.0f));
                kacVar.setFocusable(false);
                kacVar.setItemAnimator(null);
                kacVar.setLayoutAnimation(null);
                bi6 bi6Var2 = new bi6(0, false);
                kacVar.j3 = bi6Var2;
                kacVar.setLayoutManager(bi6Var2);
                kacVar.setAdapter(new lt(kacVar, b));
                kacVar.i(new mt(kacVar, b));
                kacVar.setOnItemClickListener(new kt((Object) kacVar, themeActivity, context, b));
                kacVar.I1();
                view = kacVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new fj8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                dk7 dk7Var = new dk7(context);
                dk7Var.setDelegate(new l8a((Object) this, (Object) dk7Var, (byte) 14));
                view = dk7Var;
                break;
            case 23:
                u7c u7cVar = new u7c(context);
                u7cVar.H = -1;
                u7cVar.I = 1.0f;
                view = u7cVar;
                break;
        }
        return new en9(view);
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        if (vo9Var.f == 4) {
            ((kac) vo9Var.a).setTypeChecked(vo9Var.b() == d7c.o);
        }
    }
}
