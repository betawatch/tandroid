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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class f0 extends t99 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // aa9
    public final int b() {
        return this.e.L0;
    }

    @Override // aa9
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

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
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
        int i14 = xa9Var.f;
        View view = xa9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            rpb rpbVar = (rpb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (brb.o == 0 || brb.J == null) {
                    rpbVar.c(nd6.M0(2131753745, null), nd6.M0(2131753744, null), false, false);
                    return;
                } else {
                    rpbVar.c(nd6.M0(2131753745, null), brb.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = brb.r;
                int i16 = i15 / 60;
                rpbVar.c(nd6.M0(2131753753, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = brb.s;
                int i18 = i17 / 60;
                rpbVar.c(nd6.M0(2131753743, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                rpbVar.c(nd6.M0(2131753742, "AutoNightUpdateLocation"), brb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = ye7.f1().getInt("sortContactsBy", 0);
                rpbVar.c(nd6.M0(2131744987, "SortBy"), i19 == 0 ? nd6.M0(2131751533, "Default") : i19 == 1 ? nd6.M0(2131744983, "FirstName") : nd6.M0(2131744982, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                rpbVar.b(nd6.M0(2131748986, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = rha.o1;
                rpbVar.c(nd6.M0(2131751300, "DistanceUnits"), i20 == 0 ? nd6.M0(2131751299, "DistanceUnitsAutomatic") : i20 == 1 ? nd6.M0(2131751298, "DistanceUnitsKilometers") : nd6.M0(2131751297, "DistanceUnitsMiles"), themeActivity.Q0, themeActivity.F0 >= 0);
                themeActivity.Q0 = false;
                return;
            } else if (i == themeActivity.M) {
                rpbVar.c(nd6.M0(2131745495, null), ty9.a().a, themeActivity.R0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    rpbVar.c(nd6.M0(2131748161, null), nd6.M0(rha.r0 ? 2131748159 : 2131748160, null), themeActivity.P0, false);
                    themeActivity.P0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            job jobVar = (job) view;
            jobVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                jobVar.setText(nd6.a0("AutoNightBrightnessInfo", null, 2131753755, Integer.valueOf((int) (brb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                jobVar.setText(ThemeActivity.x0());
                return;
            }
            if (i == themeActivity.w0) {
                jobVar.setText(nd6.M0(2131752154, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                jobVar.setText(nd6.M0(2131748587, "LiteModeInfo"));
                return;
            } else {
                jobVar.setFixedSize(12);
                jobVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            dub dubVar = (dub) view;
            if (i == themeActivity.S) {
                dubVar.a(nd6.M0(2131753754, "AutoNightDisabled"), brb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                dubVar.a(nd6.M0(2131753748, "AutoNightScheduled"), brb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                dubVar.a(nd6.M0(2131753757, "AutoNightAdaptive"), brb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    dubVar.a(nd6.M0(2131753747, "AutoNightSystemDefault"), brb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            fh5 fh5Var = (fh5) view;
            if (i == themeActivity.X) {
                fh5Var.setText(nd6.M0(2131753749, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                fh5Var.setText(nd6.M0(2131753756, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                fh5Var.setText(nd6.M0(2131753750, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                fh5Var.setText(nd6.M0(2131745679, "SETTINGS"));
                return;
            }
            if (i == themeActivity.j0) {
                if (themeActivity.f == 3) {
                    fh5Var.setText(nd6.M0(2131752788, "BuildMyOwnTheme"));
                    return;
                } else {
                    fh5Var.setText(nd6.M0(2131751944, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                fh5Var.setText(nd6.M0(2131743812, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.m0) {
                fh5Var.setText(nd6.M0(2131752158, "ChatList"));
                return;
            }
            if (i == themeActivity.k0) {
                fh5Var.setText(nd6.M0(2131752789, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.u0) {
                fh5Var.setText(nd6.M0(2131752155, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.x0) {
                fh5Var.setText(nd6.M0(2131745347, "SelectTheme"));
                return;
            }
            if (i == themeActivity.J0) {
                fh5Var.setText(nd6.M0(2131754201, null));
                return;
            } else if (i == themeActivity.H0) {
                fh5Var.setText(nd6.M0(2131747460, "OtherSettings"));
                return;
            } else {
                if (i == themeActivity.G0) {
                    fh5Var.setText(nd6.M0(2131748382, "MediaAndSoundSettings"));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((c01) view).setProgress(brb.q);
            return;
        }
        if (i14 == 7) {
            xnb xnbVar = (xnb) view;
            if (i == themeActivity.Y) {
                xnbVar.f(nd6.M0(2131753752, "AutoNightLocation"), brb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                xnbVar.f(nd6.M0(2131751090, "EnableAnimations"), ye7.f1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                xnbVar.f(nd6.M0(2131745328, "SendByEnter"), ye7.f1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                xnbVar.g(nd6.M0(2131746120, "RaiseToSpeak"), nd6.M0(2131746119, "RaiseToSpeakInfo"), rha.o0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                xnbVar.g(nd6.M0(2131746122, "RaiseToListen"), nd6.M0(2131746121, "RaiseToListenInfo"), rha.p0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                xnbVar.g(nd6.M0(2131747948, "NextMediaTap"), nd6.M0(2131747947, "NextMediaTapInfo"), rha.q0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                xnbVar.g(nd6.M0(2131747126, null), nd6.M0(2131747125, "PauseMusicOnRecordInfo"), rha.B0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                xnbVar.f(nd6.M0(2131747127, null), rha.C0, true);
                return;
            }
            if (i == themeActivity.E) {
                xnbVar.g(nd6.M0(2131751371, "DirectShare"), nd6.M0(2131751370, "DirectShareInfo"), rha.u0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                xnbVar.g(nd6.M0(2131745026, null), nd6.M0(2131745025, null), themeActivity.getMessagesController().h5(), true, true);
                return;
            } else {
                if (i == themeActivity.t0) {
                    xnbVar.f(nd6.M0(2131753636, "BlurInChat"), rha.f(), true);
                    return;
                }
                return;
            }
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((ie3) view).a();
                return;
            }
            if (i14 == 19) {
                w49 w49Var = (w49) view;
                if (i == themeActivity.I) {
                    w49Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    w49Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((s58) view).set(themeActivity.getUserConfig().f());
                return;
            }
            switch (i14) {
                case 10:
                    zq7 zq7Var = (zq7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            zq7Var.b(nd6.M0(2131748931, null), nd6.M0(2131748930, null), R.drawable.msg2_language, themeActivity.getMessagesController().T2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = brb.o != 0;
                        String A0 = z ? brb.A0() : nd6.M0(2131753744, "AutoNightThemeOff");
                        if (z) {
                            int i21 = brb.o;
                            A0 = te4.y(i21 == 1 ? nd6.M0(2131753748, "AutoNightScheduled") : i21 == 3 ? nd6.M0(2131753747, "AutoNightSystemDefault") : nd6.M0(2131753757, "AutoNightAdaptive"), " ", A0);
                        }
                        zq7Var.b(nd6.M0(2131753745, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
                        break;
                    }
                    break;
                case 11:
                    if (this.d) {
                        themeActivity.c.C1(themeActivity.b.getMeasuredWidth());
                        this.d = false;
                        break;
                    }
                    break;
                case 12:
                    u99 u99Var = (u99) view;
                    g0 g0Var = (g0) u99Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((v66) u99Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - hm.L(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        tnb tnbVar = (tnb) view;
        tnbVar.w = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            tnbVar.setSubtitle(null);
            int i22 = brb.q6;
            tnbVar.g(i22, i22);
            String M0 = nd6.M0(2131752499, null);
            i11 = themeActivity.changeUserColor;
            tnbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.z0) {
            tnbVar.setSubtitle(null);
            int i23 = brb.q6;
            tnbVar.g(i23, i23);
            tnbVar.o(R.drawable.msg_theme, nd6.M0(2131751214, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            tnbVar.setSubtitle(null);
            int i24 = brb.q6;
            tnbVar.g(i24, i24);
            tnbVar.o(R.drawable.msg_colors, nd6.M0(2131751645, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            tnbVar.g(brb.J5, brb.G6);
            tnbVar.o(R.drawable.msg2_animations, nd6.M0(2131748588, null), true);
            tnbVar.setSubtitle(nd6.M0(2131748587, null));
            tnbVar.w = (byte) 60;
            tnbVar.s = 64;
            tnbVar.x = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            tnbVar.g(brb.J5, brb.G6);
            tnbVar.o(R.drawable.msg2_sticker, nd6.M0(2131744482, null), true);
            tnbVar.setSubtitle(nd6.M0(2131744481, null));
            tnbVar.s = 64;
            tnbVar.w = (byte) 60;
            tnbVar.x = 20;
            return;
        }
        if (i == themeActivity.B0) {
            tnbVar.g(brb.J5, brb.G6);
            tnbVar.o(R.drawable.msg2_speech, nd6.M0(2131744926, null), false);
            tnbVar.setSubtitle(nd6.M0(2131744952, null));
            tnbVar.s = 64;
            tnbVar.w = (byte) 60;
            tnbVar.x = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, dub] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, java.lang.Object, qrb] */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        ?? dubVar;
        View view;
        int i2;
        qm5 qm5Var;
        int i3;
        int i4;
        wqb wqbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new rpb(context);
                break;
            case 2:
                view = new job(context);
                break;
            case 3:
                view = new kfa(context, (mk9) null);
                break;
            case 4:
                dubVar = new dub(context);
                dubVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                dubVar.a = textView;
                asb.X(textView, brb.G6, null);
                um8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((nd6.a0 ? 5 : 3) | 16);
                boolean z = nd6.a0;
                dubVar.addView(textView, dve.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                dubVar.b = imageView;
                asb.s(imageView, brb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                dubVar.addView(imageView, dve.d(19, 14.0f, (nd6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = dubVar;
                break;
            case 5:
                view = new fh5(context);
                break;
            case 6:
                view = new prb(this, context);
                break;
            case 7:
                view = new xnb(context);
                break;
            case 8:
                view = new trb(themeActivity, context);
                break;
            case 9:
                dubVar = new qrb(context, (byte) 0);
                dubVar.b = new tb2[2];
                dubVar.setOrientation(0);
                dubVar.setPadding(hm.L(21.0f), hm.L(10.0f), hm.L(21.0f), 0);
                int i5 = 0;
                while (true) {
                    tb2[] tb2VarArr = (tb2[]) dubVar.b;
                    if (i5 >= tb2VarArr.length) {
                        view = dubVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        tb2 tb2Var = new tb2(context, (byte) 0);
                        tb2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        tb2Var.e = textPaint;
                        tb2Var.setWillNotDraw(false);
                        tb2Var.c = z2;
                        tb2Var.setContentDescription(nd6.M0(z2 ? 2131752156 : 2131752157, null));
                        textPaint.setTextSize(hm.L(13.0f));
                        sb2 sb2Var = new sb2(tb2Var, context);
                        tb2Var.d = sb2Var;
                        sb2Var.setSize(hm.L(20.0f));
                        tb2Var.addView(sb2Var, dve.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = rha.l1;
                        sb2Var.a(!z2 ? z3 : !z3, false);
                        tb2VarArr[i5] = tb2Var;
                        dubVar.addView(((tb2[]) dubVar.b)[i5], dve.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((tb2[]) dubVar.b)[i5].setOnClickListener(new v6(r0, dubVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new zq7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                rrb rrbVar = new rrb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = rrbVar;
                rrbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new ja9(-1, hm.L(148.0f)));
                view = view2;
                break;
            case 12:
                final srb srbVar = new srb(context, wqbVar, b);
                srbVar.setFocusable(false);
                srbVar.setItemAnimator(null);
                srbVar.setLayoutAnimation(null);
                srbVar.setPadding(hm.L(11.0f), 0, hm.L(11.0f), 0);
                srbVar.setClipToPadding(false);
                v66 v66Var = new v66();
                v66Var.i1(0);
                srbVar.setLayoutManager(v66Var);
                final g0 g0Var = new g0(themeActivity, context);
                srbVar.setAdapter(g0Var);
                srbVar.setOnItemClickListener(new i99() { // from class: org.telegram.ui.e0
                    @Override // i99
                    public final void d(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        arb B0 = b2 == 1 ? brb.J : brb.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new stb(B0, false, 1, false, b2 == 1));
                        } else {
                            zqb zqbVar = (zqb) g0Var2.e.get(i6);
                            int i7 = B0.Z;
                            int i8 = zqbVar.a;
                            if (i7 != i8) {
                                brb.I1(B0, b2 == 1, i8, view3);
                                j04.q(B0, zqbVar.a);
                                brb.K1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new stb(B0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int L = hm.L(52.0f);
                        int i9 = left - L;
                        srb srbVar2 = srbVar;
                        if (i9 < 0) {
                            srbVar2.y0(i9, 0, null);
                        } else {
                            int i10 = right + L;
                            if (i10 > srbVar2.getMeasuredWidth()) {
                                srbVar2.y0(i10 - srbVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = srbVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = srbVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                srbVar.setOnItemLongClickListener((k99) new sz9(this, g0Var, (byte) 11));
                srbVar.setLayoutParams(new ja9(-1, hm.L(62.0f)));
                view = srbVar;
                break;
            case 13:
                view = new nrb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new tnb(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new ljb(context, i2);
                break;
            case 16:
                qm5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View d68Var = new d68(context, qm5Var, 0);
                d68Var.setImportantForAccessibility(4);
                view = d68Var;
                break;
            case 17:
                View ie3Var = new ie3(context, themeActivity, themeActivity.f);
                ie3Var.setFocusable(false);
                ie3Var.setLayoutParams(new ja9(-1, -2));
                view = ie3Var;
                break;
            case 19:
                view = new w49(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                os osVar = new os(context, null);
                osVar.f3 = new ArrayList();
                osVar.h3 = i3;
                osVar.setPadding(0, hm.L(12.0f), 0, hm.L(12.0f));
                osVar.setFocusable(false);
                osVar.setItemAnimator(null);
                osVar.setLayoutAnimation(null);
                v66 v66Var2 = new v66(0, false);
                osVar.g3 = v66Var2;
                osVar.setLayoutManager(v66Var2);
                osVar.setAdapter(new js(osVar, b));
                osVar.i(new ks(osVar, b));
                osVar.setOnItemClickListener(new is(osVar, themeActivity, context, b));
                osVar.B1();
                view = osVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new s58(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new e99(view);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        if (xa9Var.f == 4) {
            ((dub) xa9Var.a).setTypeChecked(xa9Var.b() == brb.o);
        }
    }
}
