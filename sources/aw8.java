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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class aw8 extends jf9 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public aw8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = kg9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.g0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!hx2.r(i7).t(3)) {
                return true;
            }
        }
        i = privacyControlActivity.currentPhotoForRestRow;
        if (b == i || b == privacyControlActivity.e0) {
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
        if (b == i4 || b == privacyControlActivity.j0 || b == privacyControlActivity.s0 || b == privacyControlActivity.t0 || b == privacyControlActivity.u0 || b == privacyControlActivity.r0 || b == privacyControlActivity.q0) {
            return true;
        }
        if (privacyControlActivity.H == 12 && privacyControlActivity.G0()) {
            return false;
        }
        i5 = privacyControlActivity.nobodyRow;
        if (b == i5 || b == privacyControlActivity.T || b == privacyControlActivity.l0) {
            return true;
        }
        i6 = privacyControlActivity.everybodyRow;
        return b == i6 || b == privacyControlActivity.Y || b == privacyControlActivity.X;
    }

    public final int E(ArrayList arrayList) {
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            long longValue = ((Long) arrayList.get(i2)).longValue();
            if (longValue > 0) {
                i++;
            } else {
                tub O0 = this.d.getMessagesController().O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    i += O0.participants_count;
                }
            }
        }
        return i;
    }

    @Override // of9
    public final int b() {
        return this.d.w0;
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
        PrivacyControlActivity privacyControlActivity = this.d;
        if (i == privacyControlActivity.X || i == privacyControlActivity.Y || i == privacyControlActivity.g0 || i == privacyControlActivity.j0) {
            return 0;
        }
        if (i == privacyControlActivity.Z || i == privacyControlActivity.U || i == privacyControlActivity.V || i == privacyControlActivity.o0 || i == privacyControlActivity.h0 || i == privacyControlActivity.e0 || i == privacyControlActivity.i0 || i == privacyControlActivity.k0) {
            return 1;
        }
        i2 = privacyControlActivity.setBirthdayRow;
        if (i == i2 || i == privacyControlActivity.p0 || i == privacyControlActivity.v0) {
            return 1;
        }
        if (i == privacyControlActivity.S || i == privacyControlActivity.m0 || i == privacyControlActivity.W || i == privacyControlActivity.f0 || i == privacyControlActivity.a0) {
            return 2;
        }
        i3 = privacyControlActivity.giftTypesHeaderRow;
        if (i == i3) {
            return 2;
        }
        i4 = privacyControlActivity.everybodyRow;
        if (i == i4 || i == privacyControlActivity.T) {
            return 3;
        }
        i5 = privacyControlActivity.nobodyRow;
        if (i == i5 || i == privacyControlActivity.l0 || i == privacyControlActivity.b0 || i == privacyControlActivity.c0) {
            return 3;
        }
        if (i == privacyControlActivity.R) {
            return 4;
        }
        if (i == privacyControlActivity.d0) {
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
        if (i == i9 || i == privacyControlActivity.s0 || i == privacyControlActivity.t0 || i == privacyControlActivity.u0 || i == privacyControlActivity.q0 || i == privacyControlActivity.r0) {
            return 8;
        }
        i10 = privacyControlActivity.priceRow;
        if (i == i10) {
            return 9;
        }
        return i == privacyControlActivity.n0 ? 10 : 0;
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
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
        int i14;
        int i15 = kg9Var.f;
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
            rhe rheVar = (rhe) kg9Var.a;
            cke.X(rheVar.getTextView(), aje.A6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.X) {
                String G = privacyControlActivity.L.size() != 0 ? ki6.G(E(this.d.L), "Users", new Object[0]) : ki6.M0(2131751084, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.I[privacyControlActivity2.N == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.L;
                    G = (arrayList == null || arrayList.isEmpty()) ? ki6.a0(null, null, 2131746346, new Object[0]) : ki6.a0(null, null, 2131746345, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.H != 10) {
                    boolean[] zArr = privacyControlActivity3.J;
                    byte b2 = privacyControlActivity3.N;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.L;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? ki6.a0(null, null, 2131746333, new Object[0]) : ki6.a0(null, null, 2131746332, G);
                    }
                }
                int i21 = this.d.H;
                if (i21 == 10) {
                    rheVar.c(ki6.M0(2131746315, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    rheVar.c(ki6.M0(2131754221, null), G, false, this.d.Y != -1);
                } else {
                    rheVar.c(ki6.M0(2131754222, null), G, false, this.d.Y != -1);
                }
                if (this.d.H == 12) {
                    rheVar.setEnabled(!r0.G0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.Y) {
                if (i == privacyControlActivity.g0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    rheVar.c(ki6.M0(2131746365, null), hx2.r(i2).t(3) ? ki6.M0(2131748418, null) : PrivacySettingsActivity.I0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.j0) {
                        rheVar.b(ki6.M0(privacyControlActivity.getUserConfig().p() ? 2131746379 : 2131746380, null), false);
                        cke.X(rheVar.getTextView(), aje.h6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.M.size() != 0 ? ki6.G(E(this.d.M), "Users", new Object[0]) : ki6.M0(2131751084, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.J;
            byte b3 = privacyControlActivity4.N;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.M;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? ki6.a0(null, null, 2131746333, new Object[0]) : ki6.a0(null, null, 2131746332, G2);
            }
            int i22 = this.d.H;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                rheVar.c(ki6.M0(2131747925, null), G2, false, false);
            } else {
                rheVar.c(ki6.M0(2131747926, null), G2, false, false);
            }
            if (this.d.H == 12) {
                rheVar.setEnabled(!r0.G0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            jge jgeVar = (jge) kg9Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.V) {
                jgeVar.setText(ki6.M0(2131746316, null));
            } else {
                if (i == privacyControlActivity5.U) {
                    int i23 = privacyControlActivity5.H;
                    if (i23 == 10) {
                        String M0 = ki6.M0(2131746374, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        jgeVar.setText(nm.S2(M0, -1, 0, new Runnable(this) { // from class: xv8
                            public final /* synthetic */ aw8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                aw8 aw8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        aw8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = aw8Var.d;
                                        privacyControlActivity6.showDialog((dz0) qk.l(privacyControlActivity6.getParentActivity(), ki6.M0(2131751161, null), ki6.M0(2131751166, null), null, new yv8(aw8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).b);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        jgeVar.setText(ki6.M0(2131746323, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    jgeVar.setText(nm.I2(nm.S2(ki6.M0(2131746423, null), -1, 0, new Runnable(this) { // from class: xv8
                        public final /* synthetic */ aw8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            aw8 aw8Var = this.b;
                            switch (b5) {
                                case 0:
                                    aw8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = aw8Var.d;
                                    privacyControlActivity6.showDialog((dz0) qk.l(privacyControlActivity6.getParentActivity(), ki6.M0(2131751161, null), ki6.M0(2131751166, null), null, new yv8(aw8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).b);
                                    break;
                            }
                        }
                    }, null), true));
                } else {
                    PrivacyControlActivity privacyControlActivity6 = this.d;
                    if (i == privacyControlActivity6.U) {
                        int i24 = privacyControlActivity6.H;
                        if (i24 == 6) {
                            if (privacyControlActivity6.N == 1 && privacyControlActivity6.O == 1) {
                                jgeVar.setText(ki6.M0(2131746353, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new q1((Object) this, (Object) concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) ki6.M0(2131746355, null)).append((CharSequence) "\n\n").append((CharSequence) ki6.M0(2131746352, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                jgeVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            jgeVar.setText(ki6.M0(2131746400, null));
                        } else if (i24 == 4) {
                            jgeVar.setText(ki6.M0(2131746342, null));
                        } else if (i24 == 9) {
                            jgeVar.setText(ki6.M0(2131746431, null));
                        } else if (i24 == 14) {
                            jgeVar.setText(ki6.M0(2131746368, null));
                        } else if (i24 == 11) {
                            jgeVar.setText(ki6.M0(2131746425, null));
                        } else if (i24 == 12) {
                            jgeVar.setText(ki6.M0(2131746394, null));
                        } else if (i24 == 3) {
                            jgeVar.setText(ki6.M0(2131746414, null));
                        } else if (i24 == 2) {
                            jgeVar.setText(ki6.M0(2131742225, null));
                        } else if (i24 == 1) {
                            jgeVar.setText(ki6.M0(2131742227, null));
                        } else {
                            jgeVar.setText(ki6.M0(2131751608, null));
                        }
                    } else if (i == privacyControlActivity6.Z) {
                        int i25 = privacyControlActivity6.H;
                        if (i25 == 6) {
                            jgeVar.setText(ki6.M0(2131746354, null));
                        } else if (i25 == 5) {
                            jgeVar.setText(ki6.M0(2131746399, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.N;
                            if (b5 == 2) {
                                jgeVar.setText(nm.X2(ki6.M0(2131746339, null)));
                            } else if (b5 == 0) {
                                jgeVar.setText(nm.X2(ki6.M0(2131746341, null)));
                            } else {
                                jgeVar.setText(ki6.M0(2131746340, null));
                            }
                        } else if (i25 == 3) {
                            jgeVar.setText(ki6.M0(2131751606, null));
                        } else if (i25 == 9) {
                            jgeVar.setText(ki6.M0(2131746432, null));
                        } else if (i25 == 14) {
                            jgeVar.setText(ki6.M0(2131746369, null));
                        } else if (i25 == 11) {
                            jgeVar.setText(ki6.M0(2131746424, null));
                        } else if (i25 == 2) {
                            jgeVar.setText(ki6.M0(2131751609, null));
                        } else if (i25 == 1) {
                            jgeVar.setText(ki6.M0(2131751604, null));
                        } else if (i25 == 12) {
                            jgeVar.setText(ki6.M0(2131751605, null));
                        } else if (i25 == 8) {
                            jgeVar.setText(ki6.M0(2131746322, null));
                        } else if (i25 == 10) {
                            jgeVar.setText(ki6.M0(2131746313, null));
                        } else {
                            jgeVar.setText(ki6.M0(2131751603, null));
                        }
                    } else if (i == privacyControlActivity6.e0) {
                        jgeVar.setText(ki6.M0(2131746831, null));
                    } else if (i == privacyControlActivity6.i0) {
                        jgeVar.setText(ki6.M0(2131748954, null));
                    } else if (i == privacyControlActivity6.k0) {
                        jgeVar.setText(ki6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746377 : 2131746378, null));
                    } else if (i == privacyControlActivity6.o0) {
                        float f = privacyControlActivity6.getMessagesController().r4.Y1.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        jgeVar.setText(ki6.a0(null, null, 2131746311, dc.R0(this.d.getMessagesController().r4.Y1.f()), String.valueOf(((int) (((privacyControlActivity7.Q * f) / 1000.0d) * privacyControlActivity7.getMessagesController().r4.I3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.p0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        so2 so2Var = new so2(R.drawable.msg_input_gift, 0);
                        so2Var.L = 0.583f;
                        so2Var.M = 0.583f;
                        spannableString2.setSpan(so2Var, 0, 1, 33);
                        jgeVar.setText(ki6.V(null, null, 2131746392, spannableString2));
                    } else if (i == privacyControlActivity6.v0) {
                        jgeVar.setText(ki6.M0(2131746388, null));
                    }
                }
            }
            cke.h(aje.U6, null, jgeVar);
            return;
        }
        if (i15 == 2) {
            zl5 zl5Var = (zl5) kg9Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.S) {
                if (i == privacyControlActivity8.W) {
                    if (privacyControlActivity8.H == 10) {
                        zl5Var.setText(ki6.M0(2131746314, null));
                        return;
                    } else {
                        zl5Var.setText(ki6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.f0) {
                    zl5Var.setText(ki6.M0(2131746364, null));
                    return;
                }
                if (i == privacyControlActivity8.a0) {
                    zl5Var.setText(ki6.M0(2131746350, null));
                    return;
                }
                if (i == privacyControlActivity8.m0) {
                    zl5Var.setText(ki6.M0(2131746312, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    zl5Var.setText(ki6.M0(2131746389, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.H;
            if (i26 == 6) {
                zl5Var.setText(ki6.M0(2131746351, null));
                return;
            }
            if (i26 == 5) {
                zl5Var.setText(ki6.M0(2131746396, null));
                return;
            }
            if (i26 == 4) {
                zl5Var.setText(ki6.M0(2131746338, null));
                return;
            }
            if (i26 == 9) {
                zl5Var.setText(ki6.M0(2131746430, null));
                return;
            }
            if (i26 == 14) {
                zl5Var.setText(ki6.M0(2131746367, null));
                return;
            }
            if (i26 == 3) {
                zl5Var.setText(ki6.M0(2131747319, null));
                return;
            }
            if (i26 == 2) {
                zl5Var.setText(ki6.M0(2131742226, null));
                return;
            }
            if (i26 == 1) {
                zl5Var.setText(ki6.M0(2131742228, null));
                return;
            }
            if (i26 == 8) {
                zl5Var.setText(ki6.M0(2131746320, null));
                return;
            }
            if (i26 == 10) {
                zl5Var.setText(ki6.M0(2131746373, null));
                return;
            }
            if (i26 == 11) {
                zl5Var.setText(ki6.M0(2131746420, null));
                return;
            } else if (i26 == 12) {
                zl5Var.setText(ki6.M0(2131746391, null));
                return;
            } else {
                zl5Var.setText(ki6.M0(2131748651, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    eva evaVar = (eva) kg9Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = eva.a(new int[]{1, 10, 50, 100, yv7.d3, yv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().r4.X1.f());
                        e58 e58Var = new e58(this, (byte) 19);
                        dva dvaVar = new dva();
                        dvaVar.c = a;
                        dvaVar.d = (byte) 20;
                        dvaVar.e = e58Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        evaVar.d((int) Utilities.k(privacyControlActivity9.Q, privacyControlActivity9.getMessagesController().r4.X1.f(), 1L), dvaVar, new yv8(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            xfe xfeVar = (xfe) kg9Var.a;
            xfeVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                xfeVar.f(ki6.M0(2131748955, null), this.d.G0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                xfeVar.f(ki6.M0(2131746393, null), this.d.I0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.q0) {
                xfeVar.f(ki6.M0(2131746384, null), this.d.K0, true);
                if (!this.d.getUserConfig().p() && this.d.K0) {
                    i16 = R.drawable.permission_locked;
                }
                xfeVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                xfeVar.f(ki6.M0(2131746387, null), this.d.M0, true);
                if (!this.d.getUserConfig().p() && this.d.M0) {
                    i17 = R.drawable.permission_locked;
                }
                xfeVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.s0) {
                xfeVar.f(ki6.M0(2131746385, null), this.d.O0, true);
                if (!this.d.getUserConfig().p() && this.d.O0) {
                    i18 = R.drawable.permission_locked;
                }
                xfeVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.t0) {
                xfeVar.f(ki6.M0(2131746390, null), this.d.Q0, true);
                if (!this.d.getUserConfig().p() && this.d.Q0) {
                    i19 = R.drawable.permission_locked;
                }
                xfeVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.u0) {
                xfeVar.f(ki6.M0(2131746386, null), this.d.S0, false);
                if (!this.d.getUserConfig().p() && this.d.S0) {
                    i20 = R.drawable.permission_locked;
                }
                xfeVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        wa9 wa9Var = (wa9) kg9Var.a;
        wa9Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.T) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.l0) {
                        if (i == privacyControlActivity12.c0) {
                            wa9Var.c(ki6.M0(2131748668, null), this.d.O == 1, false);
                        } else if (i == privacyControlActivity12.b0) {
                            wa9Var.c(ki6.M0(2131748658, null), this.d.O == 0, true);
                        }
                        if (this.d.H != 12) {
                            wa9Var.b(null, !r0.G0());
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
            if (privacyControlActivity13.H == 3) {
                wa9Var.c(ki6.M0(2131747318, null), this.d.N == 0, true);
            } else {
                wa9Var.c(ki6.M0(2131748658, null), this.d.N == 0, true);
            }
        } else if (i == privacyControlActivity13.T) {
            if (privacyControlActivity13.H != 8 || privacyControlActivity13.getUserConfig().p()) {
                PrivacyControlActivity privacyControlActivity14 = this.d;
                if (privacyControlActivity14.H == 10) {
                    if (!privacyControlActivity14.getMessagesController().r4.D2.f) {
                    }
                }
                i7 = this.d.H;
                if (i7 != 3) {
                    String M02 = ki6.M0(2131747323, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.N == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    wa9Var.c(M02, z, (i10 == -1 && this.d.l0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = ki6.M0(2131746375, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.N == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    wa9Var.c(M03, z2, (i9 == -1 && this.d.l0 == -1) ? false : true);
                } else {
                    String M04 = ki6.M0(2131748668, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.N == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    wa9Var.c(M04, z3, (i8 == -1 && this.d.l0 == -1) ? false : true);
                }
            }
            wa9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.H;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.l0;
            int i28 = privacyControlActivity13.H;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    wa9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                wa9Var.c(ki6.M0(2131746317, null), this.d.N == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.H == 10) {
                        if (!privacyControlActivity18.getMessagesController().r4.D2.f) {
                        }
                    }
                    if (this.d.H != 3) {
                        wa9Var.c(ki6.M0(2131747316, null), this.d.N == 1, false);
                    } else {
                        wa9Var.c(ki6.M0(2131748655, null), this.d.N == 1, false);
                    }
                }
                wa9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.H != 3) {
                }
            }
        }
        if (this.d.H != 12) {
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        wie wieVar;
        wie wieVar2;
        wie wieVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                rhe rheVar = new rhe(context);
                rheVar.setCanDisable(true);
                view = rheVar;
                break;
            case 1:
                view = new jge(context);
                break;
            case 2:
                view = new zl5(context);
                break;
            case 3:
                view = new wa9(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new yka(context, (g59) null);
                break;
            case 6:
                tfe tfeVar = new tfe(privacyControlActivity.getParentActivity());
                privacyControlActivity.z0 = tfeVar;
                if (privacyControlActivity.C0 == null) {
                    tfeVar.o(R.drawable.msg_addphoto, ki6.a0(null, null, 2131745073, new Object[0]), false);
                } else {
                    tfeVar.o(R.drawable.msg_addphoto, ki6.a0("UpdatePhotoForRest", null, 2131743266, new Object[0]), true);
                }
                privacyControlActivity.z0.setBackgroundDrawable(aje.L0(false));
                privacyControlActivity.z0.g(aje.p6, aje.o6);
                privacyControlActivity.y0 = new pa9(R.raw.camera_outline, nm.M(50.0f), nm.M(50.0f), false, null);
                privacyControlActivity.z0.e.setTranslationX(-nm.M(8.0f));
                privacyControlActivity.z0.e.setAnimation(privacyControlActivity.y0);
                view = privacyControlActivity.z0;
                break;
            case 7:
                privacyControlActivity.A0 = new cg0(privacyControlActivity.getParentActivity());
                privacyControlActivity.B0 = new zv2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.C0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.D0;
                    cg0 cg0Var = privacyControlActivity.A0;
                    if (photo != null) {
                        yt5 i4 = yt5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        cg0Var.m(i4, "50_50", null, b6f.h(i3).f());
                    } else {
                        yt5 e = yt5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        cg0Var.m(e, "50_50", null, b6f.h(i2).f());
                    }
                }
                privacyControlActivity.B0.addView(privacyControlActivity.A0, nqh.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.B0.k(ki6.M0(2131745853, null), false);
                privacyControlActivity.B0.getImageView().setVisibility(0);
                privacyControlActivity.B0.setBackgroundDrawable(aje.L0(false));
                zv2 zv2Var = privacyControlActivity.B0;
                int i5 = aje.j7;
                zv2Var.g(i5, i5);
                view = privacyControlActivity.B0;
                break;
            case 8:
                wieVar = ((e) privacyControlActivity).resourceProvider;
                view = new xfe(context, wieVar);
                break;
            case 9:
                wieVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new eva(context, wieVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                wieVar3 = ((e) privacyControlActivity).resourceProvider;
                v61 v61Var = new v61(wieVar3, context, true);
                v61Var.setRoundRadius(24);
                so2 so2Var = new so2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131746318, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(so2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                v61Var.i(spannableStringBuilder, false, true);
                v61Var.setOnClickListener(new fr8(this, (byte) 6));
                frameLayout.addView(v61Var, nqh.d(-1, 48.0f, yv7.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new ue9(view);
    }
}
