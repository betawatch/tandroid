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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class f0 extends tb9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // cc9
    public final int b() {
        return this.e.L0;
    }

    @Override // cc9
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

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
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
        int i14 = zc9Var.f;
        View view = zc9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            vrb vrbVar = (vrb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (etb.o == 0 || etb.J == null) {
                    vrbVar.c(ue6.M0(2131753769, null), ue6.M0(2131753768, null), false, false);
                    return;
                } else {
                    vrbVar.c(ue6.M0(2131753769, null), etb.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = etb.r;
                int i16 = i15 / 60;
                vrbVar.c(ue6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = etb.s;
                int i18 = i17 / 60;
                vrbVar.c(ue6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                vrbVar.c(ue6.M0(2131753766, "AutoNightUpdateLocation"), etb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = fg7.e1().getInt("sortContactsBy", 0);
                vrbVar.c(ue6.M0(2131745009, "SortBy"), i19 == 0 ? ue6.M0(2131751557, "Default") : i19 == 1 ? ue6.M0(2131745005, "FirstName") : ue6.M0(2131745004, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                vrbVar.b(ue6.M0(2131749010, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = wja.o1;
                vrbVar.c(ue6.M0(2131751324, "DistanceUnits"), i20 == 0 ? ue6.M0(2131751323, "DistanceUnitsAutomatic") : i20 == 1 ? ue6.M0(2131751322, "DistanceUnitsKilometers") : ue6.M0(2131751321, "DistanceUnitsMiles"), themeActivity.Q0, themeActivity.F0 >= 0);
                themeActivity.Q0 = false;
                return;
            } else if (i == themeActivity.M) {
                vrbVar.c(ue6.M0(2131745517, null), w0a.a().a, themeActivity.R0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    vrbVar.c(ue6.M0(2131748185, null), ue6.M0(wja.r0 ? 2131748183 : 2131748184, null), themeActivity.P0, false);
                    themeActivity.P0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            nqb nqbVar = (nqb) view;
            nqbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                nqbVar.setText(ue6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (etb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                nqbVar.setText(ThemeActivity.x0());
                return;
            }
            if (i == themeActivity.w0) {
                nqbVar.setText(ue6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                nqbVar.setText(ue6.M0(2131748611, "LiteModeInfo"));
                return;
            } else {
                nqbVar.setFixedSize(12);
                nqbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            fwb fwbVar = (fwb) view;
            if (i == themeActivity.S) {
                fwbVar.a(ue6.M0(2131753778, "AutoNightDisabled"), etb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                fwbVar.a(ue6.M0(2131753772, "AutoNightScheduled"), etb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                fwbVar.a(ue6.M0(2131753781, "AutoNightAdaptive"), etb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    fwbVar.a(ue6.M0(2131753771, "AutoNightSystemDefault"), etb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            li5 li5Var = (li5) view;
            if (i == themeActivity.X) {
                li5Var.setText(ue6.M0(2131753773, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                li5Var.setText(ue6.M0(2131753780, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                li5Var.setText(ue6.M0(2131753774, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                li5Var.setText(ue6.M0(2131745701, "SETTINGS"));
                return;
            }
            if (i == themeActivity.j0) {
                if (themeActivity.f == 3) {
                    li5Var.setText(ue6.M0(2131752812, "BuildMyOwnTheme"));
                    return;
                } else {
                    li5Var.setText(ue6.M0(2131751968, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                li5Var.setText(ue6.M0(2131743834, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.m0) {
                li5Var.setText(ue6.M0(2131752182, "ChatList"));
                return;
            }
            if (i == themeActivity.k0) {
                li5Var.setText(ue6.M0(2131752813, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.u0) {
                li5Var.setText(ue6.M0(2131752179, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.x0) {
                li5Var.setText(ue6.M0(2131745369, "SelectTheme"));
                return;
            }
            if (i == themeActivity.J0) {
                li5Var.setText(ue6.M0(2131754225, null));
                return;
            } else if (i == themeActivity.H0) {
                li5Var.setText(ue6.M0(2131747482, "OtherSettings"));
                return;
            } else {
                if (i == themeActivity.G0) {
                    li5Var.setText(ue6.M0(2131748406, "MediaAndSoundSettings"));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((oz0) view).setProgress(etb.q);
            return;
        }
        if (i14 == 7) {
            bqb bqbVar = (bqb) view;
            if (i == themeActivity.Y) {
                bqbVar.f(ue6.M0(2131753776, "AutoNightLocation"), etb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                bqbVar.f(ue6.M0(2131751114, "EnableAnimations"), fg7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                bqbVar.f(ue6.M0(2131745350, "SendByEnter"), fg7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                bqbVar.g(ue6.M0(2131746142, "RaiseToSpeak"), ue6.M0(2131746141, "RaiseToSpeakInfo"), wja.o0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                bqbVar.g(ue6.M0(2131746144, "RaiseToListen"), ue6.M0(2131746143, "RaiseToListenInfo"), wja.p0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                bqbVar.g(ue6.M0(2131747970, "NextMediaTap"), ue6.M0(2131747969, "NextMediaTapInfo"), wja.q0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                bqbVar.g(ue6.M0(2131747148, null), ue6.M0(2131747147, "PauseMusicOnRecordInfo"), wja.B0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                bqbVar.f(ue6.M0(2131747149, null), wja.C0, true);
                return;
            }
            if (i == themeActivity.E) {
                bqbVar.g(ue6.M0(2131751395, "DirectShare"), ue6.M0(2131751394, "DirectShareInfo"), wja.u0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                bqbVar.g(ue6.M0(2131745048, null), ue6.M0(2131745047, null), themeActivity.getMessagesController().g5(), true, true);
                return;
            } else {
                if (i == themeActivity.t0) {
                    bqbVar.f(ue6.M0(2131753660, "BlurInChat"), wja.f(), true);
                    return;
                }
                return;
            }
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((ge3) view).a();
                return;
            }
            if (i14 == 19) {
                z69 z69Var = (z69) view;
                if (i == themeActivity.I) {
                    z69Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    z69Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((u78) view).set(themeActivity.getUserConfig().f());
                return;
            }
            switch (i14) {
                case 10:
                    at7 at7Var = (at7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            at7Var.b(ue6.M0(2131748955, null), ue6.M0(2131748954, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = etb.o != 0;
                        String A0 = z ? etb.A0() : ue6.M0(2131753768, "AutoNightThemeOff");
                        if (z) {
                            int i21 = etb.o;
                            A0 = rw6.o(i21 == 1 ? ue6.M0(2131753772, "AutoNightScheduled") : i21 == 3 ? ue6.M0(2131753771, "AutoNightSystemDefault") : ue6.M0(2131753781, "AutoNightAdaptive"), " ", A0);
                        }
                        at7Var.b(ue6.M0(2131753769, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
                        break;
                    }
                    break;
                case 11:
                    if (this.d) {
                        themeActivity.c.G1(themeActivity.b.getMeasuredWidth());
                        this.d = false;
                        break;
                    }
                    break;
                case 12:
                    ub9 ub9Var = (ub9) view;
                    g0 g0Var = (g0) ub9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((a86) ub9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - gl.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        xpb xpbVar = (xpb) view;
        xpbVar.w = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            xpbVar.setSubtitle(null);
            int i22 = etb.q6;
            xpbVar.g(i22, i22);
            String M0 = ue6.M0(2131752523, null);
            i11 = themeActivity.changeUserColor;
            xpbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.z0) {
            xpbVar.setSubtitle(null);
            int i23 = etb.q6;
            xpbVar.g(i23, i23);
            xpbVar.o(R.drawable.msg_theme, ue6.M0(2131751238, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            xpbVar.setSubtitle(null);
            int i24 = etb.q6;
            xpbVar.g(i24, i24);
            xpbVar.o(R.drawable.msg_colors, ue6.M0(2131751669, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            xpbVar.g(etb.J5, etb.G6);
            xpbVar.o(R.drawable.msg2_animations, ue6.M0(2131748612, null), true);
            xpbVar.setSubtitle(ue6.M0(2131748611, null));
            xpbVar.w = (byte) 60;
            xpbVar.s = 64;
            xpbVar.x = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            xpbVar.g(etb.J5, etb.G6);
            xpbVar.o(R.drawable.msg2_sticker, ue6.M0(2131744504, null), true);
            xpbVar.setSubtitle(ue6.M0(2131744503, null));
            xpbVar.s = 64;
            xpbVar.w = (byte) 60;
            xpbVar.x = 20;
            return;
        }
        if (i == themeActivity.B0) {
            xpbVar.g(etb.J5, etb.G6);
            xpbVar.o(R.drawable.msg2_speech, ue6.M0(2131744948, null), false);
            xpbVar.setSubtitle(ue6.M0(2131744974, null));
            xpbVar.s = 64;
            xpbVar.w = (byte) 60;
            xpbVar.x = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, fwb] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, stb] */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        ?? fwbVar;
        View view;
        int i2;
        wn5 wn5Var;
        int i3;
        int i4;
        atb atbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new vrb(context);
                break;
            case 2:
                view = new nqb(context);
                break;
            case 3:
                view = new pha(context, (nm9) null);
                break;
            case 4:
                fwbVar = new fwb(context);
                fwbVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                fwbVar.a = textView;
                cub.X(textView, etb.G6, null);
                zo8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((ue6.a0 ? 5 : 3) | 16);
                boolean z = ue6.a0;
                fwbVar.addView(textView, vxe.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                fwbVar.b = imageView;
                cub.s(imageView, etb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                fwbVar.addView(imageView, vxe.d(19, 14.0f, (ue6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = fwbVar;
                break;
            case 5:
                view = new li5(context);
                break;
            case 6:
                view = new rtb(this, context);
                break;
            case 7:
                view = new bqb(context);
                break;
            case 8:
                view = new vtb(themeActivity, context);
                break;
            case 9:
                fwbVar = new stb(context, (byte) 0);
                fwbVar.b = new rb2[2];
                fwbVar.setOrientation(0);
                fwbVar.setPadding(gl.M(21.0f), gl.M(10.0f), gl.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    rb2[] rb2VarArr = (rb2[]) fwbVar.b;
                    if (i5 >= rb2VarArr.length) {
                        view = fwbVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        rb2 rb2Var = new rb2(context, (byte) 0);
                        rb2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        rb2Var.e = textPaint;
                        rb2Var.setWillNotDraw(false);
                        rb2Var.c = z2;
                        rb2Var.setContentDescription(ue6.M0(z2 ? 2131752180 : 2131752181, null));
                        textPaint.setTextSize(gl.M(13.0f));
                        qb2 qb2Var = new qb2(rb2Var, context);
                        rb2Var.d = qb2Var;
                        qb2Var.setSize(gl.M(20.0f));
                        rb2Var.addView(qb2Var, vxe.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = wja.l1;
                        qb2Var.a(!z2 ? z3 : !z3, false);
                        rb2VarArr[i5] = rb2Var;
                        fwbVar.addView(((rb2[]) fwbVar.b)[i5], vxe.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((rb2[]) fwbVar.b)[i5].setOnClickListener(new v6(r0, fwbVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new at7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                ttb ttbVar = new ttb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = ttbVar;
                ttbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new lc9(-1, gl.M(148.0f)));
                view = view2;
                break;
            case 12:
                final utb utbVar = new utb(context, atbVar, b);
                utbVar.setFocusable(false);
                utbVar.setItemAnimator(null);
                utbVar.setLayoutAnimation(null);
                utbVar.setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
                utbVar.setClipToPadding(false);
                a86 a86Var = new a86();
                a86Var.i1(0);
                utbVar.setLayoutManager(a86Var);
                final g0 g0Var = new g0(themeActivity, context);
                utbVar.setAdapter(g0Var);
                utbVar.setOnItemClickListener(new ib9() { // from class: org.telegram.ui.e0
                    @Override // ib9
                    public final void c(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        dtb B0 = b2 == 1 ? etb.J : etb.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new uvb(B0, false, 1, false, b2 == 1));
                        } else {
                            ctb ctbVar = (ctb) g0Var2.e.get(i6);
                            int i7 = B0.Z;
                            int i8 = ctbVar.a;
                            if (i7 != i8) {
                                etb.I1(B0, b2 == 1, i8, view3);
                                m04.q(B0, ctbVar.a);
                                etb.K1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new uvb(B0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = gl.M(52.0f);
                        int i9 = left - M;
                        utb utbVar2 = utbVar;
                        if (i9 < 0) {
                            utbVar2.A0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > utbVar2.getMeasuredWidth()) {
                                utbVar2.A0(i10 - utbVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = utbVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = utbVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                utbVar.setOnItemLongClickListener((kb9) new u1a(this, g0Var, (byte) 11));
                utbVar.setLayoutParams(new lc9(-1, gl.M(62.0f)));
                view = utbVar;
                break;
            case 13:
                view = new ptb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new xpb(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new olb(context, i2);
                break;
            case 16:
                wn5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View f88Var = new f88(context, wn5Var, 0);
                f88Var.setImportantForAccessibility(4);
                view = f88Var;
                break;
            case 17:
                View ge3Var = new ge3(context, themeActivity, themeActivity.f);
                ge3Var.setFocusable(false);
                ge3Var.setLayoutParams(new lc9(-1, -2));
                view = ge3Var;
                break;
            case 19:
                view = new z69(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                nr nrVar = new nr(context, null);
                nrVar.f3 = new ArrayList();
                nrVar.h3 = i3;
                nrVar.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                nrVar.setFocusable(false);
                nrVar.setItemAnimator(null);
                nrVar.setLayoutAnimation(null);
                a86 a86Var2 = new a86(0, false);
                nrVar.g3 = a86Var2;
                nrVar.setLayoutManager(a86Var2);
                nrVar.setAdapter(new ir(nrVar, b));
                nrVar.i(new jr(nrVar, b));
                nrVar.setOnItemClickListener(new hr(nrVar, themeActivity, context, b));
                nrVar.F1();
                view = nrVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new u78(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new eb9(view);
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        if (zc9Var.f == 4) {
            ((fwb) zc9Var.a).setTypeChecked(zc9Var.b() == etb.o);
        }
    }
}
