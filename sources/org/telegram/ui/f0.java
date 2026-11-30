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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f0 extends k99 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // r99
    public final int b() {
        return this.e.L0;
    }

    @Override // r99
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

    @Override // r99
    public final void t(na9 na9Var, int i) {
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
        int i14 = na9Var.f;
        View view = na9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            gpb gpbVar = (gpb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (pqb.o == 0 || pqb.J == null) {
                    gpbVar.c(sc6.M0(2131753769, null), sc6.M0(2131753768, null), false, false);
                    return;
                } else {
                    gpbVar.c(sc6.M0(2131753769, null), pqb.A0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = pqb.r;
                int i16 = i15 / 60;
                gpbVar.c(sc6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = pqb.s;
                int i18 = i17 / 60;
                gpbVar.c(sc6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                gpbVar.c(sc6.M0(2131753766, "AutoNightUpdateLocation"), pqb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = ce7.e1().getInt("sortContactsBy", 0);
                gpbVar.c(sc6.M0(2131745011, "SortBy"), i19 == 0 ? sc6.M0(2131751557, "Default") : i19 == 1 ? sc6.M0(2131745007, "FirstName") : sc6.M0(2131745006, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                gpbVar.b(sc6.M0(2131749010, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = kha.o1;
                gpbVar.c(sc6.M0(2131751324, "DistanceUnits"), i20 == 0 ? sc6.M0(2131751323, "DistanceUnitsAutomatic") : i20 == 1 ? sc6.M0(2131751322, "DistanceUnitsKilometers") : sc6.M0(2131751321, "DistanceUnitsMiles"), themeActivity.Q0, themeActivity.F0 >= 0);
                themeActivity.Q0 = false;
                return;
            } else if (i == themeActivity.M) {
                gpbVar.c(sc6.M0(2131745519, null), ly9.a().a, themeActivity.R0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    gpbVar.c(sc6.M0(2131748185, null), sc6.M0(kha.r0 ? 2131748183 : 2131748184, null), themeActivity.P0, false);
                    themeActivity.P0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            xnb xnbVar = (xnb) view;
            xnbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                xnbVar.setText(sc6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (pqb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                xnbVar.setText(ThemeActivity.w0());
                return;
            }
            if (i == themeActivity.w0) {
                xnbVar.setText(sc6.M0(2131752178, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.I0) {
                xnbVar.setText(sc6.M0(2131748611, "LiteModeInfo"));
                return;
            } else {
                xnbVar.setFixedSize(12);
                xnbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            qtb qtbVar = (qtb) view;
            if (i == themeActivity.S) {
                qtbVar.a(sc6.M0(2131753778, "AutoNightDisabled"), pqb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                qtbVar.a(sc6.M0(2131753772, "AutoNightScheduled"), pqb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                qtbVar.a(sc6.M0(2131753781, "AutoNightAdaptive"), pqb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    qtbVar.a(sc6.M0(2131753771, "AutoNightSystemDefault"), pqb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            kg5 kg5Var = (kg5) view;
            if (i == themeActivity.X) {
                kg5Var.setText(sc6.M0(2131753773, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                kg5Var.setText(sc6.M0(2131753780, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                kg5Var.setText(sc6.M0(2131753774, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                kg5Var.setText(sc6.M0(2131745703, "SETTINGS"));
                return;
            }
            if (i == themeActivity.j0) {
                if (themeActivity.f == 3) {
                    kg5Var.setText(sc6.M0(2131752812, "BuildMyOwnTheme"));
                    return;
                } else {
                    kg5Var.setText(sc6.M0(2131751968, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                kg5Var.setText(sc6.M0(2131743836, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.m0) {
                kg5Var.setText(sc6.M0(2131752182, "ChatList"));
                return;
            }
            if (i == themeActivity.k0) {
                kg5Var.setText(sc6.M0(2131752813, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.u0) {
                kg5Var.setText(sc6.M0(2131752179, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.x0) {
                kg5Var.setText(sc6.M0(2131745371, "SelectTheme"));
                return;
            }
            if (i == themeActivity.J0) {
                kg5Var.setText(sc6.M0(2131754225, null));
                return;
            } else if (i == themeActivity.H0) {
                kg5Var.setText(sc6.M0(2131747484, "OtherSettings"));
                return;
            } else {
                if (i == themeActivity.G0) {
                    kg5Var.setText(sc6.M0(2131748406, "MediaAndSoundSettings"));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((dz0) view).setProgress(pqb.q);
            return;
        }
        if (i14 == 7) {
            lnb lnbVar = (lnb) view;
            if (i == themeActivity.Y) {
                lnbVar.f(sc6.M0(2131753776, "AutoNightLocation"), pqb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                lnbVar.f(sc6.M0(2131751114, "EnableAnimations"), ce7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                lnbVar.f(sc6.M0(2131745352, "SendByEnter"), ce7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                lnbVar.g(sc6.M0(2131746144, "RaiseToSpeak"), sc6.M0(2131746143, "RaiseToSpeakInfo"), kha.o0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                lnbVar.g(sc6.M0(2131746146, "RaiseToListen"), sc6.M0(2131746145, "RaiseToListenInfo"), kha.p0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                lnbVar.g(sc6.M0(2131747972, "NextMediaTap"), sc6.M0(2131747971, "NextMediaTapInfo"), kha.q0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                lnbVar.g(sc6.M0(2131747150, null), sc6.M0(2131747149, "PauseMusicOnRecordInfo"), kha.B0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                lnbVar.f(sc6.M0(2131747151, null), kha.C0, true);
                return;
            }
            if (i == themeActivity.E) {
                lnbVar.g(sc6.M0(2131751395, "DirectShare"), sc6.M0(2131751394, "DirectShareInfo"), kha.u0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                lnbVar.g(sc6.M0(2131745050, null), sc6.M0(2131745049, null), themeActivity.getMessagesController().g5(), true, true);
                return;
            } else {
                if (i == themeActivity.t0) {
                    lnbVar.f(sc6.M0(2131753660, "BlurInChat"), kha.f(), true);
                    return;
                }
                return;
            }
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((jd3) view).a();
                return;
            }
            if (i14 == 19) {
                p49 p49Var = (p49) view;
                if (i == themeActivity.I) {
                    p49Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    p49Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((j58) view).set(themeActivity.getUserConfig().f());
                return;
            }
            switch (i14) {
                case 10:
                    pq7 pq7Var = (pq7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            pq7Var.b(sc6.M0(2131748955, null), sc6.M0(2131748954, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = pqb.o != 0;
                        String A0 = z ? pqb.A0() : sc6.M0(2131753768, "AutoNightThemeOff");
                        if (z) {
                            int i21 = pqb.o;
                            A0 = me4.y(i21 == 1 ? sc6.M0(2131753772, "AutoNightScheduled") : i21 == 3 ? sc6.M0(2131753771, "AutoNightSystemDefault") : sc6.M0(2131753781, "AutoNightAdaptive"), " ", A0);
                        }
                        pq7Var.b(sc6.M0(2131753769, "AutoNightTheme"), A0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    l99 l99Var = (l99) view;
                    g0 g0Var = (g0) l99Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((a66) l99Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - gl.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        hnb hnbVar = (hnb) view;
        hnbVar.w = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            hnbVar.setSubtitle(null);
            int i22 = pqb.q6;
            hnbVar.g(i22, i22);
            String M0 = sc6.M0(2131752523, null);
            i11 = themeActivity.changeUserColor;
            hnbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.z0) {
            hnbVar.setSubtitle(null);
            int i23 = pqb.q6;
            hnbVar.g(i23, i23);
            hnbVar.o(R.drawable.msg_theme, sc6.M0(2131751238, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            hnbVar.setSubtitle(null);
            int i24 = pqb.q6;
            hnbVar.g(i24, i24);
            hnbVar.o(R.drawable.msg_colors, sc6.M0(2131751669, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            hnbVar.g(pqb.J5, pqb.G6);
            hnbVar.o(R.drawable.msg2_animations, sc6.M0(2131748612, null), true);
            hnbVar.setSubtitle(sc6.M0(2131748611, null));
            hnbVar.w = (byte) 60;
            hnbVar.s = 64;
            hnbVar.x = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            hnbVar.g(pqb.J5, pqb.G6);
            hnbVar.o(R.drawable.msg2_sticker, sc6.M0(2131744506, null), true);
            hnbVar.setSubtitle(sc6.M0(2131744505, null));
            hnbVar.s = 64;
            hnbVar.w = (byte) 60;
            hnbVar.x = 20;
            return;
        }
        if (i == themeActivity.B0) {
            hnbVar.g(pqb.J5, pqb.G6);
            hnbVar.o(R.drawable.msg2_speech, sc6.M0(2131744950, null), false);
            hnbVar.setSubtitle(sc6.M0(2131744976, null));
            hnbVar.s = 64;
            hnbVar.w = (byte) 60;
            hnbVar.x = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, qtb] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, drb, java.lang.Object] */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        ?? qtbVar;
        View view;
        int i2;
        vl5 vl5Var;
        int i3;
        int i4;
        kqb kqbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new gpb(context);
                break;
            case 2:
                view = new xnb(context);
                break;
            case 3:
                view = new efa(context, (ck9) null);
                break;
            case 4:
                qtbVar = new qtb(context);
                qtbVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                qtbVar.a = textView;
                nrb.X(textView, pqb.G6, null);
                km8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((sc6.a0 ? 5 : 3) | 16);
                boolean z = sc6.a0;
                qtbVar.addView(textView, que.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                qtbVar.b = imageView;
                nrb.s(imageView, pqb.Di, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                qtbVar.addView(imageView, que.d(19, 14.0f, (sc6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = qtbVar;
                break;
            case 5:
                view = new kg5(context);
                break;
            case 6:
                view = new crb(this, context);
                break;
            case 7:
                view = new lnb(context);
                break;
            case 8:
                view = new grb(themeActivity, context);
                break;
            case 9:
                qtbVar = new drb(context, (byte) 0);
                qtbVar.b = new wa2[2];
                qtbVar.setOrientation(0);
                qtbVar.setPadding(gl.M(21.0f), gl.M(10.0f), gl.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    wa2[] wa2VarArr = (wa2[]) qtbVar.b;
                    if (i5 >= wa2VarArr.length) {
                        view = qtbVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        wa2 wa2Var = new wa2(context, (byte) 0);
                        wa2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        wa2Var.e = textPaint;
                        wa2Var.setWillNotDraw(false);
                        wa2Var.c = z2;
                        wa2Var.setContentDescription(sc6.M0(z2 ? 2131752180 : 2131752181, null));
                        textPaint.setTextSize(gl.M(13.0f));
                        va2 va2Var = new va2(wa2Var, context);
                        wa2Var.d = va2Var;
                        va2Var.setSize(gl.M(20.0f));
                        wa2Var.addView(va2Var, que.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = kha.l1;
                        va2Var.a(!z2 ? z3 : !z3, false);
                        wa2VarArr[i5] = wa2Var;
                        qtbVar.addView(((wa2[]) qtbVar.b)[i5], que.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((wa2[]) qtbVar.b)[i5].setOnClickListener(new v6(r0, qtbVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new pq7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                erb erbVar = new erb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = erbVar;
                erbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new z99(-1, gl.M(148.0f)));
                view = view2;
                break;
            case 12:
                final frb frbVar = new frb(context, kqbVar, b);
                frbVar.setFocusable(false);
                frbVar.setItemAnimator(null);
                frbVar.setLayoutAnimation(null);
                frbVar.setPadding(gl.M(11.0f), 0, gl.M(11.0f), 0);
                frbVar.setClipToPadding(false);
                a66 a66Var = new a66();
                a66Var.i1(0);
                frbVar.setLayoutManager(a66Var);
                final g0 g0Var = new g0(themeActivity, context);
                frbVar.setAdapter(g0Var);
                frbVar.setOnItemClickListener(new z89() { // from class: org.telegram.ui.e0
                    @Override // z89
                    public final void e(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        oqb B0 = b2 == 1 ? pqb.J : pqb.B0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new ftb(B0, false, 1, false, b2 == 1));
                        } else {
                            nqb nqbVar = (nqb) g0Var2.e.get(i6);
                            int i7 = B0.Z;
                            int i8 = nqbVar.a;
                            if (i7 != i8) {
                                pqb.I1(B0, b2 == 1, i8, view3);
                                nz3.q(B0, nqbVar.a);
                                pqb.K1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new ftb(B0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = gl.M(52.0f);
                        int i9 = left - M;
                        frb frbVar2 = frbVar;
                        if (i9 < 0) {
                            frbVar2.z0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > frbVar2.getMeasuredWidth()) {
                                frbVar2.z0(i10 - frbVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = frbVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = frbVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                frbVar.setOnItemLongClickListener((b99) new kz9(this, g0Var, (byte) 11));
                frbVar.setLayoutParams(new z99(-1, gl.M(62.0f)));
                view = frbVar;
                break;
            case 13:
                view = new arb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new hnb(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new bjb(context, i2);
                break;
            case 16:
                vl5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View u58Var = new u58(context, vl5Var, 0);
                u58Var.setImportantForAccessibility(4);
                view = u58Var;
                break;
            case 17:
                View jd3Var = new jd3(context, themeActivity, themeActivity.f);
                jd3Var.setFocusable(false);
                jd3Var.setLayoutParams(new z99(-1, -2));
                view = jd3Var;
                break;
            case 19:
                view = new p49(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                or orVar = new or(context, null);
                orVar.f3 = new ArrayList();
                orVar.h3 = i3;
                orVar.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
                orVar.setFocusable(false);
                orVar.setItemAnimator(null);
                orVar.setLayoutAnimation(null);
                a66 a66Var2 = new a66(0, false);
                orVar.g3 = a66Var2;
                orVar.setLayoutManager(a66Var2);
                orVar.setAdapter(new jr(orVar, b));
                orVar.i(new kr(orVar, b));
                orVar.setOnItemClickListener(new ir(orVar, themeActivity, context, b));
                orVar.C1();
                view = orVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new j58(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new v89(view);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        if (na9Var.f == 4) {
            ((qtb) na9Var.a).setTypeChecked(na9Var.b() == pqb.o);
        }
    }
}
