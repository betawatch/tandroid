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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class f0 extends xe9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // df9
    public final int b() {
        return this.e.K0;
    }

    @Override // df9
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
        if (i == themeActivity.b0 || i == themeActivity.L || i == themeActivity.c0 || i == themeActivity.Z || i == themeActivity.Q || i == themeActivity.R || i == themeActivity.N || i == themeActivity.M) {
            return 1;
        }
        if (i == themeActivity.g0 || i == themeActivity.a0 || i == themeActivity.v0 || i == themeActivity.B0 || i == themeActivity.H0) {
            return 2;
        }
        if (i == themeActivity.s0 || i == themeActivity.W || i == themeActivity.d0 || i == themeActivity.P || i == themeActivity.i0 || i == themeActivity.o0 || i == themeActivity.l0 || i == themeActivity.K || i == themeActivity.J0 || i == themeActivity.z0 || i == themeActivity.C0 || i == themeActivity.D0 || i == themeActivity.E0) {
            return 3;
        }
        if (i == themeActivity.S || i == themeActivity.T || i == themeActivity.U || i == themeActivity.V) {
            return 4;
        }
        if (i == themeActivity.X || i == themeActivity.e0 || i == themeActivity.h0 || i == themeActivity.y || i == themeActivity.j0 || i == themeActivity.x || i == themeActivity.m0 || i == themeActivity.k0 || i == themeActivity.t0 || i == themeActivity.w0 || i == themeActivity.I0 || i == themeActivity.F0 || i == themeActivity.G0) {
            return 5;
        }
        if (i == themeActivity.f0) {
            return 6;
        }
        if (i == themeActivity.Y || i == themeActivity.H || i == themeActivity.F) {
            return 7;
        }
        i2 = themeActivity.raiseToListenRow;
        if (i == i2) {
            return 7;
        }
        i3 = themeActivity.pauseOnRecordRow;
        if (i == i3 || i == themeActivity.E) {
            return 7;
        }
        i4 = themeActivity.pauseOnMediaRow;
        if (i == i4 || i == themeActivity.G) {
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
        if (i == themeActivity.n0) {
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
        if (i == themeActivity.p0) {
            return 11;
        }
        if (i == themeActivity.r0) {
            return 12;
        }
        i9 = themeActivity.bubbleRadiusRow;
        if (i == i9) {
            return 13;
        }
        i10 = themeActivity.backgroundRow;
        if (i == i10 || i == themeActivity.y0) {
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
        if (i == i13 || i == themeActivity.A0) {
            return 14;
        }
        if (i == themeActivity.u0) {
            return 15;
        }
        if (i == themeActivity.x0) {
            return 16;
        }
        if (i == themeActivity.q0) {
            return 17;
        }
        if (i == themeActivity.I || i == themeActivity.J) {
            return 19;
        }
        i14 = themeActivity.appIconSelectorRow;
        if (i == i14) {
            return 20;
        }
        i15 = themeActivity.changeUserColor;
        return i == i15 ? 21 : 1;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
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
        int i14 = zf9Var.f;
        View view = zf9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            avb avbVar = (avb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (jwb.o == 0 || jwb.J == null) {
                    avbVar.c(jh6.M0(2131753770, null), jh6.M0(2131753769, null), false, false);
                    return;
                } else {
                    avbVar.c(jh6.M0(2131753770, null), jwb.B0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = jwb.r;
                int i16 = i15 / 60;
                avbVar.c(jh6.M0(2131753778, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = jwb.s;
                int i18 = i17 / 60;
                avbVar.c(jh6.M0(2131753768, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                avbVar.c(jh6.M0(2131753767, "AutoNightUpdateLocation"), jwb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = li7.e1().getInt("sortContactsBy", 0);
                avbVar.c(jh6.M0(2131744941, "SortBy"), i19 == 0 ? jh6.M0(2131751559, "Default") : i19 == 1 ? jh6.M0(2131744937, "FirstName") : jh6.M0(2131744936, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                avbVar.b(jh6.M0(2131748994, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = uma.n1;
                avbVar.c(jh6.M0(2131751326, "DistanceUnits"), i20 == 0 ? jh6.M0(2131751325, "DistanceUnitsAutomatic") : i20 == 1 ? jh6.M0(2131751324, "DistanceUnitsKilometers") : jh6.M0(2131751323, "DistanceUnitsMiles"), themeActivity.P0, themeActivity.E0 >= 0);
                themeActivity.P0 = false;
                return;
            } else if (i == themeActivity.M) {
                avbVar.c(jh6.M0(2131745455, null), q3a.a().a, themeActivity.Q0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    avbVar.c(jh6.M0(2131748166, null), jh6.M0(uma.q0 ? 2131748164 : 2131748165, null), themeActivity.O0, false);
                    themeActivity.O0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            rtb rtbVar = (rtb) view;
            rtbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                rtbVar.setText(jh6.a0("AutoNightBrightnessInfo", null, 2131753780, Integer.valueOf((int) (jwb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                rtbVar.setText(ThemeActivity.y0());
                return;
            }
            if (i == themeActivity.v0) {
                rtbVar.setText(jh6.M0(2131752180, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.H0) {
                rtbVar.setText(jh6.M0(2131748592, "LiteModeInfo"));
                return;
            } else {
                rtbVar.setFixedSize(12);
                rtbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            kzb kzbVar = (kzb) view;
            if (i == themeActivity.S) {
                kzbVar.a(jh6.M0(2131753779, "AutoNightDisabled"), jwb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                kzbVar.a(jh6.M0(2131753773, "AutoNightScheduled"), jwb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                kzbVar.a(jh6.M0(2131753782, "AutoNightAdaptive"), jwb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    kzbVar.a(jh6.M0(2131753772, "AutoNightSystemDefault"), jwb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            yk5 yk5Var = (yk5) view;
            if (i == themeActivity.X) {
                yk5Var.setText(jh6.M0(2131753774, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                yk5Var.setText(jh6.M0(2131753781, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                yk5Var.setText(jh6.M0(2131753775, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                yk5Var.setText(jh6.M0(2131745639, "SETTINGS"));
                return;
            }
            if (i == themeActivity.j0) {
                if (themeActivity.f == 3) {
                    yk5Var.setText(jh6.M0(2131752814, "BuildMyOwnTheme"));
                    return;
                } else {
                    yk5Var.setText(jh6.M0(2131751970, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                yk5Var.setText(jh6.M0(2131743763, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.m0) {
                yk5Var.setText(jh6.M0(2131752184, "ChatList"));
                return;
            }
            if (i == themeActivity.k0) {
                yk5Var.setText(jh6.M0(2131752815, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.t0) {
                yk5Var.setText(jh6.M0(2131752181, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.w0) {
                yk5Var.setText(jh6.M0(2131745301, "SelectTheme"));
                return;
            }
            if (i == themeActivity.I0) {
                yk5Var.setText(jh6.M0(2131754225, null));
                return;
            } else if (i == themeActivity.G0) {
                yk5Var.setText(jh6.M0(2131747423, "OtherSettings"));
                return;
            } else {
                if (i == themeActivity.F0) {
                    yk5Var.setText(jh6.M0(2131748387, "MediaAndSoundSettings"));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((l01) view).setProgress(jwb.q);
            return;
        }
        if (i14 == 7) {
            ftb ftbVar = (ftb) view;
            if (i == themeActivity.Y) {
                ftbVar.f(jh6.M0(2131753777, "AutoNightLocation"), jwb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                ftbVar.f(jh6.M0(2131751116, "EnableAnimations"), li7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                ftbVar.f(jh6.M0(2131745282, "SendByEnter"), li7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                ftbVar.g(jh6.M0(2131746083, "RaiseToSpeak"), jh6.M0(2131746082, "RaiseToSpeakInfo"), uma.n0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                ftbVar.g(jh6.M0(2131746085, "RaiseToListen"), jh6.M0(2131746084, "RaiseToListenInfo"), uma.o0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                ftbVar.g(jh6.M0(2131747911, "NextMediaTap"), jh6.M0(2131747910, "NextMediaTapInfo"), uma.p0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                ftbVar.g(jh6.M0(2131747089, null), jh6.M0(2131747088, "PauseMusicOnRecordInfo"), uma.A0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                ftbVar.f(jh6.M0(2131747090, null), uma.B0, true);
                return;
            }
            if (i == themeActivity.E) {
                ftbVar.g(jh6.M0(2131751397, "DirectShare"), jh6.M0(2131751396, "DirectShareInfo"), uma.t0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                ftbVar.g(jh6.M0(2131744980, null), jh6.M0(2131744979, null), themeActivity.getMessagesController().h5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((if3) view).a();
                return;
            }
            if (i14 == 19) {
                fa9 fa9Var = (fa9) view;
                if (i == themeActivity.I) {
                    fa9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    fa9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((va8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            switch (i14) {
                case 10:
                    cw7 cw7Var = (cw7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            cw7Var.b(jh6.M0(2131748939, null), jh6.M0(2131748938, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = jwb.o != 0;
                        String B0 = z ? jwb.B0() : jh6.M0(2131753769, "AutoNightThemeOff");
                        if (z) {
                            int i21 = jwb.o;
                            B0 = ah4.y(i21 == 1 ? jh6.M0(2131753773, "AutoNightScheduled") : i21 == 3 ? jh6.M0(2131753772, "AutoNightSystemDefault") : jh6.M0(2131753782, "AutoNightAdaptive"), " ", B0);
                        }
                        cw7Var.b(jh6.M0(2131753770, "AutoNightTheme"), B0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
                        break;
                    }
                    break;
                case 11:
                    if (this.d) {
                        themeActivity.c.H1(themeActivity.b.getMeasuredWidth());
                        this.d = false;
                        break;
                    }
                    break;
                case 12:
                    ye9 ye9Var = (ye9) view;
                    g0 g0Var = (g0) ye9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((pa6) ye9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - am.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        btb btbVar = (btb) view;
        btbVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            btbVar.setSubtitle(null);
            int i22 = jwb.q6;
            btbVar.g(i22, i22);
            String M0 = jh6.M0(2131752525, null);
            i11 = themeActivity.changeUserColor;
            btbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.y0) {
            btbVar.setSubtitle(null);
            int i23 = jwb.q6;
            btbVar.g(i23, i23);
            btbVar.o(R.drawable.msg_theme, jh6.M0(2131751240, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            btbVar.setSubtitle(null);
            int i24 = jwb.q6;
            btbVar.g(i24, i24);
            btbVar.o(R.drawable.msg_colors, jh6.M0(2131751671, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            btbVar.g(jwb.J5, jwb.G6);
            btbVar.o(R.drawable.msg2_animations, jh6.M0(2131748593, null), true);
            btbVar.setSubtitle(jh6.M0(2131748592, null));
            btbVar.x = (byte) 60;
            btbVar.s = 64;
            btbVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            btbVar.g(jwb.J5, jwb.G6);
            btbVar.o(R.drawable.msg2_sticker, jh6.M0(2131744433, null), true);
            btbVar.setSubtitle(jh6.M0(2131744432, null));
            btbVar.s = 64;
            btbVar.x = (byte) 60;
            btbVar.y = 20;
            return;
        }
        if (i == themeActivity.A0) {
            btbVar.g(jwb.J5, jwb.G6);
            btbVar.o(R.drawable.msg2_speech, jh6.M0(2131744880, null), false);
            btbVar.setSubtitle(jh6.M0(2131744906, null));
            btbVar.s = 64;
            btbVar.x = (byte) 60;
            btbVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, kzb] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, xwb] */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ?? kzbVar;
        View view;
        int i2;
        iq5 iq5Var;
        int i3;
        int i4;
        ewb ewbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new avb(context);
                break;
            case 2:
                view = new rtb(context);
                break;
            case 3:
                view = new mka(context, (gp9) null);
                break;
            case 4:
                kzbVar = new kzb(context);
                kzbVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                kzbVar.a = textView;
                hxb.X(textView, jwb.G6, null);
                zr8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((jh6.a0 ? 5 : 3) | 16);
                boolean z = jh6.a0;
                kzbVar.addView(textView, b1f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                kzbVar.b = imageView;
                hxb.s(imageView, jwb.Bi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                kzbVar.addView(imageView, b1f.d(19, 14.0f, (jh6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = kzbVar;
                break;
            case 5:
                view = new yk5(context);
                break;
            case 6:
                view = new wwb(this, context);
                break;
            case 7:
                view = new ftb(context);
                break;
            case 8:
                view = new axb(themeActivity, context);
                break;
            case 9:
                kzbVar = new xwb(context, (byte) 0);
                kzbVar.b = new mc2[2];
                kzbVar.setOrientation(0);
                kzbVar.setPadding(am.M(21.0f), am.M(10.0f), am.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    mc2[] mc2VarArr = (mc2[]) kzbVar.b;
                    if (i5 >= mc2VarArr.length) {
                        view = kzbVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        mc2 mc2Var = new mc2(context, (byte) 0);
                        mc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        mc2Var.e = textPaint;
                        mc2Var.setWillNotDraw(false);
                        mc2Var.c = z2;
                        mc2Var.setContentDescription(jh6.M0(z2 ? 2131752182 : 2131752183, null));
                        textPaint.setTextSize(am.M(13.0f));
                        lc2 lc2Var = new lc2(mc2Var, context);
                        mc2Var.d = lc2Var;
                        lc2Var.setSize(am.M(20.0f));
                        mc2Var.addView(lc2Var, b1f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = uma.k1;
                        lc2Var.a(!z2 ? z3 : !z3, false);
                        mc2VarArr[i5] = mc2Var;
                        kzbVar.addView(((mc2[]) kzbVar.b)[i5], b1f.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((mc2[]) kzbVar.b)[i5].setOnClickListener(new x6(r0, kzbVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new cw7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                ywb ywbVar = new ywb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = ywbVar;
                ywbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new lf9(-1, am.M(148.0f)));
                view = view2;
                break;
            case 12:
                final zwb zwbVar = new zwb(context, ewbVar, b);
                zwbVar.setFocusable(false);
                zwbVar.setItemAnimator(null);
                zwbVar.setLayoutAnimation(null);
                zwbVar.setPadding(am.M(11.0f), 0, am.M(11.0f), 0);
                zwbVar.setClipToPadding(false);
                pa6 pa6Var = new pa6();
                pa6Var.i1(0);
                zwbVar.setLayoutManager(pa6Var);
                final g0 g0Var = new g0(themeActivity, context);
                zwbVar.setAdapter(g0Var);
                zwbVar.setOnItemClickListener(new me9() { // from class: org.telegram.ui.e0
                    @Override // me9
                    public final void d(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        iwb C0 = b2 == 1 ? jwb.J : jwb.C0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new zyb(C0, false, 1, false, b2 == 1));
                        } else {
                            hwb hwbVar = (hwb) g0Var2.e.get(i6);
                            int i7 = C0.Z;
                            int i8 = hwbVar.a;
                            if (i7 != i8) {
                                jwb.K1(C0, b2 == 1, i8, view3);
                                p14.q(C0, hwbVar.a);
                                jwb.M1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new zyb(C0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = am.M(52.0f);
                        int i9 = left - M;
                        zwb zwbVar2 = zwbVar;
                        if (i9 < 0) {
                            zwbVar2.A0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > zwbVar2.getMeasuredWidth()) {
                                zwbVar2.A0(i10 - zwbVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = zwbVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = zwbVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                zwbVar.setOnItemLongClickListener((oe9) new n4a(this, g0Var, (byte) 12));
                zwbVar.setLayoutParams(new lf9(-1, am.M(62.0f)));
                view = zwbVar;
                break;
            case 13:
                view = new uwb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new btb(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new uob(context, i2);
                break;
            case 16:
                iq5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View gb8Var = new gb8(context, iq5Var, 0);
                gb8Var.setImportantForAccessibility(4);
                view = gb8Var;
                break;
            case 17:
                View if3Var = new if3(context, themeActivity, themeActivity.f);
                if3Var.setFocusable(false);
                if3Var.setLayoutParams(new lf9(-1, -2));
                view = if3Var;
                break;
            case 19:
                view = new fa9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ns nsVar = new ns(context, null);
                nsVar.g3 = new ArrayList();
                nsVar.i3 = i3;
                nsVar.setPadding(0, am.M(12.0f), 0, am.M(12.0f));
                nsVar.setFocusable(false);
                nsVar.setItemAnimator(null);
                nsVar.setLayoutAnimation(null);
                pa6 pa6Var2 = new pa6(0, false);
                nsVar.h3 = pa6Var2;
                nsVar.setLayoutManager(pa6Var2);
                nsVar.setAdapter(new is(nsVar, b));
                nsVar.i(new js(nsVar, b));
                nsVar.setOnItemClickListener(new hs(nsVar, themeActivity, context, b));
                nsVar.G1();
                view = nsVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new va8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new ie9(view);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        if (zf9Var.f == 4) {
            ((kzb) zf9Var.a).setTypeChecked(zf9Var.b() == jwb.o);
        }
    }
}
