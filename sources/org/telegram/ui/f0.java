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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f0 extends gf9 {
    public final Context c;
    public boolean d = true;
    public final /* synthetic */ ThemeActivity e;

    public f0(ThemeActivity themeActivity, Context context) {
        this.e = themeActivity;
        this.c = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 0 || i == 1 || i == 4 || i == 7 || i == 10 || i == 11 || i == 12 || i == 14 || i == 18 || i == 20 || i == 21;
    }

    @Override // mf9
    public final int b() {
        return this.e.K0;
    }

    @Override // mf9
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

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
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
        int i14 = ig9Var.f;
        View view = ig9Var.a;
        ThemeActivity themeActivity = this.e;
        if (i14 == 1) {
            evb evbVar = (evb) view;
            i2 = themeActivity.nightThemeRow;
            if (i == i2) {
                if (nwb.o == 0 || nwb.J == null) {
                    evbVar.c(kh6.M0(2131753769, null), kh6.M0(2131753768, null), false, false);
                    return;
                } else {
                    evbVar.c(kh6.M0(2131753769, null), nwb.B0(), false, false);
                    return;
                }
            }
            if (i == themeActivity.b0) {
                int i15 = nwb.r;
                int i16 = i15 / 60;
                evbVar.c(kh6.M0(2131753777, "AutoNightFrom"), String.format("%02d:%02d", Integer.valueOf(i16), Integer.valueOf(i15 - (i16 * 60))), false, true);
                return;
            }
            if (i == themeActivity.c0) {
                int i17 = nwb.s;
                int i18 = i17 / 60;
                evbVar.c(kh6.M0(2131753767, "AutoNightTo"), String.format("%02d:%02d", Integer.valueOf(i18), Integer.valueOf(i17 - (i18 * 60))), false, false);
                return;
            }
            if (i == themeActivity.Z) {
                evbVar.c(kh6.M0(2131753766, "AutoNightUpdateLocation"), nwb.w, false, false);
                return;
            }
            if (i == themeActivity.R) {
                int i19 = xi7.e1().getInt("sortContactsBy", 0);
                evbVar.c(kh6.M0(2131744955, "SortBy"), i19 == 0 ? kh6.M0(2131751558, "Default") : i19 == 1 ? kh6.M0(2131744951, "FirstName") : kh6.M0(2131744950, "LastName"), false, true);
                return;
            }
            if (i == themeActivity.Q) {
                evbVar.b(kh6.M0(2131749002, "ImportContacts"), true);
                return;
            }
            if (i == themeActivity.L) {
                int i20 = bna.n1;
                evbVar.c(kh6.M0(2131751325, "DistanceUnits"), i20 == 0 ? kh6.M0(2131751324, "DistanceUnitsAutomatic") : i20 == 1 ? kh6.M0(2131751323, "DistanceUnitsKilometers") : kh6.M0(2131751322, "DistanceUnitsMiles"), themeActivity.P0, themeActivity.E0 >= 0);
                themeActivity.P0 = false;
                return;
            } else if (i == themeActivity.M) {
                evbVar.c(kh6.M0(2131745463, null), z3a.a().a, themeActivity.Q0, false);
                return;
            } else {
                if (i == themeActivity.N) {
                    evbVar.c(kh6.M0(2131748174, null), kh6.M0(bna.q0 ? 2131748172 : 2131748173, null), themeActivity.O0, false);
                    themeActivity.O0 = false;
                    return;
                }
                return;
            }
        }
        if (i14 == 2) {
            wtb wtbVar = (wtb) view;
            wtbVar.setFixedSize(0);
            if (i == themeActivity.g0) {
                wtbVar.setText(kh6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (nwb.q * 100.0f))));
                return;
            }
            if (i == themeActivity.a0) {
                wtbVar.setText(ThemeActivity.x0());
                return;
            }
            if (i == themeActivity.v0) {
                wtbVar.setText(kh6.M0(2131752179, "ChatListSwipeGestureInfo"));
                return;
            } else if (i == themeActivity.H0) {
                wtbVar.setText(kh6.M0(2131748600, "LiteModeInfo"));
                return;
            } else {
                wtbVar.setFixedSize(12);
                wtbVar.setText("");
                return;
            }
        }
        if (i14 == 4) {
            pzb pzbVar = (pzb) view;
            if (i == themeActivity.S) {
                pzbVar.a(kh6.M0(2131753778, "AutoNightDisabled"), nwb.o == 0, true);
                return;
            }
            if (i == themeActivity.T) {
                pzbVar.a(kh6.M0(2131753772, "AutoNightScheduled"), nwb.o == 1, true);
                return;
            } else if (i == themeActivity.U) {
                pzbVar.a(kh6.M0(2131753781, "AutoNightAdaptive"), nwb.o == 2, themeActivity.V != -1);
                return;
            } else {
                if (i == themeActivity.V) {
                    pzbVar.a(kh6.M0(2131753771, "AutoNightSystemDefault"), nwb.o == 3, false);
                    return;
                }
                return;
            }
        }
        if (i14 == 5) {
            zk5 zk5Var = (zk5) view;
            if (i == themeActivity.X) {
                zk5Var.setText(kh6.M0(2131753773, "AutoNightSchedule"));
                return;
            }
            if (i == themeActivity.e0) {
                zk5Var.setText(kh6.M0(2131753780, "AutoNightBrightness"));
                return;
            }
            if (i == themeActivity.h0) {
                zk5Var.setText(kh6.M0(2131753774, "AutoNightPreferred"));
                return;
            }
            if (i == themeActivity.y) {
                zk5Var.setText(kh6.M0(2131745647, "SETTINGS"));
                return;
            }
            if (i == themeActivity.j0) {
                if (themeActivity.f == 3) {
                    zk5Var.setText(kh6.M0(2131752813, "BuildMyOwnTheme"));
                    return;
                } else {
                    zk5Var.setText(kh6.M0(2131751969, "ColorTheme"));
                    return;
                }
            }
            if (i == themeActivity.x) {
                zk5Var.setText(kh6.M0(2131743777, "TextSizeHeader"));
                return;
            }
            if (i == themeActivity.m0) {
                zk5Var.setText(kh6.M0(2131752183, "ChatList"));
                return;
            }
            if (i == themeActivity.k0) {
                zk5Var.setText(kh6.M0(2131752814, "BubbleRadius"));
                return;
            }
            if (i == themeActivity.t0) {
                zk5Var.setText(kh6.M0(2131752180, "ChatListSwipeGesture"));
                return;
            }
            if (i == themeActivity.w0) {
                zk5Var.setText(kh6.M0(2131745315, "SelectTheme"));
                return;
            }
            if (i == themeActivity.I0) {
                zk5Var.setText(kh6.M0(2131754225, null));
                return;
            } else if (i == themeActivity.G0) {
                zk5Var.setText(kh6.M0(2131747431, "OtherSettings"));
                return;
            } else {
                if (i == themeActivity.F0) {
                    zk5Var.setText(kh6.M0(2131748395, "MediaAndSoundSettings"));
                    return;
                }
                return;
            }
        }
        if (i14 == 6) {
            ((l01) view).setProgress(nwb.q);
            return;
        }
        if (i14 == 7) {
            ktb ktbVar = (ktb) view;
            if (i == themeActivity.Y) {
                ktbVar.f(kh6.M0(2131753776, "AutoNightLocation"), nwb.p, true);
                return;
            }
            if (i == themeActivity.O) {
                ktbVar.f(kh6.M0(2131751115, "EnableAnimations"), xi7.e1().getBoolean("view_animations", true), true);
                return;
            }
            if (i == themeActivity.H) {
                ktbVar.f(kh6.M0(2131745296, "SendByEnter"), xi7.e1().getBoolean("send_by_enter", false), true);
                return;
            }
            if (i == themeActivity.F) {
                ktbVar.g(kh6.M0(2131746091, "RaiseToSpeak"), kh6.M0(2131746090, "RaiseToSpeakInfo"), bna.n0, true, true);
                return;
            }
            i3 = themeActivity.raiseToListenRow;
            if (i == i3) {
                ktbVar.g(kh6.M0(2131746093, "RaiseToListen"), kh6.M0(2131746092, "RaiseToListenInfo"), bna.o0, true, true);
                return;
            }
            if (i == themeActivity.G) {
                ktbVar.g(kh6.M0(2131747919, "NextMediaTap"), kh6.M0(2131747918, "NextMediaTapInfo"), bna.p0, true, true);
                return;
            }
            i4 = themeActivity.pauseOnRecordRow;
            if (i == i4) {
                ktbVar.g(kh6.M0(2131747097, null), kh6.M0(2131747096, "PauseMusicOnRecordInfo"), bna.A0, true, true);
                return;
            }
            i5 = themeActivity.pauseOnMediaRow;
            if (i == i5) {
                ktbVar.f(kh6.M0(2131747098, null), bna.B0, true);
                return;
            }
            if (i == themeActivity.E) {
                ktbVar.g(kh6.M0(2131751396, "DirectShare"), kh6.M0(2131751395, "DirectShareInfo"), bna.t0, false, true);
                return;
            }
            i6 = themeActivity.sensitiveContentRow;
            if (i == i6) {
                ktbVar.g(kh6.M0(2131744994, null), kh6.M0(2131744993, null), themeActivity.getMessagesController().h5(), true, true);
                return;
            }
            return;
        }
        if (i14 != 14) {
            if (i14 == 17) {
                ((kf3) view).a();
                return;
            }
            if (i14 == 19) {
                oa9 oa9Var = (oa9) view;
                if (i == themeActivity.I) {
                    oa9Var.b("save media only from peer chats", "", true, false);
                    return;
                } else {
                    oa9Var.b("save media from all chats", "", true, false);
                    return;
                }
            }
            if (i14 == 21) {
                ((eb8) view).set(themeActivity.getUserConfig().f());
                return;
            }
            switch (i14) {
                case 10:
                    ow7 ow7Var = (ow7) view;
                    i12 = themeActivity.nightThemeRow;
                    if (i != i12) {
                        i13 = themeActivity.browserRow;
                        if (i == i13) {
                            ow7Var.b(kh6.M0(2131748947, null), kh6.M0(2131748946, null), R.drawable.msg2_language, themeActivity.getMessagesController().S2(), 0, false, true, false);
                            break;
                        }
                    } else {
                        boolean z = nwb.o != 0;
                        String B0 = z ? nwb.B0() : kh6.M0(2131753768, "AutoNightThemeOff");
                        if (z) {
                            int i21 = nwb.o;
                            B0 = bh4.y(i21 == 1 ? kh6.M0(2131753772, "AutoNightScheduled") : i21 == 3 ? kh6.M0(2131753771, "AutoNightSystemDefault") : kh6.M0(2131753781, "AutoNightAdaptive"), " ", B0);
                        }
                        ow7Var.b(kh6.M0(2131753769, "AutoNightTheme"), B0, R.drawable.menu_night_mode_24, z, 0, false, true, false);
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
                    hf9 hf9Var = (hf9) view;
                    g0 g0Var = (g0) hf9Var.getAdapter();
                    g0Var.f();
                    int indexOf = g0Var.e.indexOf(g0Var.d.i(false));
                    if (indexOf == -1) {
                        indexOf = g0Var.b() - 1;
                    }
                    if (indexOf != -1) {
                        ((ra6) hf9Var.getLayoutManager()).g1(indexOf, (themeActivity.b.getMeasuredWidth() / 2) - bm.M(42.0f));
                        break;
                    }
                    break;
            }
            return;
        }
        gtb gtbVar = (gtb) view;
        gtbVar.w = (byte) 48;
        i7 = themeActivity.backgroundRow;
        if (i == i7) {
            gtbVar.setSubtitle(null);
            int i22 = nwb.q6;
            gtbVar.g(i22, i22);
            String M0 = kh6.M0(2131752524, null);
            i11 = themeActivity.changeUserColor;
            gtbVar.o(R.drawable.msg_background, M0, i11 >= 0);
            return;
        }
        if (i == themeActivity.y0) {
            gtbVar.setSubtitle(null);
            int i23 = nwb.q6;
            gtbVar.g(i23, i23);
            gtbVar.o(R.drawable.msg_theme, kh6.M0(2131751239, null), true);
            return;
        }
        i8 = themeActivity.createNewThemeRow;
        if (i == i8) {
            gtbVar.setSubtitle(null);
            int i24 = nwb.q6;
            gtbVar.g(i24, i24);
            gtbVar.o(R.drawable.msg_colors, kh6.M0(2131751670, null), false);
            return;
        }
        i9 = themeActivity.liteModeRow;
        if (i == i9) {
            gtbVar.g(nwb.J5, nwb.G6);
            gtbVar.o(R.drawable.msg2_animations, kh6.M0(2131748601, null), true);
            gtbVar.setSubtitle(kh6.M0(2131748600, null));
            gtbVar.w = (byte) 60;
            gtbVar.s = 64;
            gtbVar.x = 20;
            return;
        }
        i10 = themeActivity.stickersRow;
        if (i == i10) {
            gtbVar.g(nwb.J5, nwb.G6);
            gtbVar.o(R.drawable.msg2_sticker, kh6.M0(2131744447, null), true);
            gtbVar.setSubtitle(kh6.M0(2131744446, null));
            gtbVar.s = 64;
            gtbVar.w = (byte) 60;
            gtbVar.x = 20;
            return;
        }
        if (i == themeActivity.A0) {
            gtbVar.g(nwb.J5, nwb.G6);
            gtbVar.o(R.drawable.msg2_speech, kh6.M0(2131744894, null), false);
            gtbVar.setSubtitle(kh6.M0(2131744920, null));
            gtbVar.s = 64;
            gtbVar.w = (byte) 60;
            gtbVar.x = 20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, pzb] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, bxb, java.lang.Object] */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        ?? pzbVar;
        View view;
        int i2;
        jq5 jq5Var;
        int i3;
        int i4;
        iwb iwbVar = null;
        byte b = 0;
        ThemeActivity themeActivity = this.e;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new evb(context);
                break;
            case 2:
                view = new wtb(context);
                break;
            case 3:
                view = new ska(context, (op9) null);
                break;
            case 4:
                pzbVar = new pzb(context);
                pzbVar.setWillNotDraw(false);
                TextView textView = new TextView(context);
                pzbVar.a = textView;
                lxb.X(textView, nwb.G6, null);
                js8.w(textView, 1, 16.0f, 1, 1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setGravity((kh6.a0 ? 5 : 3) | 16);
                boolean z = kh6.a0;
                pzbVar.addView(textView, k1f.d(-1, -1.0f, (z ? 5 : 3) | 48, z ? 71.0f : 21.0f, 0.0f, z ? 21.0f : 23.0f, 0.0f));
                ImageView imageView = new ImageView(context);
                pzbVar.b = imageView;
                lxb.s(imageView, nwb.Bi, null, PorterDuff.Mode.MULTIPLY);
                imageView.setImageResource(R.drawable.sticker_added);
                pzbVar.addView(imageView, k1f.d(19, 14.0f, (kh6.a0 ? (byte) 3 : (byte) 5) | 16, 23.0f, 0.0f, 23.0f, 0.0f));
                view = pzbVar;
                break;
            case 5:
                view = new zk5(context);
                break;
            case 6:
                view = new axb(this, context);
                break;
            case 7:
                view = new ktb(context);
                break;
            case 8:
                view = new exb(themeActivity, context);
                break;
            case 9:
                pzbVar = new bxb(context, (byte) 0);
                pzbVar.b = new oc2[2];
                pzbVar.setOrientation(0);
                pzbVar.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), 0);
                int i5 = 0;
                while (true) {
                    oc2[] oc2VarArr = (oc2[]) pzbVar.b;
                    if (i5 >= oc2VarArr.length) {
                        view = pzbVar;
                        break;
                    } else {
                        boolean z2 = i5 == 1;
                        oc2 oc2Var = new oc2(context, (byte) 0);
                        oc2Var.b = new RectF();
                        TextPaint textPaint = new TextPaint(1);
                        oc2Var.e = textPaint;
                        oc2Var.setWillNotDraw(false);
                        oc2Var.c = z2;
                        oc2Var.setContentDescription(kh6.M0(z2 ? 2131752181 : 2131752182, null));
                        textPaint.setTextSize(bm.M(13.0f));
                        nc2 nc2Var = new nc2(oc2Var, context);
                        oc2Var.d = nc2Var;
                        nc2Var.setSize(bm.M(20.0f));
                        oc2Var.addView(nc2Var, k1f.d(22, 22.0f, 53, 0.0f, 26.0f, 10.0f, 0.0f));
                        boolean z3 = bna.k1;
                        nc2Var.a(!z2 ? z3 : !z3, false);
                        oc2VarArr[i5] = oc2Var;
                        pzbVar.addView(((oc2[]) pzbVar.b)[i5], k1f.m(0.5f, -1, -1, i5 == 1 ? 10 : 0, 0, 0));
                        ((oc2[]) pzbVar.b)[i5].setOnClickListener(new x6(r0, pzbVar, z2));
                        i5++;
                    }
                }
            case 10:
                view = new ow7(this.c, 21, 60, true, null);
                break;
            case 11:
                this.d = true;
                cxb cxbVar = new cxb(this, this.c, themeActivity, themeActivity.f, themeActivity.e, themeActivity.d);
                themeActivity.c = cxbVar;
                cxbVar.setDrawDivider(themeActivity.w);
                themeActivity.c.setFocusable(false);
                View view2 = themeActivity.c;
                view2.setLayoutParams(new uf9(-1, bm.M(148.0f)));
                view = view2;
                break;
            case 12:
                final dxb dxbVar = new dxb(context, iwbVar, b);
                dxbVar.setFocusable(false);
                dxbVar.setItemAnimator(null);
                dxbVar.setLayoutAnimation(null);
                dxbVar.setPadding(bm.M(11.0f), 0, bm.M(11.0f), 0);
                dxbVar.setClipToPadding(false);
                ra6 ra6Var = new ra6();
                ra6Var.i1(0);
                dxbVar.setLayoutManager(ra6Var);
                final g0 g0Var = new g0(themeActivity, context);
                dxbVar.setAdapter(g0Var);
                dxbVar.setOnItemClickListener(new ve9() { // from class: org.telegram.ui.e0
                    @Override // ve9
                    public final void d(int i6, View view3) {
                        ThemeActivity themeActivity2 = f0.this.e;
                        byte b2 = themeActivity2.f;
                        mwb C0 = b2 == 1 ? nwb.J : nwb.C0();
                        g0 g0Var2 = g0Var;
                        if (i6 == g0Var2.b() - 1) {
                            themeActivity2.presentFragment(new dzb(C0, false, 1, false, b2 == 1));
                        } else {
                            lwb lwbVar = (lwb) g0Var2.e.get(i6);
                            int i7 = C0.Z;
                            int i8 = lwbVar.a;
                            if (i7 != i8) {
                                nwb.K1(C0, b2 == 1, i8, view3);
                                r14.q(C0, lwbVar.a);
                                nwb.M1(themeActivity2);
                            } else {
                                themeActivity2.presentFragment(new dzb(C0, false, 1, i8 >= 100, b2 == 1));
                            }
                        }
                        int left = view3.getLeft();
                        int right = view3.getRight();
                        int M = bm.M(52.0f);
                        int i9 = left - M;
                        dxb dxbVar2 = dxbVar;
                        if (i9 < 0) {
                            dxbVar2.A0(i9, 0, null);
                        } else {
                            int i10 = right + M;
                            if (i10 > dxbVar2.getMeasuredWidth()) {
                                dxbVar2.A0(i10 - dxbVar2.getMeasuredWidth(), 0, null);
                            }
                        }
                        int childCount = dxbVar2.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            View childAt = dxbVar2.getChildAt(i11);
                            if (childAt instanceof ThemeActivity.InnerAccentView) {
                                ((ThemeActivity.InnerAccentView) childAt).a(true);
                            }
                        }
                    }
                });
                dxbVar.setOnItemLongClickListener((xe9) new v7a(this, g0Var, (byte) 11));
                dxbVar.setLayoutParams(new uf9(-1, bm.M(62.0f)));
                view = dxbVar;
                break;
            case 13:
                view = new ywb(themeActivity, context);
                break;
            case 14:
            case 18:
            default:
                view = new gtb(context);
                break;
            case 15:
                i2 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new yob(context, i2);
                break;
            case 16:
                jq5Var = ((org.telegram.ui.ActionBar.e) themeActivity).parentLayout;
                View pb8Var = new pb8(context, jq5Var, 0);
                pb8Var.setImportantForAccessibility(4);
                view = pb8Var;
                break;
            case 17:
                View kf3Var = new kf3(context, themeActivity, themeActivity.f);
                kf3Var.setFocusable(false);
                kf3Var.setLayoutParams(new uf9(-1, -2));
                view = kf3Var;
                break;
            case 19:
                view = new oa9(context, false);
                break;
            case 20:
                i3 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                ns nsVar = new ns(context, null);
                nsVar.g3 = new ArrayList();
                nsVar.i3 = i3;
                nsVar.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
                nsVar.setFocusable(false);
                nsVar.setItemAnimator(null);
                nsVar.setLayoutAnimation(null);
                ra6 ra6Var2 = new ra6(0, false);
                nsVar.h3 = ra6Var2;
                nsVar.setLayoutManager(ra6Var2);
                nsVar.setAdapter(new is(nsVar, b));
                nsVar.i(new js(nsVar, b));
                nsVar.setOnItemClickListener(new hs(nsVar, themeActivity, context, b));
                nsVar.G1();
                view = nsVar;
                break;
            case 21:
                i4 = ((org.telegram.ui.ActionBar.e) themeActivity).currentAccount;
                view = new eb8(i4, 0L, themeActivity.getResourceProvider(), this.c);
                break;
        }
        return new re9(view);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        if (ig9Var.f == 4) {
            ((pzb) ig9Var.a).setTypeChecked(ig9Var.b() == nwb.o);
        }
    }
}
