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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class f0 extends no9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // to9
    public final int b() {
        return this.e.R0;
    }

    @Override // to9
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

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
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
        int i14 = pp9Var.f;
        View view = pp9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            fqd fqdVar = (fqd) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (ord.o == 0 || ord.J == null) {
                    fqdVar.c(qo6.M0(2131753738, null), qo6.M0(2131753737, null), false, false);
                    return;
                } else {
                    fqdVar.c(qo6.M0(2131753738, null), ord.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.e0) {
                int i15 = ord.r;
                int i16 = i15 / 60;
                fqdVar.c(qo6.M0(2131753746, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.f0) {
                int i17 = ord.s;
                int i18 = i17 / 60;
                fqdVar.c(qo6.M0(2131753736, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.c0) {
                fqdVar.c(qo6.M0(2131753735, "AutoNightUpdateLocation"), ord.w, false, false);
                return;
            }
            if (i == themeActivity.U) {
                int i19 = kq7.g1().getInt("sortContactsBy", 0);
                fqdVar.c(qo6.M0(2131744818, "SortBy"), i19 == 0 ? qo6.M0(2131751523, "Default") : i19 == 1 ? qo6.M0(2131744814, "FirstName") : qo6.M0(2131744813, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.T) {
                fqdVar.b(qo6.M0(2131748906, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.O) {
                int i20 = pxa.o1;
                fqdVar.c(qo6.M0(2131751290, "DistanceUnits"), i20 == 0 ? qo6.M0(2131751289, "DistanceUnitsAutomatic") : i20 == 1 ? qo6.M0(2131751288, "DistanceUnitsKilometers") : qo6.M0(2131751287, "DistanceUnitsMiles"), themeActivity.W0, themeActivity.L0 >= 0);
                themeActivity.W0 = false;
                return;
            } else if (i == themeActivity.P) {
                fqdVar.c(qo6.M0(2131745361, null), zda.a().a, themeActivity.X0, false);
                return;
            } else {
                if (i == themeActivity.Q) {
                    fqdVar.c(qo6.M0(2131748073, null), qo6.M0(pxa.p0 ? 2131748071 : 2131748072, null), themeActivity.V0, false);
                    themeActivity.V0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            xod xodVar = (xod) view;
            xodVar.setFixedSize(0);
            if (i == themeActivity.j0) {
                xodVar.setText(qo6.a0("AutoNightBrightnessInfo", null, 2131753748, Integer.valueOf((int) (ord.q * 100.0f))));
                return;
            }
            if (i == themeActivity.d0) {
                xodVar.setText(ThemeActivity.F0());
                return;
            }
            if (i == themeActivity.C0) {
                xodVar.setText(qo6.M0(2131752145, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.O0) {
                xodVar.setText(qo6.M0(2131748504, "LiteModeInfo"));
                return;
            } else {
                xodVar.setFixedSize(12);
                xodVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            xud xudVar = (xud) view;
            if (i == themeActivity.V) {
                xudVar.a(qo6.M0(2131753747, "AutoNightDisabled"), ord.o == 0, true);
                return;
            }
            if (i == themeActivity.W) {
                xudVar.a(qo6.M0(2131753741, "AutoNightScheduled"), ord.o == 1, true);
                return;
            } else if (i == themeActivity.X) {
                xudVar.a(qo6.M0(2131753750, "AutoNightAdaptive"), ord.o == 2, themeActivity.Y != -1);
                return;
            } else {
                if (i == themeActivity.Y) {
                    xudVar.a(qo6.M0(2131753740, "AutoNightSystemDefault"), ord.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            or5 or5Var = (or5) view;
            if (i == themeActivity.a0) {
                or5Var.setText(qo6.M0(2131753742, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.h0) {
                or5Var.setText(qo6.M0(2131753749, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.k0) {
                or5Var.setText(qo6.M0(2131753743, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                or5Var.setText(qo6.M0(2131745545, "SETTINGS"));
                return;
            }
            if (i == themeActivity.q0) {
                if (themeActivity.f == 3) {
                    or5Var.setText(qo6.M0(2131752782, "BuildMyOwnTheme"));
                    return;
                } else {
                    or5Var.setText(qo6.M0(2131751934, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                or5Var.setText(qo6.M0(2131743640, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.t0) {
                or5Var.setText(qo6.M0(2131752149, "ChatList"));
                return;
            }
            if (i == themeActivity.r0) {
                or5Var.setText(qo6.M0(2131752783, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.A0) {
                or5Var.setText(qo6.M0(2131752146, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.D0) {
                or5Var.setText(qo6.M0(2131745207, "SelectTheme"));
                return;
            }
            if (i == themeActivity.P0) {
                or5Var.setText(qo6.M0(2131754193, null));
                return;
            }
            if (i == themeActivity.N0) {
                or5Var.setText(qo6.M0(2131747330, "OtherSettings"));
                return;
            } else if (i == themeActivity.M0) {
                or5Var.setText(qo6.M0(2131748299, "MediaAndSoundSettings"));
                return;
            } else {
                if (i == themeActivity.m0) {
                    or5Var.setText(qo6.M0(2131748110, null));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((v11) view).setProgress(ord.q);
            return;
        }
        if (i14 == 7) {
            lod lodVar = (lod) view;
            if (i == themeActivity.b0) {
                lodVar.f(qo6.M0(2131753745, "AutoNightLocation"), ord.p, true);
                return;
            }
            if (i == themeActivity.R) {
                lodVar.f(qo6.M0(2131751080, "EnableAnimations"), kq7.g1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.K) {
                lodVar.f(qo6.M0(2131745188, "SendByEnter"), kq7.g1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.I) {
                lodVar.g(qo6.M0(2131745989, "RaiseToSpeak"), qo6.M0(2131745988, "RaiseToSpeakInfo"), pxa.m0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                lodVar.g(qo6.M0(2131745991, "RaiseToListen"), qo6.M0(2131745990, "RaiseToListenInfo"), pxa.n0, true, true);
                return;
            }
            if (i == themeActivity.J) {
                lodVar.g(qo6.M0(2131747818, "NextMediaTap"), qo6.M0(2131747817, "NextMediaTapInfo"), pxa.o0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                lodVar.g(qo6.M0(2131746996, null), qo6.M0(2131746995, "PauseMusicOnRecordInfo"), pxa.z0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                lodVar.f(qo6.M0(2131746997, null), pxa.A0, true);
                return;
            }
            if (i == themeActivity.H) {
                lodVar.g(qo6.M0(2131751361, "DirectShare"), qo6.M0(2131751360, "DirectShareInfo"), pxa.s0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                lodVar.g(qo6.M0(2131744886, null), qo6.M0(2131744885, null), themeActivity.getMessagesController().n5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((pi3) view).a();
                return;
            }
            if (i14 == 19) {
                wj9 wj9Var = (wj9) view;
                if (i == themeActivity.L) {
                    wj9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    wj9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((ck8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            if (i14 == 23) {
                ((fsd) view).d(qo6.M0(themeActivity.p0 == 1 ? 2131748106 : 2131748108, null), false);
                return;
            }
            switch (i14) {
                case 10:
                    p48 p48Var = (p48) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            p48Var.b(qo6.M0(2131748851, null), qo6.M0(2131748850, null), R.drawable.msg2_language, themeActivity.getMessagesController().W2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = ord.o != 0;
                        String A0 = z ? ord.A0() : qo6.M0(2131753737, "AutoNightThemeOff");
                        if (z) {
                            int i21 = ord.o;
                            A0 = qz6.n(i21 == 1 ? qo6.M0(2131753741, "AutoNightScheduled") : i21 == 3 ? qo6.M0(2131753740, "AutoNightSystemDefault") : qo6.M0(2131753750, "AutoNightAdaptive"), " ", A0);
                        }
                        p48Var.b(qo6.M0(2131753738, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    oo9 oo9Var = (oo9) view;
                    g0 g0Var = (g0) oo9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((xh6) oo9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - an.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        hod hodVar = (hod) view;
        hodVar.x = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            hodVar.setSubtitle(null);
            int i22 = ord.k6;
            hodVar.g(i22, i22);
            String M0 = qo6.M0(2131752493, null);
            i11 = themeActivity.changeUserColor;
            hodVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.F0) {
            hodVar.setSubtitle(null);
            int i23 = ord.k6;
            hodVar.g(i23, i23);
            hodVar.o(R.drawable.msg_theme, qo6.M0(2131751204, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            hodVar.setSubtitle(null);
            int i24 = ord.k6;
            hodVar.g(i24, i24);
            hodVar.o(R.drawable.msg_colors, qo6.M0(2131751635, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            hodVar.g(ord.D5, ord.A6);
            hodVar.o(R.drawable.msg2_animations, qo6.M0(2131748505, null), true);
            hodVar.setSubtitle(qo6.M0(2131748504, null));
            hodVar.x = (byte) 60;
            hodVar.s = 64;
            hodVar.y = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            hodVar.g(ord.D5, ord.A6);
            hodVar.o(R.drawable.msg2_sticker, qo6.M0(2131744310, null), true);
            hodVar.setSubtitle(qo6.M0(2131744309, null));
            hodVar.s = 64;
            hodVar.x = (byte) 60;
            hodVar.y = 20;
            return;
        }
        if (i == themeActivity.H0) {
            hodVar.g(ord.D5, ord.A6);
            hodVar.o(R.drawable.msg2_speech, qo6.M0(2131744757, null), false);
            hodVar.setSubtitle(qo6.M0(2131744783, null));
            hodVar.s = 64;
            hodVar.x = (byte) 60;
            hodVar.y = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, xud] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, csd, java.lang.Object] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        ?? xudVar;
        View view;
        int i2;
        yw5 yw5Var;
        int i3;
        int i4;
        byte b = 16;
        krd krdVar = null;
        byte b2 = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new fqd(context);
                break;
            case 2:
                view = new xod(context);
                break;
            case 3:
                view = new iva(context, (de9) null);
                break;
            case 4:
                xudVar = new xud(context);
                xudVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                xudVar.a = textView;
                qsd.X(textView, ord.A6, null);
                g19.x(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((qo6.a0 ? 5 : 3) | 16);
                boolean z = qo6.a0;
                xudVar.addView(textView, tzg.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                xudVar.b = imageView;
                qsd.s(imageView, ord.vi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                xudVar.addView(imageView, tzg.d(19, 14.0f, (qo6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = xudVar;
                break;
            case 5:
                view = new or5(context);
                break;
            case 6:
                view = new bsd(this, context);
                break;
            case 7:
                view = new lod(context);
                break;
            case 8:
                view = new jsd(themeActivity, context);
                break;
            case 9:
                xudVar = new csd(context, (byte) 0);
                xudVar.b = new ne2[2];
                xudVar.setOrientation(0);
                xudVar.setPadding(an.M(21.0f), an.M(10.0f), an.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    ne2[] ne2VarArr = (ne2[]) xudVar.b;
                    if (i5 >= ne2VarArr.length) {
                        view = xudVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        ne2 ne2Var = new ne2(context, (byte) 0);
                        ne2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        ne2Var.e = textPaint;
                        ne2Var.setWillNotDraw(false);
                        ne2Var.c = z2;
                        ne2Var.setContentDescription(qo6.M0(z2 ? 2131752147 : 2131752148, null));
                        textPaint.setTextSize(an.M(13.0f));
                        me2 me2Var = new me2(ne2Var, context);
                        ne2Var.d = me2Var;
                        me2Var.setSize(an.M(20.0f));
                        ne2Var.addView(me2Var, tzg.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = pxa.l1;
                        me2Var.a(!z2 ? z3 : !z3, false);
                        ne2VarArr[i5] = ne2Var;
                        xudVar.addView(((ne2[]) xudVar.b)[i5], tzg.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((ne2[]) xudVar.b)[i5].setOnClickListener(new x6(r0, xudVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new p48(21, 60, null, this.c, true);
                break;
            case 11:
                this.d = true;
                dsd dsdVar = new dsd(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = dsdVar;
                dsdVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new bp9(-1, an.M(148.0f)));
                view = view2;
                break;
            case 12:
                final esd esdVar = new esd(context, krdVar, b2);
                esdVar.setFocusable(false);
                esdVar.setItemAnimator(null);
                esdVar.setLayoutAnimation(null);
                esdVar.setPadding(an.M(11.0f), 0, an.M(11.0f), 0);
                esdVar.setClipToPadding(false);
                xh6 xh6Var = new xh6();
                xh6Var.i1(0);
                esdVar.setLayoutManager(xh6Var);
                final g0 g0Var = new g0(themeActivity, context);
                esdVar.setAdapter(g0Var);
                esdVar.setOnItemClickListener(new co9() { // from class: org.telegram.ui.e0
                    @Override // co9
                    public final void e(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b3 = themeActivity2.f;
                        nrd B0 = b3 == 1 ? ord.J : ord.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new jud(B0, false, 1, false, b3 == 1));
                        } else {
                            mrd mrdVar = (mrd) g0Var2.e.get(i6);
                            int i7 = B0.c0;
                            int i8 = mrdVar.a;
                            if (i7 != i8) {
                                ord.K1(B0, b3 == 1, i8, view3);
                                b64.r(B0, mrdVar.a);
                                ord.M1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new jud(B0, false, 1, i8 >= 100, b3 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = an.M(52.0f);
                        int i9 = left - M;
                        esd esdVar2 = esdVar;
                        if (i9 < 0) {
                            esdVar2.C0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > esdVar2.getMeasuredWidth()) {
                                esdVar2.C0(i10 - esdVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = esdVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = esdVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                esdVar.setOnItemLongClickListener((eo9) new m6a(this, g0Var, b));
                esdVar.setLayoutParams(new bp9(-1, an.M(62.0f)));
                view = esdVar;
                break;
            case 13:
                view = new zrd(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new hod(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new o0c(context, i2);
                break;
            case 16:
                yw5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View mk8Var = new mk8(context, yw5Var, 0);
                mk8Var.setImportantForAccessibility(4);
                view = mk8Var;
                break;
            case 17:
                View pi3Var = new pi3(context, themeActivity, themeActivity.f);
                pi3Var.setFocusable(false);
                pi3Var.setLayoutParams(new bp9(-1, -2));
                view = pi3Var;
                break;
            case 19:
                view = new wj9(context, false);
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
                xh6 xh6Var2 = new xh6(0, false);
                otVar.j3 = xh6Var2;
                otVar.setLayoutManager(xh6Var2);
                otVar.setAdapter(new jt(otVar, b2));
                otVar.i(new kt(otVar, b2));
                otVar.setOnItemClickListener(new ht(otVar, themeActivity, context, b2));
                otVar.I1();
                view = otVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new ck8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
            case 22:
                ik7 ik7Var = new ik7(context);
                ik7Var.setDelegate(new m6a((Object) this, (Object) ik7Var, (byte) 15));
                view = ik7Var;
                break;
            case 23:
                fsd fsdVar = new fsd(context);
                fsdVar.H = -1;
                fsdVar.I = 1.0f;
                view = fsdVar;
                break;
        }
        return new yn9(view);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        if (pp9Var.f == 4) {
            ((xud) pp9Var.a).setTypeChecked(pp9Var.b() == ord.o);
        }
    }
}
