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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class c0 extends jf9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public c0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // of9
    public final int b() {
        return this.e.R0;
    }

    @Override // of9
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

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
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
        int i14 = kg9Var.f;
        View view = kg9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            rhe rheVar = (rhe) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (aje.o == 0 || aje.J == null) {
                    rheVar.c(ki6.M0(2131753738, null), ki6.M0(2131753737, null), false, false);
                    return;
                } else {
                    rheVar.c(ki6.M0(2131753738, null), aje.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.e0) {
                int i15 = aje.r;
                int i16 = i15 / 60;
                rheVar.c(ki6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.f0) {
                int i17 = aje.s;
                int i18 = i17 / 60;
                rheVar.c(ki6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.c0) {
                rheVar.c(ki6.M0(2131753735, "AutoNightUpdateLocation"), aje.w, false, false);
                return;
            }
            if (i == themeActivity.U) {
                int i19 = gj7.g1().getInt("sortContactsBy", 0);
                rheVar.c(ki6.M0(2131744818, "SortBy"), i19 == 0 ? ki6.M0(2131751523, "Default") : i19 == 1 ? ki6.M0(2131744814, "FirstName") : ki6.M0(2131744813, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.T) {
                rheVar.b(ki6.M0(2131748906, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.O) {
                int i20 = fna.o1;
                rheVar.c(ki6.M0(2131751290, "DistanceUnits"), i20 == 0 ? ki6.M0(2131751289, "DistanceUnitsAutomatic") : i20 == 1 ? ki6.M0(2131751288, "DistanceUnitsKilometers") : ki6.M0(2131751287, "DistanceUnitsMiles"), themeActivity.W0, themeActivity.L0 >= 0);
                themeActivity.W0 = false;
                return;
            } else if (i == themeActivity.P) {
                rheVar.c(ki6.M0(2131745361, null), f4a.a().a, themeActivity.X0, false);
                return;
            } else {
                if (i == themeActivity.Q) {
                    rheVar.c(ki6.M0(2131748073, null), ki6.M0(fna.p0 ? 2131748071 : 2131748072, null), themeActivity.V0, false);
                    themeActivity.V0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            jge jgeVar = (jge) view;
            jgeVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                jgeVar.setText(ki6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (aje.q * 100.0f))));
                return;
            }
            if (i == themeActivity.d0) {
                jgeVar.setText(ThemeActivity.F0());
                return;
            }
            if (i == themeActivity.C0) {
                jgeVar.setText(ki6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                jgeVar.setText(ki6.M0(2131748504, "LiteModeInfo"));
                return;
            } else {
                jgeVar.setFixedSize(12);
                jgeVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            cme cmeVar = (cme) view;
            if (i == themeActivity.V) {
                cmeVar.a(ki6.M0(2131753747, "AutoNightDisabled"), aje.o == 0, true);
                return;
            }
            if (i == themeActivity.W) {
                cmeVar.a(ki6.M0(2131753741, "AutoNightScheduled"), aje.o == 1, true);
                return;
            } else if (i == themeActivity.X) {
                cmeVar.a(ki6.M0(2131753750, "AutoNightAdaptive"), aje.o == 2, themeActivity.Y != -1);
                return;
            } else {
                if (i == themeActivity.Y) {
                    cmeVar.a(ki6.M0(2131753740, "AutoNightSystemDefault"), aje.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            zl5 zl5Var = (zl5) view;
            if (i == themeActivity.a0) {
                zl5Var.setText(ki6.M0(2131753742, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.h0) {
                zl5Var.setText(ki6.M0(2131753749, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.k0) {
                zl5Var.setText(ki6.M0(2131753743, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                zl5Var.setText(ki6.M0(2131745545, "SETTINGS"));
                return;
            }
            if (i == themeActivity.q0) {
                if (themeActivity.f == 3) {
                    zl5Var.setText(ki6.M0(2131752782, "BuildMyOwnTheme"));
                    return;
                } else {
                    zl5Var.setText(ki6.M0(2131751934, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                zl5Var.setText(ki6.M0(2131743640, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.t0) {
                zl5Var.setText(ki6.M0(2131752149, "ChatList"));
                return;
            }
            if (i == themeActivity.r0) {
                zl5Var.setText(ki6.M0(2131752783, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.A0) {
                zl5Var.setText(ki6.M0(2131752146, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.D0) {
                zl5Var.setText(ki6.M0(2131745207, "SelectTheme"));
                return;
            }
            if (i == themeActivity.P0) {
                zl5Var.setText(ki6.M0(2131754193, null));
                return;
            }
            if (i == themeActivity.N0) {
                zl5Var.setText(ki6.M0(2131747330, "OtherSettings"));
                return;
            } else if (i == themeActivity.M0) {
                zl5Var.setText(ki6.M0(2131748299, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.m0) {
                    zl5Var.setText(ki6.M0(2131748110, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((t01) view).setProgress(aje.q);
            return;
        }
        if (i14 == 7) {
            xfe xfeVar = (xfe) view;
            if (i == themeActivity.b0) {
                xfeVar.f(ki6.M0(2131753745, "AutoNightLocation"), aje.p, true);
                return;
            }
            if (i == themeActivity.R) {
                xfeVar.f(ki6.M0(2131751080, "EnableAnimations"), gj7.g1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.K) {
                xfeVar.f(ki6.M0(2131745188, "SendByEnter"), gj7.g1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.I) {
                xfeVar.g(ki6.M0(2131745989, "RaiseToSpeak"), ki6.M0(2131745988, "RaiseToSpeakInfo"), fna.m0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                xfeVar.g(ki6.M0(2131745991, "RaiseToListen"), ki6.M0(2131745990, "RaiseToListenInfo"), fna.n0, true, true);
                return;
            }
            if (i == themeActivity.J) {
                xfeVar.g(ki6.M0(2131747818, "NextMediaTap"), ki6.M0(2131747817, "NextMediaTapInfo"), fna.o0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                xfeVar.g(ki6.M0(2131746996, null), ki6.M0(2131746995, "PauseMusicOnRecordInfo"), fna.z0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                xfeVar.f(ki6.M0(2131746997, null), fna.A0, true);
                return;
            }
            if (i == themeActivity.H) {
                xfeVar.g(ki6.M0(2131751361, "DirectShare"), ki6.M0(2131751360, "DirectShareInfo"), fna.s0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                xfeVar.g(ki6.M0(2131744886, null), ki6.M0(2131744885, null), themeActivity.getMessagesController().n5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((uf3) view).a();
                return;
            }
            if (i14 == 19) {
                va9 va9Var = (va9) view;
                if (i == themeActivity.L) {
                    va9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    va9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((wb8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                ((rje) view).d(ki6.M0(themeActivity.p0 == 1 ? 2131748106 : 2131748108, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    kx7 kx7Var = (kx7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            kx7Var.b(ki6.M0(2131748851, null), ki6.M0(2131748850, null), R.drawable.msg2_language, themeActivity.getMessagesController().W2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = aje.o != 0;
                        String A0 = z ? aje.A0() : ki6.M0(2131753737, "AutoNightThemeOff");
                        if (z) {
                            int i21 = aje.o;
                            A0 = ss6.o(i21 == 1 ? ki6.M0(2131753741, "AutoNightScheduled") : i21 == 3 ? ki6.M0(2131753740, "AutoNightSystemDefault") : ki6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                        }
                        kx7Var.b(ki6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    kf9 kf9Var = (kf9) view;
                    d0 d0Var = (d0) kf9Var.getAdapter();
                    d0Var.f();
                    int indexOf = d0Var.e.indexOf(d0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = d0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((tb6) kf9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - nm.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        tfe tfeVar = (tfe) view;
        tfeVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            tfeVar.setSubtitle(null);
            int i22 = aje.k6;
            tfeVar.g(i22, i22);
            String M0 = ki6.M0(2131752493, null);
            i11 = themeActivity.changeUserColor;
            tfeVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.F0) {
            tfeVar.setSubtitle(null);
            int i23 = aje.k6;
            tfeVar.g(i23, i23);
            tfeVar.o(R.drawable.msg_theme, ki6.M0(2131751204, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            tfeVar.setSubtitle(null);
            int i24 = aje.k6;
            tfeVar.g(i24, i24);
            tfeVar.o(R.drawable.msg_colors, ki6.M0(2131751635, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            tfeVar.g(aje.D5, aje.A6);
            tfeVar.o(R.drawable.msg2_animations, ki6.M0(2131748505, null), true);
            tfeVar.setSubtitle(ki6.M0(2131748504, null));
            tfeVar.x = (byte) 60;
            tfeVar.s = 64;
            tfeVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            tfeVar.g(aje.D5, aje.A6);
            tfeVar.o(R.drawable.msg2_sticker, ki6.M0(2131744310, null), true);
            tfeVar.setSubtitle(ki6.M0(2131744309, null));
            tfeVar.s = 64;
            tfeVar.x = (byte) 60;
            tfeVar.y = 20;
            return;
        }
        if (i == themeActivity.H0) {
            tfeVar.g(aje.D5, aje.A6);
            tfeVar.o(R.drawable.msg2_speech, ki6.M0(2131744757, null), false);
            tfeVar.setSubtitle(ki6.M0(2131744783, null));
            tfeVar.s = 64;
            tfeVar.x = (byte) 60;
            tfeVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, cme] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, oje] */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        ?? cmeVar;
        View view;
        int i2;
        jr5 jr5Var;
        int i3;
        int i4;
        byte b = 16;
        wie wieVar = null;
        byte b2 = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new rhe(context);
                break;
            case 2:
                view = new jge(context);
                break;
            case 3:
                view = new yka(context, (g59) null);
                break;
            case 4:
                cmeVar = new cme(context);
                cmeVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                cmeVar.a = textView;
                cke.X(textView, aje.A6, null);
                vs8.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((ki6.a0 ? 5 : 3) | 16);
                boolean z = ki6.a0;
                cmeVar.addView(textView, nqh.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                cmeVar.b = imageView;
                cke.s(imageView, aje.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                cmeVar.addView(imageView, nqh.d(19, 14.0f, (ki6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = cmeVar;
                break;
            case 5:
                view = new zl5(context);
                break;
            case 6:
                view = new nje(this, context);
                break;
            case 7:
                view = new xfe(context);
                break;
            case 8:
                view = new vje(themeActivity, context);
                break;
            case 9:
                cmeVar = new oje(context, (byte) 0);
                cmeVar.b = new fc2[2];
                cmeVar.setOrientation(0);
                cmeVar.setPadding(nm.M(21.0f), nm.M(10.0f), nm.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    fc2[] fc2VarArr = (fc2[]) cmeVar.b;
                    if (i5 >= fc2VarArr.length) {
                        view = cmeVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        fc2 fc2Var = new fc2(context, (byte) 0);
                        fc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        fc2Var.e = textPaint;
                        fc2Var.setWillNotDraw(false);
                        fc2Var.c = z2;
                        fc2Var.setContentDescription(ki6.M0(z2 ? 2131752147 : 2131752148, null));
                        textPaint.setTextSize(nm.M(13.0f));
                        ec2 ec2Var = new ec2(fc2Var, context);
                        fc2Var.d = ec2Var;
                        ec2Var.setSize(nm.M(20.0f));
                        fc2Var.addView(ec2Var, nqh.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = fna.l1;
                        ec2Var.a(!z2 ? z3 : !z3, false);
                        fc2VarArr[i5] = fc2Var;
                        cmeVar.addView(((fc2[]) cmeVar.b)[i5], nqh.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((fc2[]) cmeVar.b)[i5].setOnClickListener(new w6(cmeVar, z2, r0));
                        i5++;
                    }
                }
            case 10:
                view = new kx7(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                pje pjeVar = new pje(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = pjeVar;
                pjeVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new wf9(-1, nm.M(148.0f)));
                view = view2;
                break;
            case 12:
                final qje qjeVar = new qje(context, wieVar, b2);
                qjeVar.setFocusable(false);
                qjeVar.setItemAnimator(null);
                qjeVar.setLayoutAnimation(null);
                qjeVar.setPadding(nm.M(11.0f), 0, nm.M(11.0f), 0);
                qjeVar.setClipToPadding(false);
                tb6 tb6Var = new tb6();
                tb6Var.i1(0);
                qjeVar.setLayoutManager(tb6Var);
                final d0 d0Var = new d0(themeActivity, context);
                qjeVar.setAdapter(d0Var);
                qjeVar.setOnItemClickListener(new ye9() { // from class: org.telegram.ui.b0
                    @Override // ye9
                    public final void f(int i6, View view3) {
                        ThemeActivity themeActivity2 = c0.this.e;
                        byte b3 = themeActivity2.f;
                        zie B0 = b3 == 1 ? aje.J : aje.B0();
                        d0 d0Var2 = d0Var;
                        if (i6 == d0Var2.b() - 1) {
                            themeActivity2.presentFragment(new ple(B0, false, 1, false, b3 == 1));
                        } else {
                            yie yieVar = (yie) d0Var2.e.get(i6);
                            int i7 = B0.c0;
                            int i8 = yieVar.a;
                            if (i7 != i8) {
                                aje.K1(B0, b3 == 1, i8, view3);
                                x24.r(B0, yieVar.a);
                                aje.M1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new ple(B0, false, 1, i8 >= 100, b3 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = nm.M(52.0f);
                        int i9 = left - M;
                        qje qjeVar2 = qjeVar;
                        if (i9 < 0) {
                            qjeVar2.C0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > qjeVar2.getMeasuredWidth()) {
                                qjeVar2.C0(i10 - qjeVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = qjeVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = qjeVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                qjeVar.setOnItemLongClickListener((af9) new dx9(this, d0Var, b));
                qjeVar.setLayoutParams(new wf9(-1, nm.M(62.0f)));
                view = qjeVar;
                break;
            case 13:
                view = new lje(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new tfe(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new qob(context, i2);
                break;
            case 16:
                jr5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View hc8Var = new hc8(context, jr5Var, 0);
                hc8Var.setImportantForAccessibility(4);
                view = hc8Var;
                break;
            case 17:
                View uf3Var = new uf3(context, themeActivity, themeActivity.f);
                uf3Var.setFocusable(false);
                uf3Var.setLayoutParams(new wf9(-1, -2));
                view = uf3Var;
                break;
            case 19:
                view = new va9(context, false);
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
                tb6 tb6Var2 = new tb6(0, false);
                atVar.j3 = tb6Var2;
                atVar.setLayoutManager(tb6Var2);
                atVar.setAdapter(new vs(atVar, b2));
                atVar.i(new ws(atVar, b2));
                atVar.setOnItemClickListener(new us(atVar, themeActivity, context, b2));
                atVar.I1();
                view = atVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new wb8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                fd7 fd7Var = new fd7(context);
                fd7Var.setDelegate(new dx9((Object) this, (Object) fd7Var, (byte) 15));
                view = fd7Var;
                break;
            case 23:
                rje rjeVar = new rje(context);
                rjeVar.H = -1;
                rjeVar.I = 1.0f;
                view = rjeVar;
                break;
        }
        return new ue9(view);
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        if (kg9Var.f == 4) {
            ((cme) kg9Var.a).setTypeChecked(kg9Var.b() == aje.o);
        }
    }
}
