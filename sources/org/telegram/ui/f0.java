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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f0 extends on9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // un9
    public final int b() {
        return this.e.R0;
    }

    @Override // un9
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

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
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
        int i14 = qo9Var.f;
        View view = qo9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            wod wodVar = (wod) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (fqd.o == 0 || fqd.J == null) {
                    wodVar.c(oo6.M0(2131753738, null), oo6.M0(2131753737, null), false, false);
                    return;
                } else {
                    wodVar.c(oo6.M0(2131753738, null), fqd.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.e0) {
                int i15 = fqd.r;
                int i16 = i15 / 60;
                wodVar.c(oo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.f0) {
                int i17 = fqd.s;
                int i18 = i17 / 60;
                wodVar.c(oo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.c0) {
                wodVar.c(oo6.M0(2131753735, "AutoNightUpdateLocation"), fqd.w, false, false);
                return;
            }
            if (i == themeActivity.U) {
                int i19 = wp7.g1().getInt("sortContactsBy", 0);
                wodVar.c(oo6.M0(2131744818, "SortBy"), i19 == 0 ? oo6.M0(2131751523, "Default") : i19 == 1 ? oo6.M0(2131744814, "FirstName") : oo6.M0(2131744813, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.T) {
                wodVar.b(oo6.M0(2131748906, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.O) {
                int i20 = pwa.o1;
                wodVar.c(oo6.M0(2131751290, "DistanceUnits"), i20 == 0 ? oo6.M0(2131751289, "DistanceUnitsAutomatic") : i20 == 1 ? oo6.M0(2131751288, "DistanceUnitsKilometers") : oo6.M0(2131751287, "DistanceUnitsMiles"), themeActivity.W0, themeActivity.L0 >= 0);
                themeActivity.W0 = false;
                return;
            } else if (i == themeActivity.P) {
                wodVar.c(oo6.M0(2131745361, null), ada.a().a, themeActivity.X0, false);
                return;
            } else {
                if (i == themeActivity.Q) {
                    wodVar.c(oo6.M0(2131748073, null), oo6.M0(pwa.p0 ? 2131748071 : 2131748072, null), themeActivity.V0, false);
                    themeActivity.V0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            ond ondVar = (ond) view;
            ondVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                ondVar.setText(oo6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (fqd.q * 100.0f))));
                return;
            }
            if (i == themeActivity.d0) {
                ondVar.setText(ThemeActivity.F0());
                return;
            }
            if (i == themeActivity.C0) {
                ondVar.setText(oo6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                ondVar.setText(oo6.M0(2131748504, "LiteModeInfo"));
                return;
            } else {
                ondVar.setFixedSize(12);
                ondVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            ntd ntdVar = (ntd) view;
            if (i == themeActivity.V) {
                ntdVar.a(oo6.M0(2131753747, "AutoNightDisabled"), fqd.o == 0, true);
                return;
            }
            if (i == themeActivity.W) {
                ntdVar.a(oo6.M0(2131753741, "AutoNightScheduled"), fqd.o == 1, true);
                return;
            } else if (i == themeActivity.X) {
                ntdVar.a(oo6.M0(2131753750, "AutoNightAdaptive"), fqd.o == 2, themeActivity.Y != -1);
                return;
            } else {
                if (i == themeActivity.Y) {
                    ntdVar.a(oo6.M0(2131753740, "AutoNightSystemDefault"), fqd.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            mr5 mr5Var = (mr5) view;
            if (i == themeActivity.a0) {
                mr5Var.setText(oo6.M0(2131753742, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.h0) {
                mr5Var.setText(oo6.M0(2131753749, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.k0) {
                mr5Var.setText(oo6.M0(2131753743, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                mr5Var.setText(oo6.M0(2131745545, "SETTINGS"));
                return;
            }
            if (i == themeActivity.q0) {
                if (themeActivity.f == 3) {
                    mr5Var.setText(oo6.M0(2131752782, "BuildMyOwnTheme"));
                    return;
                } else {
                    mr5Var.setText(oo6.M0(2131751934, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                mr5Var.setText(oo6.M0(2131743640, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.t0) {
                mr5Var.setText(oo6.M0(2131752149, "ChatList"));
                return;
            }
            if (i == themeActivity.r0) {
                mr5Var.setText(oo6.M0(2131752783, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.A0) {
                mr5Var.setText(oo6.M0(2131752146, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.D0) {
                mr5Var.setText(oo6.M0(2131745207, "SelectTheme"));
                return;
            }
            if (i == themeActivity.P0) {
                mr5Var.setText(oo6.M0(2131754193, null));
                return;
            }
            if (i == themeActivity.N0) {
                mr5Var.setText(oo6.M0(2131747330, "OtherSettings"));
                return;
            } else if (i == themeActivity.M0) {
                mr5Var.setText(oo6.M0(2131748299, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.m0) {
                    mr5Var.setText(oo6.M0(2131748110, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((u11) view).setProgress(fqd.q);
            return;
        }
        if (i14 == 7) {
            cnd cndVar = (cnd) view;
            if (i == themeActivity.b0) {
                cndVar.f(oo6.M0(2131753745, "AutoNightLocation"), fqd.p, true);
                return;
            }
            if (i == themeActivity.R) {
                cndVar.f(oo6.M0(2131751080, "EnableAnimations"), wp7.g1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.K) {
                cndVar.f(oo6.M0(2131745188, "SendByEnter"), wp7.g1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.I) {
                cndVar.g(oo6.M0(2131745989, "RaiseToSpeak"), oo6.M0(2131745988, "RaiseToSpeakInfo"), pwa.m0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                cndVar.g(oo6.M0(2131745991, "RaiseToListen"), oo6.M0(2131745990, "RaiseToListenInfo"), pwa.n0, true, true);
                return;
            }
            if (i == themeActivity.J) {
                cndVar.g(oo6.M0(2131747818, "NextMediaTap"), oo6.M0(2131747817, "NextMediaTapInfo"), pwa.o0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                cndVar.g(oo6.M0(2131746996, null), oo6.M0(2131746995, "PauseMusicOnRecordInfo"), pwa.z0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                cndVar.f(oo6.M0(2131746997, null), pwa.A0, true);
                return;
            }
            if (i == themeActivity.H) {
                cndVar.g(oo6.M0(2131751361, "DirectShare"), oo6.M0(2131751360, "DirectShareInfo"), pwa.s0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                cndVar.g(oo6.M0(2131744886, null), oo6.M0(2131744885, null), themeActivity.getMessagesController().n5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((oi3) view).a();
                return;
            }
            if (i14 == 19) {
                wi9 wi9Var = (wi9) view;
                if (i == themeActivity.L) {
                    wi9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    wi9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((aj8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                ((wqd) view).d(oo6.M0(themeActivity.p0 == 1 ? 2131748106 : 2131748108, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    b48 b48Var = (b48) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            b48Var.b(oo6.M0(2131748851, null), oo6.M0(2131748850, null), R.drawable.msg2_language, themeActivity.getMessagesController().W2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = fqd.o != 0;
                        String A0 = z ? fqd.A0() : oo6.M0(2131753737, "AutoNightThemeOff");
                        if (z) {
                            int i21 = fqd.o;
                            A0 = cz6.n(i21 == 1 ? oo6.M0(2131753741, "AutoNightScheduled") : i21 == 3 ? oo6.M0(2131753740, "AutoNightSystemDefault") : oo6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                        }
                        b48Var.b(oo6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    pn9 pn9Var = (pn9) view;
                    g0 g0Var = (g0) pn9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((vh6) pn9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - an.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        ymd ymdVar = (ymd) view;
        ymdVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            ymdVar.setSubtitle(null);
            int i22 = fqd.k6;
            ymdVar.g(i22, i22);
            String M0 = oo6.M0(2131752493, null);
            i11 = themeActivity.changeUserColor;
            ymdVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.F0) {
            ymdVar.setSubtitle(null);
            int i23 = fqd.k6;
            ymdVar.g(i23, i23);
            ymdVar.o(R.drawable.msg_theme, oo6.M0(2131751204, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            ymdVar.setSubtitle(null);
            int i24 = fqd.k6;
            ymdVar.g(i24, i24);
            ymdVar.o(R.drawable.msg_colors, oo6.M0(2131751635, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            ymdVar.g(fqd.D5, fqd.A6);
            ymdVar.o(R.drawable.msg2_animations, oo6.M0(2131748505, null), true);
            ymdVar.setSubtitle(oo6.M0(2131748504, null));
            ymdVar.x = (byte) 60;
            ymdVar.s = 64;
            ymdVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            ymdVar.g(fqd.D5, fqd.A6);
            ymdVar.o(R.drawable.msg2_sticker, oo6.M0(2131744310, null), true);
            ymdVar.setSubtitle(oo6.M0(2131744309, null));
            ymdVar.s = 64;
            ymdVar.x = (byte) 60;
            ymdVar.y = 20;
            return;
        }
        if (i == themeActivity.H0) {
            ymdVar.g(fqd.D5, fqd.A6);
            ymdVar.o(R.drawable.msg2_speech, oo6.M0(2131744757, null), false);
            ymdVar.setSubtitle(oo6.M0(2131744783, null));
            ymdVar.s = 64;
            ymdVar.x = (byte) 60;
            ymdVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, ntd] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, tqd] */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        ?? ntdVar;
        View view;
        int i2;
        ww5 ww5Var;
        int i3;
        int i4;
        byte b = 16;
        bqd bqdVar = null;
        byte b2 = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new wod(context);
                break;
            case 2:
                view = new ond(context);
                break;
            case 3:
                view = new iua(context, (dd9) null);
                break;
            case 4:
                ntdVar = new ntd(context);
                ntdVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                ntdVar.a = textView;
                hrd.X(textView, fqd.A6, null);
                g09.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((oo6.a0 ? 5 : 3) | 16);
                boolean z = oo6.a0;
                ntdVar.addView(textView, hyg.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                ntdVar.b = imageView;
                hrd.s(imageView, fqd.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                ntdVar.addView(imageView, hyg.d(19, 14.0f, (oo6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = ntdVar;
                break;
            case 5:
                view = new mr5(context);
                break;
            case 6:
                view = new sqd(this, context);
                break;
            case 7:
                view = new cnd(context);
                break;
            case 8:
                view = new ard(themeActivity, context);
                break;
            case 9:
                ntdVar = new tqd(context, (byte) 0);
                ntdVar.b = new me2[2];
                ntdVar.setOrientation(0);
                ntdVar.setPadding(an.M(21.0f), an.M(10.0f), an.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    me2[] me2VarArr = (me2[]) ntdVar.b;
                    if (i5 >= me2VarArr.length) {
                        view = ntdVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        me2 me2Var = new me2(context, (byte) 0);
                        me2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        me2Var.e = textPaint;
                        me2Var.setWillNotDraw(false);
                        me2Var.c = z2;
                        me2Var.setContentDescription(oo6.M0(z2 ? 2131752147 : 2131752148, null));
                        textPaint.setTextSize(an.M(13.0f));
                        le2 le2Var = new le2(me2Var, context);
                        me2Var.d = le2Var;
                        le2Var.setSize(an.M(20.0f));
                        me2Var.addView(le2Var, hyg.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = pwa.l1;
                        le2Var.a(!z2 ? z3 : !z3, false);
                        me2VarArr[i5] = me2Var;
                        ntdVar.addView(((me2[]) ntdVar.b)[i5], hyg.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((me2[]) ntdVar.b)[i5].setOnClickListener(new x6(r0, ntdVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new b48(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                uqd uqdVar = new uqd(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = uqdVar;
                uqdVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new co9(-1, an.M(148.0f)));
                view = view2;
                break;
            case 12:
                final vqd vqdVar = new vqd(context, bqdVar, b2);
                vqdVar.setFocusable(false);
                vqdVar.setItemAnimator(null);
                vqdVar.setLayoutAnimation(null);
                vqdVar.setPadding(an.M(11.0f), 0, an.M(11.0f), 0);
                vqdVar.setClipToPadding(false);
                vh6 vh6Var = new vh6();
                vh6Var.i1(0);
                vqdVar.setLayoutManager(vh6Var);
                final g0 g0Var = new g0(themeActivity, context);
                vqdVar.setAdapter(g0Var);
                vqdVar.setOnItemClickListener(new dn9() { // from class: org.telegram.ui.e0
                    @Override // dn9
                    public final void e(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b3 = themeActivity2.f;
                        eqd B0 = b3 == 1 ? fqd.J : fqd.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new atd(B0, false, 1, false, b3 == 1));
                        } else {
                            dqd dqdVar = (dqd) g0Var2.e.get(i6);
                            int i7 = B0.c0;
                            int i8 = dqdVar.a;
                            if (i7 != i8) {
                                fqd.K1(B0, b3 == 1, i8, view3);
                                a64.r(B0, dqdVar.a);
                                fqd.M1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new atd(B0, false, 1, i8 >= 100, b3 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = an.M(52.0f);
                        int i9 = left - M;
                        vqd vqdVar2 = vqdVar;
                        if (i9 < 0) {
                            vqdVar2.C0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > vqdVar2.getMeasuredWidth()) {
                                vqdVar2.C0(i10 - vqdVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = vqdVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = vqdVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                vqdVar.setOnItemLongClickListener((fn9) new m5a(this, g0Var, b));
                vqdVar.setLayoutParams(new co9(-1, an.M(62.0f)));
                view = vqdVar;
                break;
            case 13:
                view = new qqd(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new ymd(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new hzb(context, i2);
                break;
            case 16:
                ww5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View lj8Var = new lj8(context, ww5Var, 0);
                lj8Var.setImportantForAccessibility(4);
                view = lj8Var;
                break;
            case 17:
                View oi3Var = new oi3(context, themeActivity, themeActivity.f);
                oi3Var.setFocusable(false);
                oi3Var.setLayoutParams(new co9(-1, -2));
                view = oi3Var;
                break;
            case 19:
                view = new wi9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ot otVar = new ot(context, null);
                otVar.i3 = new ArrayList();
                otVar.k3 = i3;
                otVar.setPadding(0, an.M(12.0f), 0, an.M(12.0f));
                otVar.setFocusable(false);
                otVar.setItemAnimator(null);
                otVar.setLayoutAnimation(null);
                vh6 vh6Var2 = new vh6(0, false);
                otVar.j3 = vh6Var2;
                otVar.setLayoutManager(vh6Var2);
                otVar.setAdapter(new jt(otVar, b2));
                otVar.i(new kt(otVar, b2));
                otVar.setOnItemClickListener(new ht(otVar, themeActivity, context, b2));
                otVar.I1();
                view = otVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new aj8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                uj7 uj7Var = new uj7(context);
                uj7Var.setDelegate(new m5a((Object) this, (Object) uj7Var, (byte) 15));
                view = uj7Var;
                break;
            case 23:
                wqd wqdVar = new wqd(context);
                wqdVar.H = -1;
                wqdVar.I = 1.0f;
                view = wqdVar;
                break;
        }
        return new zm9(view);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        if (qo9Var.f == 4) {
            ((ntd) qo9Var.a).setTypeChecked(qo9Var.b() == fqd.o);
        }
    }
}
