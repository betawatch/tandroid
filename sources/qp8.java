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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qp8 extends z79 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public qp8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = z89Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.g0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!wu2.r(i7).t(3)) {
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
                jlb O0 = this.d.getMessagesController().O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    i += O0.participants_count;
                }
            }
        }
        return i;
    }

    @Override // d89
    public final int b() {
        return this.d.w0;
    }

    @Override // d89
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
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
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
        int i15 = z89Var.f;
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
            tte tteVar = (tte) z89Var.a;
            fwe.X(tteVar.getTextView(), eve.A6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.X) {
                String G = privacyControlActivity.L.size() != 0 ? md6.G(E(this.d.L), "Users", new Object[0]) : md6.M0(2131751084, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.I[privacyControlActivity2.N == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.L;
                    G = (arrayList == null || arrayList.isEmpty()) ? md6.a0(null, null, 2131746313, new Object[0]) : md6.a0(null, null, 2131746312, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.H != 10) {
                    boolean[] zArr = privacyControlActivity3.J;
                    byte b2 = privacyControlActivity3.N;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.L;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? md6.a0(null, null, 2131746300, new Object[0]) : md6.a0(null, null, 2131746299, G);
                    }
                }
                int i21 = this.d.H;
                if (i21 == 10) {
                    tteVar.c(md6.M0(2131746282, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    tteVar.c(md6.M0(2131754221, null), G, false, this.d.Y != -1);
                } else {
                    tteVar.c(md6.M0(2131754222, null), G, false, this.d.Y != -1);
                }
                if (this.d.H == 12) {
                    tteVar.setEnabled(!r0.G0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.Y) {
                if (i == privacyControlActivity.g0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    tteVar.c(md6.M0(2131746332, null), wu2.r(i2).t(3) ? md6.M0(2131748415, null) : PrivacySettingsActivity.I0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.j0) {
                        tteVar.b(md6.M0(privacyControlActivity.getUserConfig().p() ? 2131746346 : 2131746347, null), false);
                        fwe.X(tteVar.getTextView(), eve.h6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.M.size() != 0 ? md6.G(E(this.d.M), "Users", new Object[0]) : md6.M0(2131751084, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.J;
            byte b3 = privacyControlActivity4.N;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.M;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? md6.a0(null, null, 2131746300, new Object[0]) : md6.a0(null, null, 2131746299, G2);
            }
            int i22 = this.d.H;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                tteVar.c(md6.M0(2131747892, null), G2, false, false);
            } else {
                tteVar.c(md6.M0(2131747893, null), G2, false, false);
            }
            if (this.d.H == 12) {
                tteVar.setEnabled(!r0.G0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            mse mseVar = (mse) z89Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.V) {
                mseVar.setText(md6.M0(2131746283, null));
            } else {
                if (i == privacyControlActivity5.U) {
                    int i23 = privacyControlActivity5.H;
                    if (i23 == 10) {
                        String M0 = md6.M0(2131746341, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        mseVar.setText(pm.S2(M0, -1, 0, new Runnable(this) { // from class: op8
                            public final /* synthetic */ qp8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                qp8 qp8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        qp8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = qp8Var.d;
                                        privacyControlActivity6.showDialog((ny0) sk.l(privacyControlActivity6.getParentActivity(), md6.M0(2131751161, null), md6.M0(2131751166, null), null, new pp8(qp8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        mseVar.setText(md6.M0(2131746290, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    mseVar.setText(pm.I2(pm.S2(md6.M0(2131746390, null), -1, 0, new Runnable(this) { // from class: op8
                        public final /* synthetic */ qp8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            qp8 qp8Var = this.b;
                            switch (b5) {
                                case 0:
                                    qp8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = qp8Var.d;
                                    privacyControlActivity6.showDialog((ny0) sk.l(privacyControlActivity6.getParentActivity(), md6.M0(2131751161, null), md6.M0(2131751166, null), null, new pp8(qp8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).a);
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
                                mseVar.setText(md6.M0(2131746320, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new q1((Object) this, (Object) concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) md6.M0(2131746322, null)).append((CharSequence) "\n\n").append((CharSequence) md6.M0(2131746319, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                mseVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            mseVar.setText(md6.M0(2131746367, null));
                        } else if (i24 == 4) {
                            mseVar.setText(md6.M0(2131746309, null));
                        } else if (i24 == 9) {
                            mseVar.setText(md6.M0(2131746398, null));
                        } else if (i24 == 14) {
                            mseVar.setText(md6.M0(2131746335, null));
                        } else if (i24 == 11) {
                            mseVar.setText(md6.M0(2131746392, null));
                        } else if (i24 == 12) {
                            mseVar.setText(md6.M0(2131746361, null));
                        } else if (i24 == 3) {
                            mseVar.setText(md6.M0(2131746381, null));
                        } else if (i24 == 2) {
                            mseVar.setText(md6.M0(2131742126, null));
                        } else if (i24 == 1) {
                            mseVar.setText(md6.M0(2131742128, null));
                        } else {
                            mseVar.setText(md6.M0(2131751608, null));
                        }
                    } else if (i == privacyControlActivity6.Z) {
                        int i25 = privacyControlActivity6.H;
                        if (i25 == 6) {
                            mseVar.setText(md6.M0(2131746321, null));
                        } else if (i25 == 5) {
                            mseVar.setText(md6.M0(2131746366, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.N;
                            if (b5 == 2) {
                                mseVar.setText(pm.X2(md6.M0(2131746306, null)));
                            } else if (b5 == 0) {
                                mseVar.setText(pm.X2(md6.M0(2131746308, null)));
                            } else {
                                mseVar.setText(md6.M0(2131746307, null));
                            }
                        } else if (i25 == 3) {
                            mseVar.setText(md6.M0(2131751606, null));
                        } else if (i25 == 9) {
                            mseVar.setText(md6.M0(2131746399, null));
                        } else if (i25 == 14) {
                            mseVar.setText(md6.M0(2131746336, null));
                        } else if (i25 == 11) {
                            mseVar.setText(md6.M0(2131746391, null));
                        } else if (i25 == 2) {
                            mseVar.setText(md6.M0(2131751609, null));
                        } else if (i25 == 1) {
                            mseVar.setText(md6.M0(2131751604, null));
                        } else if (i25 == 12) {
                            mseVar.setText(md6.M0(2131751605, null));
                        } else if (i25 == 8) {
                            mseVar.setText(md6.M0(2131746289, null));
                        } else if (i25 == 10) {
                            mseVar.setText(md6.M0(2131746280, null));
                        } else {
                            mseVar.setText(md6.M0(2131751603, null));
                        }
                    } else if (i == privacyControlActivity6.e0) {
                        mseVar.setText(md6.M0(2131746798, null));
                    } else if (i == privacyControlActivity6.i0) {
                        mseVar.setText(md6.M0(2131748954, null));
                    } else if (i == privacyControlActivity6.k0) {
                        mseVar.setText(md6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746344 : 2131746345, null));
                    } else if (i == privacyControlActivity6.o0) {
                        float f = privacyControlActivity6.getMessagesController().r4.a2.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        mseVar.setText(md6.a0(null, null, 2131746278, fc.R0(this.d.getMessagesController().r4.a2.f()), String.valueOf(((int) (((privacyControlActivity7.Q * f) / 1000.0d) * privacyControlActivity7.getMessagesController().r4.K3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.p0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        jm2 jm2Var = new jm2(R.drawable.msg_input_gift, 0);
                        jm2Var.L = 0.583f;
                        jm2Var.M = 0.583f;
                        spannableString2.setSpan(jm2Var, 0, 1, 33);
                        mseVar.setText(md6.V(null, null, 2131746359, spannableString2));
                    } else if (i == privacyControlActivity6.v0) {
                        mseVar.setText(md6.M0(2131746355, null));
                    }
                }
            }
            fwe.h(eve.U6, null, mseVar);
            return;
        }
        if (i15 == 2) {
            bh5 bh5Var = (bh5) z89Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.S) {
                if (i == privacyControlActivity8.W) {
                    if (privacyControlActivity8.H == 10) {
                        bh5Var.setText(md6.M0(2131746281, null));
                        return;
                    } else {
                        bh5Var.setText(md6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.f0) {
                    bh5Var.setText(md6.M0(2131746331, null));
                    return;
                }
                if (i == privacyControlActivity8.a0) {
                    bh5Var.setText(md6.M0(2131746317, null));
                    return;
                }
                if (i == privacyControlActivity8.m0) {
                    bh5Var.setText(md6.M0(2131746279, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    bh5Var.setText(md6.M0(2131746356, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.H;
            if (i26 == 6) {
                bh5Var.setText(md6.M0(2131746318, null));
                return;
            }
            if (i26 == 5) {
                bh5Var.setText(md6.M0(2131746363, null));
                return;
            }
            if (i26 == 4) {
                bh5Var.setText(md6.M0(2131746305, null));
                return;
            }
            if (i26 == 9) {
                bh5Var.setText(md6.M0(2131746397, null));
                return;
            }
            if (i26 == 14) {
                bh5Var.setText(md6.M0(2131746334, null));
                return;
            }
            if (i26 == 3) {
                bh5Var.setText(md6.M0(2131747286, null));
                return;
            }
            if (i26 == 2) {
                bh5Var.setText(md6.M0(2131742127, null));
                return;
            }
            if (i26 == 1) {
                bh5Var.setText(md6.M0(2131742129, null));
                return;
            }
            if (i26 == 8) {
                bh5Var.setText(md6.M0(2131746287, null));
                return;
            }
            if (i26 == 10) {
                bh5Var.setText(md6.M0(2131746340, null));
                return;
            }
            if (i26 == 11) {
                bh5Var.setText(md6.M0(2131746387, null));
                return;
            } else if (i26 == 12) {
                bh5Var.setText(md6.M0(2131746358, null));
                return;
            } else {
                bh5Var.setText(md6.M0(2131748648, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    lla llaVar = (lla) z89Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = lla.a(new int[]{1, 10, 50, 100, jq7.d3, jq7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().r4.Z1.f());
                        ws7 ws7Var = new ws7(this, (byte) 25);
                        kla klaVar = new kla();
                        klaVar.c = a;
                        klaVar.d = (byte) 20;
                        klaVar.e = ws7Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        llaVar.d((int) Utilities.k(privacyControlActivity9.Q, privacyControlActivity9.getMessagesController().r4.Z1.f(), 1L), klaVar, new pp8(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            ase aseVar = (ase) z89Var.a;
            aseVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                aseVar.f(md6.M0(2131748955, null), this.d.G0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                aseVar.f(md6.M0(2131746360, null), this.d.I0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.q0) {
                aseVar.f(md6.M0(2131746351, null), this.d.K0, true);
                if (!this.d.getUserConfig().p() && this.d.K0) {
                    i16 = R.drawable.permission_locked;
                }
                aseVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                aseVar.f(md6.M0(2131746354, null), this.d.M0, true);
                if (!this.d.getUserConfig().p() && this.d.M0) {
                    i17 = R.drawable.permission_locked;
                }
                aseVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.s0) {
                aseVar.f(md6.M0(2131746352, null), this.d.O0, true);
                if (!this.d.getUserConfig().p() && this.d.O0) {
                    i18 = R.drawable.permission_locked;
                }
                aseVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.t0) {
                aseVar.f(md6.M0(2131746357, null), this.d.Q0, true);
                if (!this.d.getUserConfig().p() && this.d.Q0) {
                    i19 = R.drawable.permission_locked;
                }
                aseVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.u0) {
                aseVar.f(md6.M0(2131746353, null), this.d.S0, false);
                if (!this.d.getUserConfig().p() && this.d.S0) {
                    i20 = R.drawable.permission_locked;
                }
                aseVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        t39 t39Var = (t39) z89Var.a;
        t39Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.T) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.l0) {
                        if (i == privacyControlActivity12.c0) {
                            t39Var.c(md6.M0(2131748665, null), this.d.O == 1, false);
                        } else if (i == privacyControlActivity12.b0) {
                            t39Var.c(md6.M0(2131748655, null), this.d.O == 0, true);
                        }
                        if (this.d.H != 12) {
                            t39Var.b(null, !r0.G0());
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
                t39Var.c(md6.M0(2131747285, null), this.d.N == 0, true);
            } else {
                t39Var.c(md6.M0(2131748655, null), this.d.N == 0, true);
            }
        } else if (i == privacyControlActivity13.T) {
            if (privacyControlActivity13.H != 8 || privacyControlActivity13.getUserConfig().p()) {
                PrivacyControlActivity privacyControlActivity14 = this.d;
                if (privacyControlActivity14.H == 10) {
                    if (!privacyControlActivity14.getMessagesController().r4.F2.f) {
                    }
                }
                i7 = this.d.H;
                if (i7 != 3) {
                    String M02 = md6.M0(2131747290, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.N == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    t39Var.c(M02, z, (i10 == -1 && this.d.l0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = md6.M0(2131746342, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.N == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    t39Var.c(M03, z2, (i9 == -1 && this.d.l0 == -1) ? false : true);
                } else {
                    String M04 = md6.M0(2131748665, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.N == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    t39Var.c(M04, z3, (i8 == -1 && this.d.l0 == -1) ? false : true);
                }
            }
            t39Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.H;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.l0;
            int i28 = privacyControlActivity13.H;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    t39Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                t39Var.c(md6.M0(2131746284, null), this.d.N == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.H == 10) {
                        if (!privacyControlActivity18.getMessagesController().r4.F2.f) {
                        }
                    }
                    if (this.d.H != 3) {
                        t39Var.c(md6.M0(2131747283, null), this.d.N == 1, false);
                    } else {
                        t39Var.c(md6.M0(2131748652, null), this.d.N == 1, false);
                    }
                }
                t39Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.H != 3) {
                }
            }
        }
        if (this.d.H != 12) {
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        ave aveVar;
        ave aveVar2;
        ave aveVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                tte tteVar = new tte(context);
                tteVar.setCanDisable(true);
                view = tteVar;
                break;
            case 1:
                view = new mse(context);
                break;
            case 2:
                view = new bh5(context);
                break;
            case 3:
                view = new t39(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new uba(context, (s98) null);
                break;
            case 6:
                wre wreVar = new wre(privacyControlActivity.getParentActivity());
                privacyControlActivity.z0 = wreVar;
                if (privacyControlActivity.C0 == null) {
                    wreVar.o(R.drawable.msg_addphoto, md6.a0(null, null, 2131745040, new Object[0]), false);
                } else {
                    wreVar.o(R.drawable.msg_addphoto, md6.a0("UpdatePhotoForRest", null, 2131743168, new Object[0]), true);
                }
                privacyControlActivity.z0.setBackgroundDrawable(eve.L0(false));
                privacyControlActivity.z0.g(eve.p6, eve.o6);
                privacyControlActivity.y0 = new n39(R.raw.camera_outline, pm.M(50.0f), pm.M(50.0f), false, null);
                privacyControlActivity.z0.e.setTranslationX(-pm.M(8.0f));
                privacyControlActivity.z0.e.setAnimation(privacyControlActivity.y0);
                view = privacyControlActivity.z0;
                break;
            case 7:
                privacyControlActivity.A0 = new vf0(privacyControlActivity.getParentActivity());
                privacyControlActivity.B0 = new nt2(this, privacyControlActivity.getParentActivity());
                qnc qncVar = privacyControlActivity.C0;
                if (qncVar != null) {
                    TLRPC.Photo photo = privacyControlActivity.D0;
                    vf0 vf0Var = privacyControlActivity.A0;
                    if (photo != null) {
                        vo5 h = vo5.h(qncVar, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        vf0Var.m(h, "50_50", null, yhf.h(i3).f());
                    } else {
                        vo5 e = vo5.e(qncVar.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        vf0Var.m(e, "50_50", null, yhf.h(i2).f());
                    }
                }
                privacyControlActivity.B0.addView(privacyControlActivity.A0, f2i.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.B0.k(md6.M0(2131745820, null), false);
                privacyControlActivity.B0.getImageView().setVisibility(0);
                privacyControlActivity.B0.setBackgroundDrawable(eve.L0(false));
                nt2 nt2Var = privacyControlActivity.B0;
                int i4 = eve.j7;
                nt2Var.g(i4, i4);
                view = privacyControlActivity.B0;
                break;
            case 8:
                aveVar = ((e) privacyControlActivity).resourceProvider;
                view = new ase(context, aveVar);
                break;
            case 9:
                aveVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new lla(context, aveVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                aveVar3 = ((e) privacyControlActivity).resourceProvider;
                e61 e61Var = new e61(aveVar3, context, true);
                e61Var.setRoundRadius(24);
                jm2 jm2Var = new jm2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131746285, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                e61Var.i(spannableStringBuilder, false, true);
                e61Var.setOnClickListener(new cl8(this, (byte) 6));
                frameLayout.addView(e61Var, f2i.d(-1, 48.0f, jq7.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new k79(view);
    }
}
