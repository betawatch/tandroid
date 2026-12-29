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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class c0 extends bh9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public c0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // gh9
    public final int b() {
        return this.e.R0;
    }

    @Override // gh9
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

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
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
        int i14 = ci9Var.f;
        View view = ci9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            nke nkeVar = (nke) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (yle.o == 0 || yle.J == null) {
                    nkeVar.c(fj6.M0(2131753738, null), fj6.M0(2131753737, null), false, false);
                    return;
                } else {
                    nkeVar.c(fj6.M0(2131753738, null), yle.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.e0) {
                int i15 = yle.r;
                int i16 = i15 / 60;
                nkeVar.c(fj6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.f0) {
                int i17 = yle.s;
                int i18 = i17 / 60;
                nkeVar.c(fj6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.c0) {
                nkeVar.c(fj6.M0(2131753735, "AutoNightUpdateLocation"), yle.w, false, false);
                return;
            }
            if (i == themeActivity.U) {
                int i19 = mk7.g1().getInt("sortContactsBy", 0);
                nkeVar.c(fj6.M0(2131744785, "SortBy"), i19 == 0 ? fj6.M0(2131751523, "Default") : i19 == 1 ? fj6.M0(2131744781, "FirstName") : fj6.M0(2131744780, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.T) {
                nkeVar.b(fj6.M0(2131748906, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.O) {
                int i20 = apa.o1;
                nkeVar.c(fj6.M0(2131751290, "DistanceUnits"), i20 == 0 ? fj6.M0(2131751289, "DistanceUnitsAutomatic") : i20 == 1 ? fj6.M0(2131751288, "DistanceUnitsKilometers") : fj6.M0(2131751287, "DistanceUnitsMiles"), themeActivity.W0, themeActivity.L0 >= 0);
                themeActivity.W0 = false;
                return;
            } else if (i == themeActivity.P) {
                nkeVar.c(fj6.M0(2131745328, null), a6a.a().a, themeActivity.X0, false);
                return;
            } else {
                if (i == themeActivity.Q) {
                    nkeVar.c(fj6.M0(2131748040, null), fj6.M0(apa.p0 ? 2131748038 : 2131748039, null), themeActivity.V0, false);
                    themeActivity.V0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            fje fjeVar = (fje) view;
            fjeVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                fjeVar.setText(fj6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (yle.q * 100.0f))));
                return;
            }
            if (i == themeActivity.d0) {
                fjeVar.setText(ThemeActivity.F0());
                return;
            }
            if (i == themeActivity.C0) {
                fjeVar.setText(fj6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                fjeVar.setText(fj6.M0(2131748501, "LiteModeInfo"));
                return;
            } else {
                fjeVar.setFixedSize(12);
                fjeVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            ape apeVar = (ape) view;
            if (i == themeActivity.V) {
                apeVar.a(fj6.M0(2131753747, "AutoNightDisabled"), yle.o == 0, true);
                return;
            }
            if (i == themeActivity.W) {
                apeVar.a(fj6.M0(2131753741, "AutoNightScheduled"), yle.o == 1, true);
                return;
            } else if (i == themeActivity.X) {
                apeVar.a(fj6.M0(2131753750, "AutoNightAdaptive"), yle.o == 2, themeActivity.Y != -1);
                return;
            } else {
                if (i == themeActivity.Y) {
                    apeVar.a(fj6.M0(2131753740, "AutoNightSystemDefault"), yle.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            bm5 bm5Var = (bm5) view;
            if (i == themeActivity.a0) {
                bm5Var.setText(fj6.M0(2131753742, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.h0) {
                bm5Var.setText(fj6.M0(2131753749, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.k0) {
                bm5Var.setText(fj6.M0(2131753743, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                bm5Var.setText(fj6.M0(2131745512, "SETTINGS"));
                return;
            }
            if (i == themeActivity.q0) {
                if (themeActivity.f == 3) {
                    bm5Var.setText(fj6.M0(2131752782, "BuildMyOwnTheme"));
                    return;
                } else {
                    bm5Var.setText(fj6.M0(2131751934, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                bm5Var.setText(fj6.M0(2131743606, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.t0) {
                bm5Var.setText(fj6.M0(2131752149, "ChatList"));
                return;
            }
            if (i == themeActivity.r0) {
                bm5Var.setText(fj6.M0(2131752783, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.A0) {
                bm5Var.setText(fj6.M0(2131752146, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.D0) {
                bm5Var.setText(fj6.M0(2131745174, "SelectTheme"));
                return;
            }
            if (i == themeActivity.P0) {
                bm5Var.setText(fj6.M0(2131754193, null));
                return;
            }
            if (i == themeActivity.N0) {
                bm5Var.setText(fj6.M0(2131747297, "OtherSettings"));
                return;
            } else if (i == themeActivity.M0) {
                bm5Var.setText(fj6.M0(2131748266, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.m0) {
                    bm5Var.setText(fj6.M0(2131748077, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((u01) view).setProgress(yle.q);
            return;
        }
        if (i14 == 7) {
            tie tieVar = (tie) view;
            if (i == themeActivity.b0) {
                tieVar.f(fj6.M0(2131753745, "AutoNightLocation"), yle.p, true);
                return;
            }
            if (i == themeActivity.R) {
                tieVar.f(fj6.M0(2131751080, "EnableAnimations"), mk7.g1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.K) {
                tieVar.f(fj6.M0(2131745155, "SendByEnter"), mk7.g1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.I) {
                tieVar.g(fj6.M0(2131745956, "RaiseToSpeak"), fj6.M0(2131745955, "RaiseToSpeakInfo"), apa.m0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                tieVar.g(fj6.M0(2131745958, "RaiseToListen"), fj6.M0(2131745957, "RaiseToListenInfo"), apa.n0, true, true);
                return;
            }
            if (i == themeActivity.J) {
                tieVar.g(fj6.M0(2131747785, "NextMediaTap"), fj6.M0(2131747784, "NextMediaTapInfo"), apa.o0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                tieVar.g(fj6.M0(2131746963, null), fj6.M0(2131746962, "PauseMusicOnRecordInfo"), apa.z0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                tieVar.f(fj6.M0(2131746964, null), apa.A0, true);
                return;
            }
            if (i == themeActivity.H) {
                tieVar.g(fj6.M0(2131751361, "DirectShare"), fj6.M0(2131751360, "DirectShareInfo"), apa.s0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                tieVar.g(fj6.M0(2131744853, null), fj6.M0(2131744852, null), themeActivity.getMessagesController().l5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((vf3) view).a();
                return;
            }
            if (i14 == 19) {
                oc9 oc9Var = (oc9) view;
                if (i == themeActivity.L) {
                    oc9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    oc9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((qd8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                ((pme) view).d(fj6.M0(themeActivity.p0 == 1 ? 2131748073 : 2131748075, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    qy7 qy7Var = (qy7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            qy7Var.b(fj6.M0(2131748851, null), fj6.M0(2131748850, null), R.drawable.msg2_language, themeActivity.getMessagesController().U2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = yle.o != 0;
                        String A0 = z ? yle.A0() : fj6.M0(2131753737, "AutoNightThemeOff");
                        if (z) {
                            int i21 = yle.o;
                            A0 = zt6.o(i21 == 1 ? fj6.M0(2131753741, "AutoNightScheduled") : i21 == 3 ? fj6.M0(2131753740, "AutoNightSystemDefault") : fj6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                        }
                        qy7Var.b(fj6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    ch9 ch9Var = (ch9) view;
                    d0 d0Var = (d0) ch9Var.getAdapter();
                    d0Var.f();
                    int indexOf = d0Var.e.indexOf(d0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = d0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((xb6) ch9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - nm.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        pie pieVar = (pie) view;
        pieVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            pieVar.setSubtitle(null);
            int i22 = yle.k6;
            pieVar.g(i22, i22);
            String M0 = fj6.M0(2131752493, null);
            i11 = themeActivity.changeUserColor;
            pieVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.F0) {
            pieVar.setSubtitle(null);
            int i23 = yle.k6;
            pieVar.g(i23, i23);
            pieVar.o(R.drawable.msg_theme, fj6.M0(2131751204, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            pieVar.setSubtitle(null);
            int i24 = yle.k6;
            pieVar.g(i24, i24);
            pieVar.o(R.drawable.msg_colors, fj6.M0(2131751635, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            pieVar.g(yle.D5, yle.A6);
            pieVar.o(R.drawable.msg2_animations, fj6.M0(2131748502, null), true);
            pieVar.setSubtitle(fj6.M0(2131748501, null));
            pieVar.x = (byte) 60;
            pieVar.s = 64;
            pieVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            pieVar.g(yle.D5, yle.A6);
            pieVar.o(R.drawable.msg2_sticker, fj6.M0(2131744277, null), true);
            pieVar.setSubtitle(fj6.M0(2131744276, null));
            pieVar.s = 64;
            pieVar.x = (byte) 60;
            pieVar.y = 20;
            return;
        }
        if (i == themeActivity.H0) {
            pieVar.g(yle.D5, yle.A6);
            pieVar.o(R.drawable.msg2_speech, fj6.M0(2131744724, null), false);
            pieVar.setSubtitle(fj6.M0(2131744750, null));
            pieVar.s = 64;
            pieVar.x = (byte) 60;
            pieVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, ape] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, mme] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        ?? apeVar;
        View view;
        int i2;
        lr5 lr5Var;
        int i3;
        int i4;
        byte b = 16;
        ule uleVar = null;
        byte b2 = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new nke(context);
                break;
            case 2:
                view = new fje(context);
                break;
            case 3:
                view = new tma(context, (y69) null);
                break;
            case 4:
                apeVar = new ape(context);
                apeVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                apeVar.a = textView;
                ane.X(textView, yle.A6, null);
                nu8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((fj6.a0 ? 5 : 3) | 16);
                boolean z = fj6.a0;
                apeVar.addView(textView, euh.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                apeVar.b = imageView;
                ane.s(imageView, yle.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                apeVar.addView(imageView, euh.d(19, 14.0f, (fj6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = apeVar;
                break;
            case 5:
                view = new bm5(context);
                break;
            case 6:
                view = new lme(this, context);
                break;
            case 7:
                view = new tie(context);
                break;
            case 8:
                view = new tme(themeActivity, context);
                break;
            case 9:
                apeVar = new mme(context, (byte) 0);
                apeVar.b = new gc2[2];
                apeVar.setOrientation(0);
                apeVar.setPadding(nm.M(21.0f), nm.M(10.0f), nm.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    gc2[] gc2VarArr = (gc2[]) apeVar.b;
                    if (i5 >= gc2VarArr.length) {
                        view = apeVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        gc2 gc2Var = new gc2(context, (byte) 0);
                        gc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        gc2Var.e = textPaint;
                        gc2Var.setWillNotDraw(false);
                        gc2Var.c = z2;
                        gc2Var.setContentDescription(fj6.M0(z2 ? 2131752147 : 2131752148, null));
                        textPaint.setTextSize(nm.M(13.0f));
                        fc2 fc2Var = new fc2(gc2Var, context);
                        gc2Var.d = fc2Var;
                        fc2Var.setSize(nm.M(20.0f));
                        gc2Var.addView(fc2Var, euh.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = apa.l1;
                        fc2Var.a(!z2 ? z3 : !z3, false);
                        gc2VarArr[i5] = gc2Var;
                        apeVar.addView(((gc2[]) apeVar.b)[i5], euh.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((gc2[]) apeVar.b)[i5].setOnClickListener(new w6(apeVar, z2, r0));
                        i5++;
                    }
                }
            case 10:
                view = new qy7(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                nme nmeVar = new nme(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = nmeVar;
                nmeVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new oh9(-1, nm.M(148.0f)));
                view = view2;
                break;
            case 12:
                final ome omeVar = new ome(context, uleVar, b2);
                omeVar.setFocusable(false);
                omeVar.setItemAnimator(null);
                omeVar.setLayoutAnimation(null);
                omeVar.setPadding(nm.M(11.0f), 0, nm.M(11.0f), 0);
                omeVar.setClipToPadding(false);
                xb6 xb6Var = new xb6();
                xb6Var.i1(0);
                omeVar.setLayoutManager(xb6Var);
                final d0 d0Var = new d0(themeActivity, context);
                omeVar.setAdapter(d0Var);
                omeVar.setOnItemClickListener(new qg9() { // from class: org.telegram.ui.b0
                    @Override // qg9
                    public final void f(int i6, View view3) {
                        ThemeActivity themeActivity2 = c0.this.e;
                        byte b3 = themeActivity2.f;
                        xle B0 = b3 == 1 ? yle.J : yle.B0();
                        d0 d0Var2 = d0Var;
                        if (i6 == d0Var2.b() - 1) {
                            themeActivity2.presentFragment(new ooe(B0, false, 1, false, b3 == 1));
                        } else {
                            wle wleVar = (wle) d0Var2.e.get(i6);
                            int i7 = B0.c0;
                            int i8 = wleVar.a;
                            if (i7 != i8) {
                                yle.K1(B0, b3 == 1, i8, view3);
                                y24.r(B0, wleVar.a);
                                yle.M1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new ooe(B0, false, 1, i8 >= 100, b3 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = nm.M(52.0f);
                        int i9 = left - M;
                        ome omeVar2 = omeVar;
                        if (i9 < 0) {
                            omeVar2.C0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > omeVar2.getMeasuredWidth()) {
                                omeVar2.C0(i10 - omeVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = omeVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = omeVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                omeVar.setOnItemLongClickListener((sg9) new hv9((Object) this, (Object) d0Var, (byte) 17));
                omeVar.setLayoutParams(new oh9(-1, nm.M(62.0f)));
                view = omeVar;
                break;
            case 13:
                view = new jme(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new pie(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new yqb(context, i2);
                break;
            case 16:
                lr5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View ae8Var = new ae8(context, lr5Var, 0);
                ae8Var.setImportantForAccessibility(4);
                view = ae8Var;
                break;
            case 17:
                View vf3Var = new vf3(context, themeActivity, themeActivity.f);
                vf3Var.setFocusable(false);
                vf3Var.setLayoutParams(new oh9(-1, -2));
                view = vf3Var;
                break;
            case 19:
                view = new oc9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                at atVar = new at(context, null);
                atVar.i3 = new ArrayList();
                atVar.k3 = i3;
                atVar.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
                atVar.setFocusable(false);
                atVar.setItemAnimator(null);
                atVar.setLayoutAnimation(null);
                xb6 xb6Var2 = new xb6(0, false);
                atVar.j3 = xb6Var2;
                atVar.setLayoutManager(xb6Var2);
                atVar.setAdapter(new vs(atVar, b2));
                atVar.i(new ws(atVar, b2));
                atVar.setOnItemClickListener(new us(atVar, themeActivity, context, b2));
                atVar.I1();
                view = atVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new qd8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                le7 le7Var = new le7(context);
                le7Var.setDelegate(new hv9(this, le7Var, b));
                view = le7Var;
                break;
            case 23:
                pme pmeVar = new pme(context);
                pmeVar.H = -1;
                pmeVar.I = 1.0f;
                view = pmeVar;
                break;
        }
        return new mg9(view);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        if (ci9Var.f == 4) {
            ((ape) ci9Var.a).setTypeChecked(ci9Var.b() == yle.o);
        }
    }
}
