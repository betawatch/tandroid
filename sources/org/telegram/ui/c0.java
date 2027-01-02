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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c0 extends z79 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public c0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // d89
    public final int b() {
        return this.e.R0;
    }

    @Override // d89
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

    @Override // d89
    public final void t(z89 z89Var, int i) {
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
        int i14 = z89Var.f;
        View view = z89Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            tte tteVar = (tte) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (eve.o == 0 || eve.J == null) {
                    tteVar.c(md6.M0(2131753738, null), md6.M0(2131753737, null), false, false);
                    return;
                } else {
                    tteVar.c(md6.M0(2131753738, null), eve.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.e0) {
                int i15 = eve.r;
                int i16 = i15 / 60;
                tteVar.c(md6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.f0) {
                int i17 = eve.s;
                int i18 = i17 / 60;
                tteVar.c(md6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.c0) {
                tteVar.c(md6.M0(2131753735, "AutoNightUpdateLocation"), eve.w, false, false);
                return;
            }
            if (i == themeActivity.U) {
                int i19 = rd7.g1().getInt("sortContactsBy", 0);
                tteVar.c(md6.M0(2131744783, "SortBy"), i19 == 0 ? md6.M0(2131751523, "Default") : i19 == 1 ? md6.M0(2131744778, "FirstName") : md6.M0(2131744777, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.T) {
                tteVar.b(md6.M0(2131748906, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.O) {
                int i20 = yda.o1;
                tteVar.c(md6.M0(2131751290, "DistanceUnits"), i20 == 0 ? md6.M0(2131751289, "DistanceUnitsAutomatic") : i20 == 1 ? md6.M0(2131751288, "DistanceUnitsKilometers") : md6.M0(2131751287, "DistanceUnitsMiles"), themeActivity.W0, themeActivity.L0 >= 0);
                themeActivity.W0 = false;
                return;
            } else if (i == themeActivity.P) {
                tteVar.c(md6.M0(2131745328, null), sv9.a().a, themeActivity.X0, false);
                return;
            } else {
                if (i == themeActivity.Q) {
                    tteVar.c(md6.M0(2131748040, null), md6.M0(yda.p0 ? 2131748038 : 2131748039, null), themeActivity.V0, false);
                    themeActivity.V0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            mse mseVar = (mse) view;
            mseVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                mseVar.setText(md6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (eve.q * 100.0f))));
                return;
            }
            if (i == themeActivity.d0) {
                mseVar.setText(ThemeActivity.F0());
                return;
            }
            if (i == themeActivity.C0) {
                mseVar.setText(md6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                mseVar.setText(md6.M0(2131748501, "LiteModeInfo"));
                return;
            } else {
                mseVar.setFixedSize(12);
                mseVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            aye ayeVar = (aye) view;
            if (i == themeActivity.V) {
                ayeVar.a(md6.M0(2131753747, "AutoNightDisabled"), eve.o == 0, true);
                return;
            }
            if (i == themeActivity.W) {
                ayeVar.a(md6.M0(2131753741, "AutoNightScheduled"), eve.o == 1, true);
                return;
            } else if (i == themeActivity.X) {
                ayeVar.a(md6.M0(2131753750, "AutoNightAdaptive"), eve.o == 2, themeActivity.Y != -1);
                return;
            } else {
                if (i == themeActivity.Y) {
                    ayeVar.a(md6.M0(2131753740, "AutoNightSystemDefault"), eve.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            bh5 bh5Var = (bh5) view;
            if (i == themeActivity.a0) {
                bh5Var.setText(md6.M0(2131753742, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.h0) {
                bh5Var.setText(md6.M0(2131753749, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.k0) {
                bh5Var.setText(md6.M0(2131753743, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                bh5Var.setText(md6.M0(2131745512, "SETTINGS"));
                return;
            }
            if (i == themeActivity.q0) {
                if (themeActivity.f == 3) {
                    bh5Var.setText(md6.M0(2131752782, "BuildMyOwnTheme"));
                    return;
                } else {
                    bh5Var.setText(md6.M0(2131751934, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                bh5Var.setText(md6.M0(2131743542, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.t0) {
                bh5Var.setText(md6.M0(2131752149, "ChatList"));
                return;
            }
            if (i == themeActivity.r0) {
                bh5Var.setText(md6.M0(2131752783, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.A0) {
                bh5Var.setText(md6.M0(2131752146, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.D0) {
                bh5Var.setText(md6.M0(2131745174, "SelectTheme"));
                return;
            }
            if (i == themeActivity.P0) {
                bh5Var.setText(md6.M0(2131754193, null));
                return;
            }
            if (i == themeActivity.N0) {
                bh5Var.setText(md6.M0(2131747297, "OtherSettings"));
                return;
            } else if (i == themeActivity.M0) {
                bh5Var.setText(md6.M0(2131748266, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.m0) {
                    bh5Var.setText(md6.M0(2131748077, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((e01) view).setProgress(eve.q);
            return;
        }
        if (i14 == 7) {
            ase aseVar = (ase) view;
            if (i == themeActivity.b0) {
                aseVar.f(md6.M0(2131753745, "AutoNightLocation"), eve.p, true);
                return;
            }
            if (i == themeActivity.R) {
                aseVar.f(md6.M0(2131751080, "EnableAnimations"), rd7.g1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.K) {
                aseVar.f(md6.M0(2131745155, "SendByEnter"), rd7.g1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.I) {
                aseVar.g(md6.M0(2131745956, "RaiseToSpeak"), md6.M0(2131745955, "RaiseToSpeakInfo"), yda.m0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                aseVar.g(md6.M0(2131745958, "RaiseToListen"), md6.M0(2131745957, "RaiseToListenInfo"), yda.n0, true, true);
                return;
            }
            if (i == themeActivity.J) {
                aseVar.g(md6.M0(2131747785, "NextMediaTap"), md6.M0(2131747784, "NextMediaTapInfo"), yda.o0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                aseVar.g(md6.M0(2131746963, null), md6.M0(2131746962, "PauseMusicOnRecordInfo"), yda.z0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                aseVar.f(md6.M0(2131746964, null), yda.A0, true);
                return;
            }
            if (i == themeActivity.H) {
                aseVar.g(md6.M0(2131751361, "DirectShare"), md6.M0(2131751360, "DirectShareInfo"), yda.s0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                aseVar.g(md6.M0(2131744853, null), md6.M0(2131744852, null), themeActivity.getMessagesController().l5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((ad3) view).a();
                return;
            }
            if (i14 == 19) {
                s39 s39Var = (s39) view;
                if (i == themeActivity.L) {
                    s39Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    s39Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((k68) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                ((uve) view).d(md6.M0(themeActivity.p0 == 1 ? 2131748073 : 2131748075, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    vr7 vr7Var = (vr7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            vr7Var.b(md6.M0(2131748851, null), md6.M0(2131748850, null), R.drawable.msg2_language, themeActivity.getMessagesController().U2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = eve.o != 0;
                        String A0 = z ? eve.A0() : md6.M0(2131753737, "AutoNightThemeOff");
                        if (z) {
                            int i21 = eve.o;
                            A0 = tm6.p(i21 == 1 ? md6.M0(2131753741, "AutoNightScheduled") : i21 == 3 ? md6.M0(2131753740, "AutoNightSystemDefault") : md6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                        }
                        vr7Var.b(md6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    a89 a89Var = (a89) view;
                    d0 d0Var = (d0) a89Var.getAdapter();
                    d0Var.f();
                    int indexOf = d0Var.e.indexOf(d0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = d0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((h66) a89Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - pm.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        wre wreVar = (wre) view;
        wreVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            wreVar.setSubtitle(null);
            int i22 = eve.k6;
            wreVar.g(i22, i22);
            String M0 = md6.M0(2131752493, null);
            i11 = themeActivity.changeUserColor;
            wreVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.F0) {
            wreVar.setSubtitle(null);
            int i23 = eve.k6;
            wreVar.g(i23, i23);
            wreVar.o(R.drawable.msg_theme, md6.M0(2131751204, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            wreVar.setSubtitle(null);
            int i24 = eve.k6;
            wreVar.g(i24, i24);
            wreVar.o(R.drawable.msg_colors, md6.M0(2131751635, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            wreVar.g(eve.D5, eve.A6);
            wreVar.o(R.drawable.msg2_animations, md6.M0(2131748502, null), true);
            wreVar.setSubtitle(md6.M0(2131748501, null));
            wreVar.x = (byte) 60;
            wreVar.s = 64;
            wreVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            wreVar.g(eve.D5, eve.A6);
            wreVar.o(R.drawable.msg2_sticker, md6.M0(2131744240, null), true);
            wreVar.setSubtitle(md6.M0(2131744239, null));
            wreVar.s = 64;
            wreVar.x = (byte) 60;
            wreVar.y = 20;
            return;
        }
        if (i == themeActivity.H0) {
            wreVar.g(eve.D5, eve.A6);
            wreVar.o(R.drawable.msg2_speech, md6.M0(2131744721, null), false);
            wreVar.setSubtitle(md6.M0(2131744747, null));
            wreVar.s = 64;
            wreVar.x = (byte) 60;
            wreVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, aye] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, rve] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        ?? ayeVar;
        View view;
        int i2;
        hm5 hm5Var;
        int i3;
        int i4;
        byte b = 16;
        ave aveVar = null;
        byte b2 = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new tte(context);
                break;
            case 2:
                view = new mse(context);
                break;
            case 3:
                view = new uba(context, (s98) null);
                break;
            case 4:
                ayeVar = new aye(context);
                ayeVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                ayeVar.a = textView;
                fwe.X(textView, eve.A6, null);
                qm8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((md6.a0 ? 5 : 3) | 16);
                boolean z = md6.a0;
                ayeVar.addView(textView, f2i.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                ayeVar.b = imageView;
                fwe.s(imageView, eve.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                ayeVar.addView(imageView, f2i.d(19, 14.0f, (md6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = ayeVar;
                break;
            case 5:
                view = new bh5(context);
                break;
            case 6:
                view = new qve(this, context);
                break;
            case 7:
                view = new ase(context);
                break;
            case 8:
                view = new yve(themeActivity, context);
                break;
            case 9:
                ayeVar = new rve(context, (byte) 0);
                ayeVar.b = new da2[2];
                ayeVar.setOrientation(0);
                ayeVar.setPadding(pm.M(21.0f), pm.M(10.0f), pm.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    da2[] da2VarArr = (da2[]) ayeVar.b;
                    if (i5 >= da2VarArr.length) {
                        view = ayeVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        da2 da2Var = new da2(context, (byte) 0);
                        da2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        da2Var.e = textPaint;
                        da2Var.setWillNotDraw(false);
                        da2Var.c = z2;
                        da2Var.setContentDescription(md6.M0(z2 ? 2131752147 : 2131752148, null));
                        textPaint.setTextSize(pm.M(13.0f));
                        ca2 ca2Var = new ca2(da2Var, context);
                        da2Var.d = ca2Var;
                        ca2Var.setSize(pm.M(20.0f));
                        da2Var.addView(ca2Var, f2i.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = yda.l1;
                        ca2Var.a(!z2 ? z3 : !z3, false);
                        da2VarArr[i5] = da2Var;
                        ayeVar.addView(((da2[]) ayeVar.b)[i5], f2i.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((da2[]) ayeVar.b)[i5].setOnClickListener(new y6(ayeVar, z2, r0));
                        i5++;
                    }
                }
            case 10:
                view = new vr7(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                sve sveVar = new sve(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = sveVar;
                sveVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new l89(-1, pm.M(148.0f)));
                view = view2;
                break;
            case 12:
                final tve tveVar = new tve(context, aveVar, b2);
                tveVar.setFocusable(false);
                tveVar.setItemAnimator(null);
                tveVar.setLayoutAnimation(null);
                tveVar.setPadding(pm.M(11.0f), 0, pm.M(11.0f), 0);
                tveVar.setClipToPadding(false);
                h66 h66Var = new h66();
                h66Var.i1(0);
                tveVar.setLayoutManager(h66Var);
                final d0 d0Var = new d0(themeActivity, context);
                tveVar.setAdapter(d0Var);
                tveVar.setOnItemClickListener(new o79() { // from class: org.telegram.ui.b0
                    @Override // o79
                    public final void f(int i6, View view3) {
                        ThemeActivity themeActivity2 = c0.this.e;
                        byte b3 = themeActivity2.f;
                        dve B0 = b3 == 1 ? eve.J : eve.B0();
                        d0 d0Var2 = d0Var;
                        if (i6 == d0Var2.b() - 1) {
                            themeActivity2.presentFragment(new oxe(B0, false, 1, false, b3 == 1));
                        } else {
                            cve cveVar = (cve) d0Var2.e.get(i6);
                            int i7 = B0.c0;
                            int i8 = cveVar.a;
                            if (i7 != i8) {
                                eve.K1(B0, b3 == 1, i8, view3);
                                oz3.r(B0, cveVar.a);
                                eve.M1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new oxe(B0, false, 1, i8 >= 100, b3 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = pm.M(52.0f);
                        int i9 = left - M;
                        tve tveVar2 = tveVar;
                        if (i9 < 0) {
                            tveVar2.C0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > tveVar2.getMeasuredWidth()) {
                                tveVar2.C0(i10 - tveVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = tveVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = tveVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                tveVar.setOnItemLongClickListener((q79) new qo9(this, d0Var, b));
                tveVar.setLayoutParams(new l89(-1, pm.M(62.0f)));
                view = tveVar;
                break;
            case 13:
                view = new ove(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new wre(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new feb(context, i2);
                break;
            case 16:
                hm5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View r68Var = new r68(context, hm5Var, 0);
                r68Var.setImportantForAccessibility(4);
                view = r68Var;
                break;
            case 17:
                View ad3Var = new ad3(context, themeActivity, themeActivity.f);
                ad3Var.setFocusable(false);
                ad3Var.setLayoutParams(new l89(-1, -2));
                view = ad3Var;
                break;
            case 19:
                view = new s39(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ct ctVar = new ct(context, null);
                ctVar.i3 = new ArrayList();
                ctVar.k3 = i3;
                ctVar.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
                ctVar.setFocusable(false);
                ctVar.setItemAnimator(null);
                ctVar.setLayoutAnimation(null);
                h66 h66Var2 = new h66(0, false);
                ctVar.j3 = h66Var2;
                ctVar.setLayoutManager(h66Var2);
                ctVar.setAdapter(new xs(ctVar, b2));
                ctVar.i(new ys(ctVar, b2));
                ctVar.setOnItemClickListener(new ws(ctVar, themeActivity, context, b2));
                ctVar.I1();
                view = ctVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new k68(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                q77 q77Var = new q77(context);
                q77Var.setDelegate(new qo9((Object) this, (Object) q77Var, (byte) 15));
                view = q77Var;
                break;
            case 23:
                uve uveVar = new uve(context);
                uveVar.H = -1;
                uveVar.I = 1.0f;
                view = uveVar;
                break;
        }
        return new k79(view);
    }

    @Override // d89
    public final void y(z89 z89Var) {
        if (z89Var.f == 4) {
            ((aye) z89Var.a).setTypeChecked(z89Var.b() == eve.o);
        }
    }
}
