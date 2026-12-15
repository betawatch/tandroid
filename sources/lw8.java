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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lw8 extends fg9 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public lw8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = hh9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.d0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!by2.r(i7).t(3)) {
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

    @Override // lg9
    public final int b() {
        return this.d.t0;
    }

    @Override // lg9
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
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
        int i15 = hh9Var.f;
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
            ywb ywbVar = (ywb) hh9Var.a;
            izb.X(ywbVar.getTextView(), gyb.A6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.U) {
                String G = privacyControlActivity.I.size() != 0 ? ki6.G(E(this.d.I), "Users", new Object[0]) : ki6.M0(2131751120, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.F[privacyControlActivity2.K == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.I;
                    G = (arrayList == null || arrayList.isEmpty()) ? ki6.a0(null, null, 2131746424, new Object[0]) : ki6.a0(null, null, 2131746423, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.E != 10) {
                    boolean[] zArr = privacyControlActivity3.G;
                    byte b2 = privacyControlActivity3.K;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.I;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? ki6.a0(null, null, 2131746411, new Object[0]) : ki6.a0(null, null, 2131746410, G);
                    }
                }
                int i21 = this.d.E;
                if (i21 == 10) {
                    ywbVar.c(ki6.M0(2131746393, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    ywbVar.c(ki6.M0(2131754253, null), G, false, this.d.V != -1);
                } else {
                    ywbVar.c(ki6.M0(2131754254, null), G, false, this.d.V != -1);
                }
                if (this.d.E == 12) {
                    ywbVar.setEnabled(!r0.z0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.V) {
                if (i == privacyControlActivity.d0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    ywbVar.c(ki6.M0(2131746443, null), by2.r(i2).t(3) ? ki6.M0(2131748497, null) : PrivacySettingsActivity.B0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.g0) {
                        ywbVar.b(ki6.M0(privacyControlActivity.getUserConfig().p() ? 2131746457 : 2131746458, null), false);
                        izb.X(ywbVar.getTextView(), gyb.h6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.J.size() != 0 ? ki6.G(E(this.d.J), "Users", new Object[0]) : ki6.M0(2131751120, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.G;
            byte b3 = privacyControlActivity4.K;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.J;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? ki6.a0(null, null, 2131746411, new Object[0]) : ki6.a0(null, null, 2131746410, G2);
            }
            int i22 = this.d.E;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                ywbVar.c(ki6.M0(2131748002, null), G2, false, false);
            } else {
                ywbVar.c(ki6.M0(2131748003, null), G2, false, false);
            }
            if (this.d.E == 12) {
                ywbVar.setEnabled(!r0.z0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            qvb qvbVar = (qvb) hh9Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.S) {
                qvbVar.setText(ki6.M0(2131746394, null));
            } else {
                if (i == privacyControlActivity5.R) {
                    int i23 = privacyControlActivity5.E;
                    if (i23 == 10) {
                        String M0 = ki6.M0(2131746452, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        qvbVar.setText(bm.Q2(M0, -1, 0, new Runnable(this) { // from class: iw8
                            public final /* synthetic */ lw8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                lw8 lw8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        lw8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = lw8Var.d;
                                        privacyControlActivity6.showDialog((vy0) dk.l(privacyControlActivity6.getParentActivity(), ki6.M0(2131751197, null), ki6.M0(2131751202, null), null, new jw8(lw8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        qvbVar.setText(ki6.M0(2131746401, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    qvbVar.setText(bm.G2(bm.Q2(ki6.M0(2131746501, null), -1, 0, new Runnable(this) { // from class: iw8
                        public final /* synthetic */ lw8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            lw8 lw8Var = this.b;
                            switch (b5) {
                                case 0:
                                    lw8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = lw8Var.d;
                                    privacyControlActivity6.showDialog((vy0) dk.l(privacyControlActivity6.getParentActivity(), ki6.M0(2131751197, null), ki6.M0(2131751202, null), null, new jw8(lw8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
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
                                qvbVar.setText(ki6.M0(2131746431, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new r1((Object) this, (Object) concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) ki6.M0(2131746433, null)).append((CharSequence) "\n\n").append((CharSequence) ki6.M0(2131746430, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                qvbVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            qvbVar.setText(ki6.M0(2131746478, null));
                        } else if (i24 == 4) {
                            qvbVar.setText(ki6.M0(2131746420, null));
                        } else if (i24 == 9) {
                            qvbVar.setText(ki6.M0(2131746509, null));
                        } else if (i24 == 14) {
                            qvbVar.setText(ki6.M0(2131746446, null));
                        } else if (i24 == 11) {
                            qvbVar.setText(ki6.M0(2131746503, null));
                        } else if (i24 == 12) {
                            qvbVar.setText(ki6.M0(2131746472, null));
                        } else if (i24 == 3) {
                            qvbVar.setText(ki6.M0(2131746492, null));
                        } else if (i24 == 2) {
                            qvbVar.setText(ki6.M0(2131742336, null));
                        } else if (i24 == 1) {
                            qvbVar.setText(ki6.M0(2131742338, null));
                        } else {
                            qvbVar.setText(ki6.M0(2131751644, null));
                        }
                    } else if (i == privacyControlActivity6.W) {
                        int i25 = privacyControlActivity6.E;
                        if (i25 == 6) {
                            qvbVar.setText(ki6.M0(2131746432, null));
                        } else if (i25 == 5) {
                            qvbVar.setText(ki6.M0(2131746477, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.K;
                            if (b5 == 2) {
                                qvbVar.setText(bm.V2(ki6.M0(2131746417, null)));
                            } else if (b5 == 0) {
                                qvbVar.setText(bm.V2(ki6.M0(2131746419, null)));
                            } else {
                                qvbVar.setText(ki6.M0(2131746418, null));
                            }
                        } else if (i25 == 3) {
                            qvbVar.setText(ki6.M0(2131751642, null));
                        } else if (i25 == 9) {
                            qvbVar.setText(ki6.M0(2131746510, null));
                        } else if (i25 == 14) {
                            qvbVar.setText(ki6.M0(2131746447, null));
                        } else if (i25 == 11) {
                            qvbVar.setText(ki6.M0(2131746502, null));
                        } else if (i25 == 2) {
                            qvbVar.setText(ki6.M0(2131751645, null));
                        } else if (i25 == 1) {
                            qvbVar.setText(ki6.M0(2131751640, null));
                        } else if (i25 == 12) {
                            qvbVar.setText(ki6.M0(2131751641, null));
                        } else if (i25 == 8) {
                            qvbVar.setText(ki6.M0(2131746400, null));
                        } else if (i25 == 10) {
                            qvbVar.setText(ki6.M0(2131746391, null));
                        } else {
                            qvbVar.setText(ki6.M0(2131751639, null));
                        }
                    } else if (i == privacyControlActivity6.b0) {
                        qvbVar.setText(ki6.M0(2131746908, null));
                    } else if (i == privacyControlActivity6.f0) {
                        qvbVar.setText(ki6.M0(2131749033, null));
                    } else if (i == privacyControlActivity6.h0) {
                        qvbVar.setText(ki6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746455 : 2131746456, null));
                    } else if (i == privacyControlActivity6.l0) {
                        float f = privacyControlActivity6.getMessagesController().n4.R1.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        qvbVar.setText(ki6.a0(null, null, 2131746389, fc.K0(this.d.getMessagesController().n4.R1.f()), String.valueOf(((int) (((privacyControlActivity7.N * f) / 1000.0d) * privacyControlActivity7.getMessagesController().n4.B3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.m0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        ip2 ip2Var = new ip2(R.drawable.msg_input_gift, 0);
                        ip2Var.I = 0.583f;
                        ip2Var.J = 0.583f;
                        spannableString2.setSpan(ip2Var, 0, 1, 33);
                        qvbVar.setText(ki6.V(null, null, 2131746470, spannableString2));
                    } else if (i == privacyControlActivity6.s0) {
                        qvbVar.setText(ki6.M0(2131746466, null));
                    }
                }
            }
            izb.h(gyb.U6, null, qvbVar);
            return;
        }
        if (i15 == 2) {
            yl5 yl5Var = (yl5) hh9Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.P) {
                if (i == privacyControlActivity8.T) {
                    if (privacyControlActivity8.E == 10) {
                        yl5Var.setText(ki6.M0(2131746392, null));
                        return;
                    } else {
                        yl5Var.setText(ki6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.c0) {
                    yl5Var.setText(ki6.M0(2131746442, null));
                    return;
                }
                if (i == privacyControlActivity8.X) {
                    yl5Var.setText(ki6.M0(2131746428, null));
                    return;
                }
                if (i == privacyControlActivity8.j0) {
                    yl5Var.setText(ki6.M0(2131746390, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    yl5Var.setText(ki6.M0(2131746467, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.E;
            if (i26 == 6) {
                yl5Var.setText(ki6.M0(2131746429, null));
                return;
            }
            if (i26 == 5) {
                yl5Var.setText(ki6.M0(2131746474, null));
                return;
            }
            if (i26 == 4) {
                yl5Var.setText(ki6.M0(2131746416, null));
                return;
            }
            if (i26 == 9) {
                yl5Var.setText(ki6.M0(2131746508, null));
                return;
            }
            if (i26 == 14) {
                yl5Var.setText(ki6.M0(2131746445, null));
                return;
            }
            if (i26 == 3) {
                yl5Var.setText(ki6.M0(2131747396, null));
                return;
            }
            if (i26 == 2) {
                yl5Var.setText(ki6.M0(2131742337, null));
                return;
            }
            if (i26 == 1) {
                yl5Var.setText(ki6.M0(2131742339, null));
                return;
            }
            if (i26 == 8) {
                yl5Var.setText(ki6.M0(2131746398, null));
                return;
            }
            if (i26 == 10) {
                yl5Var.setText(ki6.M0(2131746451, null));
                return;
            }
            if (i26 == 11) {
                yl5Var.setText(ki6.M0(2131746498, null));
                return;
            } else if (i26 == 12) {
                yl5Var.setText(ki6.M0(2131746469, null));
                return;
            } else {
                yl5Var.setText(ki6.M0(2131748730, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    uwa uwaVar = (uwa) hh9Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = uwa.a(new int[]{1, 10, 50, 100, uv7.d3, uv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().n4.Q1.f());
                        a88 a88Var = new a88(this, (byte) 15);
                        twa twaVar = new twa();
                        twaVar.c = a;
                        twaVar.d = (byte) 20;
                        twaVar.e = a88Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        uwaVar.d((int) Utilities.k(privacyControlActivity9.N, privacyControlActivity9.getMessagesController().n4.Q1.f(), 1L), twaVar, new jw8(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            evb evbVar = (evb) hh9Var.a;
            evbVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                evbVar.f(ki6.M0(2131749034, null), this.d.D0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                evbVar.f(ki6.M0(2131746471, null), this.d.F0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.n0) {
                evbVar.f(ki6.M0(2131746462, null), this.d.H0, true);
                if (!this.d.getUserConfig().p() && this.d.H0) {
                    i16 = R.drawable.permission_locked;
                }
                evbVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.o0) {
                evbVar.f(ki6.M0(2131746465, null), this.d.J0, true);
                if (!this.d.getUserConfig().p() && this.d.J0) {
                    i17 = R.drawable.permission_locked;
                }
                evbVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.p0) {
                evbVar.f(ki6.M0(2131746463, null), this.d.L0, true);
                if (!this.d.getUserConfig().p() && this.d.L0) {
                    i18 = R.drawable.permission_locked;
                }
                evbVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.q0) {
                evbVar.f(ki6.M0(2131746468, null), this.d.N0, true);
                if (!this.d.getUserConfig().p() && this.d.N0) {
                    i19 = R.drawable.permission_locked;
                }
                evbVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                evbVar.f(ki6.M0(2131746464, null), this.d.P0, false);
                if (!this.d.getUserConfig().p() && this.d.P0) {
                    i20 = R.drawable.permission_locked;
                }
                evbVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        nb9 nb9Var = (nb9) hh9Var.a;
        nb9Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.Q) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.i0) {
                        if (i == privacyControlActivity12.Z) {
                            nb9Var.c(ki6.M0(2131748747, null), this.d.L == 1, false);
                        } else if (i == privacyControlActivity12.Y) {
                            nb9Var.c(ki6.M0(2131748737, null), this.d.L == 0, true);
                        }
                        if (this.d.E != 12) {
                            nb9Var.b(null, !r0.z0());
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
                nb9Var.c(ki6.M0(2131747395, null), this.d.K == 0, true);
            } else {
                nb9Var.c(ki6.M0(2131748737, null), this.d.K == 0, true);
            }
        } else if (i == privacyControlActivity13.Q) {
            if (privacyControlActivity13.E != 8 || privacyControlActivity13.getUserConfig().p()) {
                PrivacyControlActivity privacyControlActivity14 = this.d;
                if (privacyControlActivity14.E == 10) {
                    if (!privacyControlActivity14.getMessagesController().n4.w2.f) {
                    }
                }
                i7 = this.d.E;
                if (i7 != 3) {
                    String M02 = ki6.M0(2131747400, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.K == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    nb9Var.c(M02, z, (i10 == -1 && this.d.i0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = ki6.M0(2131746453, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.K == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    nb9Var.c(M03, z2, (i9 == -1 && this.d.i0 == -1) ? false : true);
                } else {
                    String M04 = ki6.M0(2131748747, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.K == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    nb9Var.c(M04, z3, (i8 == -1 && this.d.i0 == -1) ? false : true);
                }
            }
            nb9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.E;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.i0;
            int i28 = privacyControlActivity13.E;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    nb9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                nb9Var.c(ki6.M0(2131746395, null), this.d.K == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.E == 10) {
                        if (!privacyControlActivity18.getMessagesController().n4.w2.f) {
                        }
                    }
                    if (this.d.E != 3) {
                        nb9Var.c(ki6.M0(2131747393, null), this.d.K == 1, false);
                    } else {
                        nb9Var.c(ki6.M0(2131748734, null), this.d.K == 1, false);
                    }
                }
                nb9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.E != 3) {
                }
            }
        }
        if (this.d.E != 12) {
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        cyb cybVar;
        cyb cybVar2;
        cyb cybVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                ywb ywbVar = new ywb(context);
                ywbVar.setCanDisable(true);
                view = ywbVar;
                break;
            case 1:
                view = new qvb(context);
                break;
            case 2:
                view = new yl5(context);
                break;
            case 3:
                view = new nb9(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new cma(context, (ss9) null);
                break;
            case 6:
                avb avbVar = new avb(privacyControlActivity.getParentActivity());
                privacyControlActivity.w0 = avbVar;
                if (privacyControlActivity.z0 == null) {
                    avbVar.o(R.drawable.msg_addphoto, ki6.a0(null, null, 2131745151, new Object[0]), false);
                } else {
                    avbVar.o(R.drawable.msg_addphoto, ki6.a0("UpdatePhotoForRest", null, 2131743375, new Object[0]), true);
                }
                privacyControlActivity.w0.setBackgroundDrawable(gyb.K0(false));
                privacyControlActivity.w0.g(gyb.p6, gyb.o6);
                privacyControlActivity.v0 = new gb9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
                privacyControlActivity.w0.e.setTranslationX(-bm.M(8.0f));
                privacyControlActivity.w0.e.setAnimation(privacyControlActivity.v0);
                view = privacyControlActivity.w0;
                break;
            case 7:
                privacyControlActivity.x0 = new mf0(privacyControlActivity.getParentActivity());
                privacyControlActivity.y0 = new rw2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.z0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.A0;
                    mf0 mf0Var = privacyControlActivity.x0;
                    if (photo != null) {
                        vt5 i4 = vt5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        mf0Var.n(i4, "50_50", null, ilc.h(i3).f());
                    } else {
                        vt5 e = vt5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        mf0Var.n(e, "50_50", null, ilc.h(i2).f());
                    }
                }
                privacyControlActivity.y0.addView(privacyControlActivity.x0, l3f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.y0.k(ki6.M0(2131745931, null), false);
                privacyControlActivity.y0.getImageView().setVisibility(0);
                privacyControlActivity.y0.setBackgroundDrawable(gyb.K0(false));
                rw2 rw2Var = privacyControlActivity.y0;
                int i5 = gyb.j7;
                rw2Var.g(i5, i5);
                view = privacyControlActivity.y0;
                break;
            case 8:
                cybVar = ((e) privacyControlActivity).resourceProvider;
                view = new evb(context, cybVar);
                break;
            case 9:
                cybVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new uwa(context, cybVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                cybVar3 = ((e) privacyControlActivity).resourceProvider;
                o61 o61Var = new o61(cybVar3, context, true);
                o61Var.setRoundRadius(24);
                ip2 ip2Var = new ip2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131746396, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(ip2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                o61Var.i(spannableStringBuilder, false, true);
                o61Var.setOnClickListener(new su8(this, (byte) 3));
                frameLayout.addView(o61Var, l3f.d(-1, 48.0f, uv7.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new qf9(view);
    }
}
