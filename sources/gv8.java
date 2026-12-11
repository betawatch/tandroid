// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class gv8 extends xe9 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public gv8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = zf9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.d0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!px2.r(i7).t(3)) {
                return true;
            }
        }
        i = privacyControlActivity.currentPhotoForRestRow;
        if (b == i || b == privacyControlActivity.b0) {
            return true;
        }
        i2 = privacyControlActivity.photoForRestRow;
        if (b == i2) {
            return true;
        }
        i3 = privacyControlActivity.readRow;
        if (b == i3) {
            return true;
        }
        i4 = privacyControlActivity.showGiftIconRow;
        if (b == i4 || b == privacyControlActivity.g0 || b == privacyControlActivity.p0 || b == privacyControlActivity.q0 || b == privacyControlActivity.r0 || b == privacyControlActivity.o0 || b == privacyControlActivity.n0) {
            return true;
        }
        if (privacyControlActivity.E == 12 && privacyControlActivity.z0()) {
            return false;
        }
        i5 = privacyControlActivity.nobodyRow;
        if (b == i5 || b == privacyControlActivity.Q || b == privacyControlActivity.i0) {
            return true;
        }
        i6 = privacyControlActivity.everybodyRow;
        return b == i6 || b == privacyControlActivity.V || b == privacyControlActivity.U;
    }

    public final int E(ArrayList arrayList) {
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            long longValue = ((Long) arrayList.get(i2)).longValue();
            if (longValue > 0) {
                i++;
            } else {
                TLRPC.Chat M0 = this.d.getMessagesController().M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i += M0.participants_count;
                }
            }
        }
        return i;
    }

    @Override // df9
    public final int b() {
        return this.d.t0;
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
        PrivacyControlActivity privacyControlActivity = this.d;
        if (i == privacyControlActivity.U || i == privacyControlActivity.V || i == privacyControlActivity.d0 || i == privacyControlActivity.g0) {
            return 0;
        }
        if (i == privacyControlActivity.W || i == privacyControlActivity.R || i == privacyControlActivity.S || i == privacyControlActivity.l0 || i == privacyControlActivity.e0 || i == privacyControlActivity.b0 || i == privacyControlActivity.f0 || i == privacyControlActivity.h0) {
            return 1;
        }
        i2 = privacyControlActivity.setBirthdayRow;
        if (i == i2 || i == privacyControlActivity.m0 || i == privacyControlActivity.s0) {
            return 1;
        }
        if (i == privacyControlActivity.P || i == privacyControlActivity.j0 || i == privacyControlActivity.T || i == privacyControlActivity.c0 || i == privacyControlActivity.X) {
            return 2;
        }
        i3 = privacyControlActivity.giftTypesHeaderRow;
        if (i == i3) {
            return 2;
        }
        i4 = privacyControlActivity.everybodyRow;
        if (i == i4 || i == privacyControlActivity.Q) {
            return 3;
        }
        i5 = privacyControlActivity.nobodyRow;
        if (i == i5 || i == privacyControlActivity.i0 || i == privacyControlActivity.Y || i == privacyControlActivity.Z) {
            return 3;
        }
        if (i == privacyControlActivity.O) {
            return 4;
        }
        if (i == privacyControlActivity.a0) {
            return 5;
        }
        i6 = privacyControlActivity.photoForRestRow;
        if (i == i6) {
            return 6;
        }
        i7 = privacyControlActivity.currentPhotoForRestRow;
        if (i == i7) {
            return 7;
        }
        i8 = privacyControlActivity.readRow;
        if (i == i8) {
            return 8;
        }
        i9 = privacyControlActivity.showGiftIconRow;
        if (i == i9 || i == privacyControlActivity.p0 || i == privacyControlActivity.q0 || i == privacyControlActivity.r0 || i == privacyControlActivity.n0 || i == privacyControlActivity.o0) {
            return 8;
        }
        i10 = privacyControlActivity.priceRow;
        if (i == i10) {
            return 9;
        }
        return i == privacyControlActivity.k0 ? 10 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x0237, code lost:
    
        if (r16.d.getUserConfig().p() == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x031d, code lost:
    
        if (r16.d.getUserConfig().p() == false) goto L166;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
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
        int i14;
        int i15 = zf9Var.f;
        final byte b = 1;
        r14 = 0;
        int i16 = 0;
        r14 = 0;
        int i17 = 0;
        r14 = 0;
        int i18 = 0;
        r14 = 0;
        int i19 = 0;
        r14 = 0;
        int i20 = 0;
        if (i15 == 0) {
            avb avbVar = (avb) zf9Var.a;
            hxb.X(avbVar.getTextView(), jwb.G6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.U) {
                String G = privacyControlActivity.I.size() != 0 ? jh6.G(E(this.d.I), "Users", new Object[0]) : jh6.M0(2131751120, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.F[privacyControlActivity2.K == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.I;
                    G = (arrayList == null || arrayList.isEmpty()) ? jh6.a0(null, null, 2131746440, new Object[0]) : jh6.a0(null, null, 2131746439, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.E != 10) {
                    boolean[] zArr = privacyControlActivity3.G;
                    byte b2 = privacyControlActivity3.K;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.I;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? jh6.a0(null, null, 2131746427, new Object[0]) : jh6.a0(null, null, 2131746426, G);
                    }
                }
                int i21 = this.d.E;
                if (i21 == 10) {
                    avbVar.c(jh6.M0(2131746409, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    avbVar.c(jh6.M0(2131754253, null), G, false, this.d.V != -1);
                } else {
                    avbVar.c(jh6.M0(2131754254, null), G, false, this.d.V != -1);
                }
                if (this.d.E == 12) {
                    avbVar.setEnabled(!r0.z0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.V) {
                if (i == privacyControlActivity.d0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    avbVar.c(jh6.M0(2131746459, null), px2.r(i2).t(3) ? jh6.M0(2131748506, null) : PrivacySettingsActivity.B0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.g0) {
                        avbVar.b(jh6.M0(privacyControlActivity.getUserConfig().p() ? 2131746473 : 2131746474, null), false);
                        hxb.X(avbVar.getTextView(), jwb.n6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.J.size() != 0 ? jh6.G(E(this.d.J), "Users", new Object[0]) : jh6.M0(2131751120, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.G;
            byte b3 = privacyControlActivity4.K;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.J;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? jh6.a0(null, null, 2131746427, new Object[0]) : jh6.a0(null, null, 2131746426, G2);
            }
            int i22 = this.d.E;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                avbVar.c(jh6.M0(2131748018, null), G2, false, false);
            } else {
                avbVar.c(jh6.M0(2131748019, null), G2, false, false);
            }
            if (this.d.E == 12) {
                avbVar.setEnabled(!r0.z0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            rtb rtbVar = (rtb) zf9Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.S) {
                rtbVar.setText(jh6.M0(2131746410, null));
            } else {
                if (i == privacyControlActivity5.R) {
                    int i23 = privacyControlActivity5.E;
                    if (i23 == 10) {
                        String M0 = jh6.M0(2131746468, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        rtbVar.setText(am.Q2(M0, -1, 0, new Runnable(this) { // from class: dv8
                            public final /* synthetic */ gv8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                gv8 gv8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        gv8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = gv8Var.d;
                                        privacyControlActivity6.showDialog((vy0) ck.l(privacyControlActivity6.getParentActivity(), jh6.M0(2131751197, null), jh6.M0(2131751202, null), null, new ev8(gv8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        rtbVar.setText(jh6.M0(2131746417, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    rtbVar.setText(am.G2(am.Q2(jh6.M0(2131746517, null), -1, 0, new Runnable(this) { // from class: dv8
                        public final /* synthetic */ gv8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            gv8 gv8Var = this.b;
                            switch (b5) {
                                case 0:
                                    gv8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = gv8Var.d;
                                    privacyControlActivity6.showDialog((vy0) ck.l(privacyControlActivity6.getParentActivity(), jh6.M0(2131751197, null), jh6.M0(2131751202, null), null, new ev8(gv8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
                                    break;
                            }
                        }
                    }, null), true));
                } else {
                    PrivacyControlActivity privacyControlActivity6 = this.d;
                    if (i == privacyControlActivity6.R) {
                        int i24 = privacyControlActivity6.E;
                        if (i24 == 6) {
                            if (privacyControlActivity6.K == 1 && privacyControlActivity6.L == 1) {
                                rtbVar.setText(jh6.M0(2131746447, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new r1((Object) this, (Object) concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) jh6.M0(2131746449, null)).append((CharSequence) "\n\n").append((CharSequence) jh6.M0(2131746446, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                rtbVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            rtbVar.setText(jh6.M0(2131746494, null));
                        } else if (i24 == 4) {
                            rtbVar.setText(jh6.M0(2131746436, null));
                        } else if (i24 == 9) {
                            rtbVar.setText(jh6.M0(2131746525, null));
                        } else if (i24 == 14) {
                            rtbVar.setText(jh6.M0(2131746462, null));
                        } else if (i24 == 11) {
                            rtbVar.setText(jh6.M0(2131746519, null));
                        } else if (i24 == 12) {
                            rtbVar.setText(jh6.M0(2131746488, null));
                        } else if (i24 == 3) {
                            rtbVar.setText(jh6.M0(2131746508, null));
                        } else if (i24 == 2) {
                            rtbVar.setText(jh6.M0(2131742356, null));
                        } else if (i24 == 1) {
                            rtbVar.setText(jh6.M0(2131742358, null));
                        } else {
                            rtbVar.setText(jh6.M0(2131751644, null));
                        }
                    } else if (i == privacyControlActivity6.W) {
                        int i25 = privacyControlActivity6.E;
                        if (i25 == 6) {
                            rtbVar.setText(jh6.M0(2131746448, null));
                        } else if (i25 == 5) {
                            rtbVar.setText(jh6.M0(2131746493, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.K;
                            if (b5 == 2) {
                                rtbVar.setText(am.V2(jh6.M0(2131746433, null)));
                            } else if (b5 == 0) {
                                rtbVar.setText(am.V2(jh6.M0(2131746435, null)));
                            } else {
                                rtbVar.setText(jh6.M0(2131746434, null));
                            }
                        } else if (i25 == 3) {
                            rtbVar.setText(jh6.M0(2131751642, null));
                        } else if (i25 == 9) {
                            rtbVar.setText(jh6.M0(2131746526, null));
                        } else if (i25 == 14) {
                            rtbVar.setText(jh6.M0(2131746463, null));
                        } else if (i25 == 11) {
                            rtbVar.setText(jh6.M0(2131746518, null));
                        } else if (i25 == 2) {
                            rtbVar.setText(jh6.M0(2131751645, null));
                        } else if (i25 == 1) {
                            rtbVar.setText(jh6.M0(2131751640, null));
                        } else if (i25 == 12) {
                            rtbVar.setText(jh6.M0(2131751641, null));
                        } else if (i25 == 8) {
                            rtbVar.setText(jh6.M0(2131746416, null));
                        } else if (i25 == 10) {
                            rtbVar.setText(jh6.M0(2131746407, null));
                        } else {
                            rtbVar.setText(jh6.M0(2131751639, null));
                        }
                    } else if (i == privacyControlActivity6.b0) {
                        rtbVar.setText(jh6.M0(2131746924, null));
                    } else if (i == privacyControlActivity6.f0) {
                        rtbVar.setText(jh6.M0(2131749042, null));
                    } else if (i == privacyControlActivity6.h0) {
                        rtbVar.setText(jh6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746471 : 2131746472, null));
                    } else if (i == privacyControlActivity6.l0) {
                        float f = privacyControlActivity6.getMessagesController().n4.S1.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        rtbVar.setText(jh6.a0(null, null, 2131746405, ec.K0(this.d.getMessagesController().n4.S1.f()), String.valueOf(((int) (((privacyControlActivity7.N * f) / 1000.0d) * privacyControlActivity7.getMessagesController().n4.C3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.m0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        wo2 wo2Var = new wo2(R.drawable.msg_input_gift, 0);
                        wo2Var.I = 0.583f;
                        wo2Var.J = 0.583f;
                        spannableString2.setSpan(wo2Var, 0, 1, 33);
                        rtbVar.setText(jh6.V(null, null, 2131746486, spannableString2));
                    } else if (i == privacyControlActivity6.s0) {
                        rtbVar.setText(jh6.M0(2131746482, null));
                    }
                }
            }
            hxb.h(jwb.a7, null, rtbVar);
            return;
        }
        if (i15 == 2) {
            yk5 yk5Var = (yk5) zf9Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.P) {
                if (i == privacyControlActivity8.T) {
                    if (privacyControlActivity8.E == 10) {
                        yk5Var.setText(jh6.M0(2131746408, null));
                        return;
                    } else {
                        yk5Var.setText(jh6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.c0) {
                    yk5Var.setText(jh6.M0(2131746458, null));
                    return;
                }
                if (i == privacyControlActivity8.X) {
                    yk5Var.setText(jh6.M0(2131746444, null));
                    return;
                }
                if (i == privacyControlActivity8.j0) {
                    yk5Var.setText(jh6.M0(2131746406, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    yk5Var.setText(jh6.M0(2131746483, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.E;
            if (i26 == 6) {
                yk5Var.setText(jh6.M0(2131746445, null));
                return;
            }
            if (i26 == 5) {
                yk5Var.setText(jh6.M0(2131746490, null));
                return;
            }
            if (i26 == 4) {
                yk5Var.setText(jh6.M0(2131746432, null));
                return;
            }
            if (i26 == 9) {
                yk5Var.setText(jh6.M0(2131746524, null));
                return;
            }
            if (i26 == 14) {
                yk5Var.setText(jh6.M0(2131746461, null));
                return;
            }
            if (i26 == 3) {
                yk5Var.setText(jh6.M0(2131747412, null));
                return;
            }
            if (i26 == 2) {
                yk5Var.setText(jh6.M0(2131742357, null));
                return;
            }
            if (i26 == 1) {
                yk5Var.setText(jh6.M0(2131742359, null));
                return;
            }
            if (i26 == 8) {
                yk5Var.setText(jh6.M0(2131746414, null));
                return;
            }
            if (i26 == 10) {
                yk5Var.setText(jh6.M0(2131746467, null));
                return;
            }
            if (i26 == 11) {
                yk5Var.setText(jh6.M0(2131746514, null));
                return;
            } else if (i26 == 12) {
                yk5Var.setText(jh6.M0(2131746485, null));
                return;
            } else {
                yk5Var.setText(jh6.M0(2131748739, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    gva gvaVar = (gva) zf9Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = gva.a(new int[]{1, 10, 50, 100, ru7.d3, ru7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().n4.R1.f());
                        e68 e68Var = new e68(this, (byte) 16);
                        fva fvaVar = new fva();
                        fvaVar.c = a;
                        fvaVar.d = (byte) 20;
                        fvaVar.e = e68Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        gvaVar.d((int) Utilities.k(privacyControlActivity9.N, privacyControlActivity9.getMessagesController().n4.R1.f(), 1L), fvaVar, new ev8(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            ftb ftbVar = (ftb) zf9Var.a;
            ftbVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                ftbVar.f(jh6.M0(2131749043, null), this.d.D0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                ftbVar.f(jh6.M0(2131746487, null), this.d.F0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.n0) {
                ftbVar.f(jh6.M0(2131746478, null), this.d.H0, true);
                if (!this.d.getUserConfig().p() && this.d.H0) {
                    i16 = R.drawable.permission_locked;
                }
                ftbVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.o0) {
                ftbVar.f(jh6.M0(2131746481, null), this.d.J0, true);
                if (!this.d.getUserConfig().p() && this.d.J0) {
                    i17 = R.drawable.permission_locked;
                }
                ftbVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.p0) {
                ftbVar.f(jh6.M0(2131746479, null), this.d.L0, true);
                if (!this.d.getUserConfig().p() && this.d.L0) {
                    i18 = R.drawable.permission_locked;
                }
                ftbVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.q0) {
                ftbVar.f(jh6.M0(2131746484, null), this.d.N0, true);
                if (!this.d.getUserConfig().p() && this.d.N0) {
                    i19 = R.drawable.permission_locked;
                }
                ftbVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                ftbVar.f(jh6.M0(2131746480, null), this.d.P0, false);
                if (!this.d.getUserConfig().p() && this.d.P0) {
                    i20 = R.drawable.permission_locked;
                }
                ftbVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        ga9 ga9Var = (ga9) zf9Var.a;
        ga9Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.Q) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.i0) {
                        if (i == privacyControlActivity12.Z) {
                            ga9Var.c(jh6.M0(2131748756, null), this.d.L == 1, false);
                        } else if (i == privacyControlActivity12.Y) {
                            ga9Var.c(jh6.M0(2131748746, null), this.d.L == 0, true);
                        }
                        if (this.d.E != 12) {
                            ga9Var.b(null, !r0.z0());
                            return;
                        }
                        return;
                    }
                }
            }
        }
        i6 = this.d.everybodyRow;
        PrivacyControlActivity privacyControlActivity13 = this.d;
        if (i == i6) {
            if (privacyControlActivity13.E == 3) {
                ga9Var.c(jh6.M0(2131747411, null), this.d.K == 0, true);
            } else {
                ga9Var.c(jh6.M0(2131748746, null), this.d.K == 0, true);
            }
        } else if (i == privacyControlActivity13.Q) {
            if (privacyControlActivity13.E != 8 || privacyControlActivity13.getUserConfig().p()) {
                PrivacyControlActivity privacyControlActivity14 = this.d;
                if (privacyControlActivity14.E == 10) {
                    if (!privacyControlActivity14.getMessagesController().n4.x2.f) {
                    }
                }
                i7 = this.d.E;
                if (i7 != 3) {
                    String M02 = jh6.M0(2131747416, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.K == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    ga9Var.c(M02, z, (i10 == -1 && this.d.i0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = jh6.M0(2131746469, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.K == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    ga9Var.c(M03, z2, (i9 == -1 && this.d.i0 == -1) ? false : true);
                } else {
                    String M04 = jh6.M0(2131748756, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.K == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    ga9Var.c(M04, z3, (i8 == -1 && this.d.i0 == -1) ? false : true);
                }
            }
            ga9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.E;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.i0;
            int i28 = privacyControlActivity13.E;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    ga9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                ga9Var.c(jh6.M0(2131746411, null), this.d.K == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.E == 10) {
                        if (!privacyControlActivity18.getMessagesController().n4.x2.f) {
                        }
                    }
                    if (this.d.E != 3) {
                        ga9Var.c(jh6.M0(2131747409, null), this.d.K == 1, false);
                    } else {
                        ga9Var.c(jh6.M0(2131748743, null), this.d.K == 1, false);
                    }
                }
                ga9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.E != 3) {
                }
            }
        }
        if (this.d.E != 12) {
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        ewb ewbVar;
        ewb ewbVar2;
        ewb ewbVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                avb avbVar = new avb(context);
                avbVar.setCanDisable(true);
                view = avbVar;
                break;
            case 1:
                view = new rtb(context);
                break;
            case 2:
                view = new yk5(context);
                break;
            case 3:
                view = new ga9(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new mka(context, (gp9) null);
                break;
            case 6:
                btb btbVar = new btb(privacyControlActivity.getParentActivity());
                privacyControlActivity.w0 = btbVar;
                if (privacyControlActivity.z0 == null) {
                    btbVar.o(R.drawable.msg_addphoto, jh6.a0(null, null, 2131745167, new Object[0]), false);
                } else {
                    btbVar.o(R.drawable.msg_addphoto, jh6.a0("UpdatePhotoForRest", null, 2131743391, new Object[0]), true);
                }
                privacyControlActivity.w0.setBackgroundDrawable(jwb.M0(false));
                privacyControlActivity.w0.g(jwb.v6, jwb.u6);
                privacyControlActivity.v0 = new z99(R.raw.camera_outline, am.M(50.0f), am.M(50.0f), false, null);
                privacyControlActivity.w0.e.setTranslationX(-am.M(8.0f));
                privacyControlActivity.w0.e.setAnimation(privacyControlActivity.v0);
                view = privacyControlActivity.w0;
                break;
            case 7:
                privacyControlActivity.x0 = new lf0(privacyControlActivity.getParentActivity());
                privacyControlActivity.y0 = new ew2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.z0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.A0;
                    lf0 lf0Var = privacyControlActivity.x0;
                    if (photo != null) {
                        vs5 i4 = vs5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        lf0Var.n(i4, "50_50", null, djc.h(i3).f());
                    } else {
                        vs5 e = vs5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        lf0Var.n(e, "50_50", null, djc.h(i2).f());
                    }
                }
                privacyControlActivity.y0.addView(privacyControlActivity.x0, b1f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.y0.k(jh6.M0(2131745947, null), false);
                privacyControlActivity.y0.getImageView().setVisibility(0);
                privacyControlActivity.y0.setBackgroundDrawable(jwb.M0(false));
                ew2 ew2Var = privacyControlActivity.y0;
                int i5 = jwb.p7;
                ew2Var.g(i5, i5);
                view = privacyControlActivity.y0;
                break;
            case 8:
                ewbVar = ((e) privacyControlActivity).resourceProvider;
                view = new ftb(context, ewbVar);
                break;
            case 9:
                ewbVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new gva(context, ewbVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                ewbVar3 = ((e) privacyControlActivity).resourceProvider;
                l61 l61Var = new l61(ewbVar3, context, true);
                l61Var.setRoundRadius(24);
                wo2 wo2Var = new wo2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jh6.M0(2131746412, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(wo2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                l61Var.i(spannableStringBuilder, false, true);
                l61Var.setOnClickListener(new mt8(this, (byte) 3));
                frameLayout.addView(l61Var, b1f.d(-1, 48.0f, ru7.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new ie9(view);
    }
}
