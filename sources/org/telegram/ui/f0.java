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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class f0 extends qa9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // xa9
    public final int b() {
        return this.e.L0;
    }

    @Override // xa9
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
        if (i == themeActivity.g0 || i == themeActivity.a0 || i == themeActivity.w0 || i == themeActivity.C0 || i == themeActivity.I0) {
            return 2;
        }
        if (i == themeActivity.s0 || i == themeActivity.W || i == themeActivity.d0 || i == themeActivity.P || i == themeActivity.i0 || i == themeActivity.o0 || i == themeActivity.l0 || i == themeActivity.K || i == themeActivity.K0 || i == themeActivity.A0 || i == themeActivity.D0 || i == themeActivity.E0 || i == themeActivity.F0) {
            return 3;
        }
        if (i == themeActivity.S || i == themeActivity.T || i == themeActivity.U || i == themeActivity.V) {
            return 4;
        }
        if (i == themeActivity.X || i == themeActivity.e0 || i == themeActivity.h0 || i == themeActivity.y || i == themeActivity.j0 || i == themeActivity.x || i == themeActivity.m0 || i == themeActivity.k0 || i == themeActivity.u0 || i == themeActivity.x0 || i == themeActivity.J0 || i == themeActivity.G0 || i == themeActivity.H0) {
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
        if (i == i3 || i == themeActivity.E || i == themeActivity.t0) {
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
        if (i == i10 || i == themeActivity.z0) {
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
        if (i == i13 || i == themeActivity.B0) {
            return 14;
        }
        if (i == themeActivity.v0) {
            return 15;
        }
        if (i == themeActivity.y0) {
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

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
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
        int i14 = ub9Var.f;
        View view = ub9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            oqb oqbVar = (oqb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (xrb.o == 0 || xrb.J == null) {
                    oqbVar.c(xd6.M0(2131753769, null), xd6.M0(2131753768, null), false, false);
                    return;
                } else {
                    oqbVar.c(xd6.M0(2131753769, null), xrb.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = xrb.r;
                int i16 = i15 / 60;
                oqbVar.c(xd6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = xrb.s;
                int i18 = i17 / 60;
                oqbVar.c(xd6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                oqbVar.c(xd6.M0(2131753766, "AutoNightUpdateLocation"), xrb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = ef7.e1().getInt("sortContactsBy", 0);
                oqbVar.c(xd6.M0(2131745011, "SortBy"), i19 == 0 ? xd6.M0(2131751557, "Default") : i19 == 1 ? xd6.M0(2131745007, "FirstName") : xd6.M0(2131745006, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                oqbVar.b(xd6.M0(2131749010, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = qia.o1;
                oqbVar.c(xd6.M0(2131751324, "DistanceUnits"), i20 == 0 ? xd6.M0(2131751323, "DistanceUnitsAutomatic") : i20 == 1 ? xd6.M0(2131751322, "DistanceUnitsKilometers") : xd6.M0(2131751321, "DistanceUnitsMiles"), themeActivity.Q0, themeActivity.F0 >= 0);
                themeActivity.Q0 = false;
                return;
            } else if (i == themeActivity.M) {
                oqbVar.c(xd6.M0(2131745519, null), sz9.a().a, themeActivity.R0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    oqbVar.c(xd6.M0(2131748185, null), xd6.M0(qia.r0 ? 2131748183 : 2131748184, null), themeActivity.P0, false);
                    themeActivity.P0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            fpb fpbVar = (fpb) view;
            fpbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                fpbVar.setText(xd6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (xrb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                fpbVar.setText(ThemeActivity.w0());
                return;
            }
            if (i == themeActivity.w0) {
                fpbVar.setText(xd6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                fpbVar.setText(xd6.M0(2131748611, "LiteModeInfo"));
                return;
            } else {
                fpbVar.setFixedSize(12);
                fpbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            yub yubVar = (yub) view;
            if (i == themeActivity.S) {
                yubVar.a(xd6.M0(2131753778, "AutoNightDisabled"), xrb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                yubVar.a(xd6.M0(2131753772, "AutoNightScheduled"), xrb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                yubVar.a(xd6.M0(2131753781, "AutoNightAdaptive"), xrb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    yubVar.a(xd6.M0(2131753771, "AutoNightSystemDefault"), xrb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            oh5 oh5Var = (oh5) view;
            if (i == themeActivity.X) {
                oh5Var.setText(xd6.M0(2131753773, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                oh5Var.setText(xd6.M0(2131753780, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                oh5Var.setText(xd6.M0(2131753774, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                oh5Var.setText(xd6.M0(2131745703, "SETTINGS"));
                return;
            }
            if (i == themeActivity.j0) {
                if (themeActivity.f == 3) {
                    oh5Var.setText(xd6.M0(2131752812, "BuildMyOwnTheme"));
                    return;
                } else {
                    oh5Var.setText(xd6.M0(2131751968, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                oh5Var.setText(xd6.M0(2131743836, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.m0) {
                oh5Var.setText(xd6.M0(2131752182, "ChatList"));
                return;
            }
            if (i == themeActivity.k0) {
                oh5Var.setText(xd6.M0(2131752813, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.u0) {
                oh5Var.setText(xd6.M0(2131752179, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.x0) {
                oh5Var.setText(xd6.M0(2131745371, "SelectTheme"));
                return;
            }
            if (i == themeActivity.J0) {
                oh5Var.setText(xd6.M0(2131754225, null));
                return;
            } else if (i == themeActivity.H0) {
                oh5Var.setText(xd6.M0(2131747484, "OtherSettings"));
                return;
            } else {
                if (i == themeActivity.G0) {
                    oh5Var.setText(xd6.M0(2131748406, "MediaAndSoundSettings"));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((dz0) view).setProgress(xrb.q);
            return;
        }
        if (i14 == 7) {
            tob tobVar = (tob) view;
            if (i == themeActivity.Y) {
                tobVar.f(xd6.M0(2131753776, "AutoNightLocation"), xrb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                tobVar.f(xd6.M0(2131751114, "EnableAnimations"), ef7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                tobVar.f(xd6.M0(2131745352, "SendByEnter"), ef7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                tobVar.g(xd6.M0(2131746144, "RaiseToSpeak"), xd6.M0(2131746143, "RaiseToSpeakInfo"), qia.o0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                tobVar.g(xd6.M0(2131746146, "RaiseToListen"), xd6.M0(2131746145, "RaiseToListenInfo"), qia.p0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                tobVar.g(xd6.M0(2131747972, "NextMediaTap"), xd6.M0(2131747971, "NextMediaTapInfo"), qia.q0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                tobVar.g(xd6.M0(2131747150, null), xd6.M0(2131747149, "PauseMusicOnRecordInfo"), qia.B0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                tobVar.f(xd6.M0(2131747151, null), qia.C0, true);
                return;
            }
            if (i == themeActivity.E) {
                tobVar.g(xd6.M0(2131751395, "DirectShare"), xd6.M0(2131751394, "DirectShareInfo"), qia.u0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                tobVar.g(xd6.M0(2131745050, null), xd6.M0(2131745049, null), themeActivity.getMessagesController().g5(), true, true);
                return;
            } else {
                if (i == themeActivity.t0) {
                    tobVar.f(xd6.M0(2131753660, "BlurInChat"), qia.f(), true);
                    return;
                }
                return;
            }
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((md3) view).a();
                return;
            }
            if (i14 == 19) {
                v59 v59Var = (v59) view;
                if (i == themeActivity.I) {
                    v59Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    v59Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((q68) view).set(themeActivity.getUserConfig().f());
                return;
            }
            switch (i14) {
                case 10:
                    wr7 wr7Var = (wr7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            wr7Var.b(xd6.M0(2131748955, null), xd6.M0(2131748954, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = xrb.o != 0;
                        String A0 = z ? xrb.A0() : xd6.M0(2131753768, "AutoNightThemeOff");
                        if (z) {
                            int i21 = xrb.o;
                            A0 = uv6.o(i21 == 1 ? xd6.M0(2131753772, "AutoNightScheduled") : i21 == 3 ? xd6.M0(2131753771, "AutoNightSystemDefault") : xd6.M0(2131753781, "AutoNightAdaptive"), " ", A0);
                        }
                        wr7Var.b(xd6.M0(2131753769, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
                        break;
                    }
                    break;
                case 11:
                    if (this.d) {
                        themeActivity.c.D1(themeActivity.b.getMeasuredWidth());
                        this.d = false;
                        break;
                    }
                    break;
                case 12:
                    ra9 ra9Var = (ra9) view;
                    g0 g0Var = (g0) ra9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((e76) ra9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - hl.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        pob pobVar = (pob) view;
        pobVar.w = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            pobVar.setSubtitle(null);
            int i22 = xrb.q6;
            pobVar.g(i22, i22);
            String M0 = xd6.M0(2131752523, null);
            i11 = themeActivity.changeUserColor;
            pobVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.z0) {
            pobVar.setSubtitle(null);
            int i23 = xrb.q6;
            pobVar.g(i23, i23);
            pobVar.o(R.drawable.msg_theme, xd6.M0(2131751238, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            pobVar.setSubtitle(null);
            int i24 = xrb.q6;
            pobVar.g(i24, i24);
            pobVar.o(R.drawable.msg_colors, xd6.M0(2131751669, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            pobVar.g(xrb.J5, xrb.G6);
            pobVar.o(R.drawable.msg2_animations, xd6.M0(2131748612, null), true);
            pobVar.setSubtitle(xd6.M0(2131748611, null));
            pobVar.w = (byte) 60;
            pobVar.s = 64;
            pobVar.x = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            pobVar.g(xrb.J5, xrb.G6);
            pobVar.o(R.drawable.msg2_sticker, xd6.M0(2131744506, null), true);
            pobVar.setSubtitle(xd6.M0(2131744505, null));
            pobVar.s = 64;
            pobVar.w = (byte) 60;
            pobVar.x = 20;
            return;
        }
        if (i == themeActivity.B0) {
            pobVar.g(xrb.J5, xrb.G6);
            pobVar.o(R.drawable.msg2_speech, xd6.M0(2131744950, null), false);
            pobVar.setSubtitle(xd6.M0(2131744976, null));
            pobVar.s = 64;
            pobVar.w = (byte) 60;
            pobVar.x = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, yub] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, lsb] */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        ?? yubVar;
        View view;
        int i2;
        zm5 zm5Var;
        int i3;
        int i4;
        trb trbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new oqb(context);
                break;
            case 2:
                view = new fpb(context);
                break;
            case 3:
                view = new kga(context, (jl9) null);
                break;
            case 4:
                yubVar = new yub(context);
                yubVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                yubVar.a = textView;
                vsb.X(textView, xrb.G6, null);
                tn8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((xd6.a0 ? 5 : 3) | 16);
                boolean z = xd6.a0;
                yubVar.addView(textView, rwe.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                yubVar.b = imageView;
                vsb.s(imageView, xrb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                yubVar.addView(imageView, rwe.d(19, 14.0f, (xd6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = yubVar;
                break;
            case 5:
                view = new oh5(context);
                break;
            case 6:
                view = new ksb(this, context);
                break;
            case 7:
                view = new tob(context);
                break;
            case 8:
                view = new osb(themeActivity, context);
                break;
            case 9:
                yubVar = new lsb(context, (byte) 0);
                yubVar.b = new xa2[2];
                yubVar.setOrientation(0);
                yubVar.setPadding(hl.M(21.0f), hl.M(10.0f), hl.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    xa2[] xa2VarArr = (xa2[]) yubVar.b;
                    if (i5 >= xa2VarArr.length) {
                        view = yubVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        xa2 xa2Var = new xa2(context, (byte) 0);
                        xa2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        xa2Var.e = textPaint;
                        xa2Var.setWillNotDraw(false);
                        xa2Var.c = z2;
                        xa2Var.setContentDescription(xd6.M0(z2 ? 2131752180 : 2131752181, null));
                        textPaint.setTextSize(hl.M(13.0f));
                        wa2 wa2Var = new wa2(xa2Var, context);
                        xa2Var.d = wa2Var;
                        wa2Var.setSize(hl.M(20.0f));
                        xa2Var.addView(wa2Var, rwe.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = qia.l1;
                        wa2Var.a(!z2 ? z3 : !z3, false);
                        xa2VarArr[i5] = xa2Var;
                        yubVar.addView(((xa2[]) yubVar.b)[i5], rwe.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((xa2[]) yubVar.b)[i5].setOnClickListener(new v6(r0, yubVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new wr7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                msb msbVar = new msb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = msbVar;
                msbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new gb9(-1, hl.M(148.0f)));
                view = view2;
                break;
            case 12:
                final nsb nsbVar = new nsb(context, trbVar, b);
                nsbVar.setFocusable(false);
                nsbVar.setItemAnimator(null);
                nsbVar.setLayoutAnimation(null);
                nsbVar.setPadding(hl.M(11.0f), 0, hl.M(11.0f), 0);
                nsbVar.setClipToPadding(false);
                e76 e76Var = new e76();
                e76Var.i1(0);
                nsbVar.setLayoutManager(e76Var);
                final g0 g0Var = new g0(themeActivity, context);
                nsbVar.setAdapter(g0Var);
                nsbVar.setOnItemClickListener(new fa9() { // from class: org.telegram.ui.e0
                    @Override // fa9
                    public final void d(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        wrb B0 = b2 == 1 ? xrb.J : xrb.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new nub(B0, false, 1, false, b2 == 1));
                        } else {
                            vrb vrbVar = (vrb) g0Var2.e.get(i6);
                            int i7 = B0.Z;
                            int i8 = vrbVar.a;
                            if (i7 != i8) {
                                xrb.I1(B0, b2 == 1, i8, view3);
                                qz3.q(B0, vrbVar.a);
                                xrb.K1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new nub(B0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = hl.M(52.0f);
                        int i9 = left - M;
                        nsb nsbVar2 = nsbVar;
                        if (i9 < 0) {
                            nsbVar2.z0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > nsbVar2.getMeasuredWidth()) {
                                nsbVar2.z0(i10 - nsbVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = nsbVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = nsbVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                nsbVar.setOnItemLongClickListener((ha9) new r0a(this, g0Var, (byte) 11));
                nsbVar.setLayoutParams(new gb9(-1, hl.M(62.0f)));
                view = nsbVar;
                break;
            case 13:
                view = new isb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new pob(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new ikb(context, i2);
                break;
            case 16:
                zm5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View b78Var = new b78(context, zm5Var, 0);
                b78Var.setImportantForAccessibility(4);
                view = b78Var;
                break;
            case 17:
                View md3Var = new md3(context, themeActivity, themeActivity.f);
                md3Var.setFocusable(false);
                md3Var.setLayoutParams(new gb9(-1, -2));
                view = md3Var;
                break;
            case 19:
                view = new v59(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                or orVar = new or(context, null);
                orVar.f3 = new ArrayList();
                orVar.h3 = i3;
                orVar.setPadding(0, hl.M(12.0f), 0, hl.M(12.0f));
                orVar.setFocusable(false);
                orVar.setItemAnimator(null);
                orVar.setLayoutAnimation(null);
                e76 e76Var2 = new e76(0, false);
                orVar.g3 = e76Var2;
                orVar.setLayoutManager(e76Var2);
                orVar.setAdapter(new jr(orVar, b));
                orVar.i(new kr(orVar, b));
                orVar.setOnItemClickListener(new ir(orVar, themeActivity, context, b));
                orVar.C1();
                view = orVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new q68(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new ba9(view);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        if (ub9Var.f == 4) {
            ((yub) ub9Var.a).setTypeChecked(ub9Var.b() == xrb.o);
        }
    }
}
