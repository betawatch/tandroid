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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ts8 extends qb9 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public ts8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = rc9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.g0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!uv2.r(i7).t(3)) {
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
        if (privacyControlActivity.H == 12 && privacyControlActivity.F0()) {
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
                iqb O0 = this.d.getMessagesController().O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    i += O0.participants_count;
                }
            }
        }
        return i;
    }

    @Override // vb9
    public final int b() {
        return this.d.w0;
    }

    @Override // vb9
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
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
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
        int i15 = rc9Var.f;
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
            pte pteVar = (pte) rc9Var.a;
            bwe.X(pteVar.getTextView(), ave.A6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.X) {
                String G = privacyControlActivity.L.size() != 0 ? rf6.G(E(this.d.L), "Users", new Object[0]) : rf6.M0(2131751084, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.I[privacyControlActivity2.N == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.L;
                    G = (arrayList == null || arrayList.isEmpty()) ? rf6.a0(null, null, 2131746313, new Object[0]) : rf6.a0(null, null, 2131746312, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.H != 10) {
                    boolean[] zArr = privacyControlActivity3.J;
                    byte b2 = privacyControlActivity3.N;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.L;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? rf6.a0(null, null, 2131746300, new Object[0]) : rf6.a0(null, null, 2131746299, G);
                    }
                }
                int i21 = this.d.H;
                if (i21 == 10) {
                    pteVar.c(rf6.M0(2131746282, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    pteVar.c(rf6.M0(2131754221, null), G, false, this.d.Y != -1);
                } else {
                    pteVar.c(rf6.M0(2131754222, null), G, false, this.d.Y != -1);
                }
                if (this.d.H == 12) {
                    pteVar.setEnabled(!r0.F0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.Y) {
                if (i == privacyControlActivity.g0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    pteVar.c(rf6.M0(2131746332, null), uv2.r(i2).t(3) ? rf6.M0(2131748415, null) : PrivacySettingsActivity.I0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.j0) {
                        pteVar.b(rf6.M0(privacyControlActivity.getUserConfig().p() ? 2131746346 : 2131746347, null), false);
                        bwe.X(pteVar.getTextView(), ave.h6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.M.size() != 0 ? rf6.G(E(this.d.M), "Users", new Object[0]) : rf6.M0(2131751084, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.J;
            byte b3 = privacyControlActivity4.N;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.M;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? rf6.a0(null, null, 2131746300, new Object[0]) : rf6.a0(null, null, 2131746299, G2);
            }
            int i22 = this.d.H;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                pteVar.c(rf6.M0(2131747892, null), G2, false, false);
            } else {
                pteVar.c(rf6.M0(2131747893, null), G2, false, false);
            }
            if (this.d.H == 12) {
                pteVar.setEnabled(!r0.F0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            hse hseVar = (hse) rc9Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.V) {
                hseVar.setText(rf6.M0(2131746283, null));
            } else {
                if (i == privacyControlActivity5.U) {
                    int i23 = privacyControlActivity5.H;
                    if (i23 == 10) {
                        String M0 = rf6.M0(2131746341, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        hseVar.setText(pm.S2(M0, -1, 0, new Runnable(this) { // from class: rs8
                            public final /* synthetic */ ts8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                ts8 ts8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ts8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = ts8Var.d;
                                        privacyControlActivity6.showDialog((sy0) sk.l(privacyControlActivity6.getParentActivity(), rf6.M0(2131751161, null), rf6.M0(2131751166, null), null, new ss8(ts8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).b);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        hseVar.setText(rf6.M0(2131746290, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    hseVar.setText(pm.I2(pm.S2(rf6.M0(2131746390, null), -1, 0, new Runnable(this) { // from class: rs8
                        public final /* synthetic */ ts8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            ts8 ts8Var = this.b;
                            switch (b5) {
                                case 0:
                                    ts8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = ts8Var.d;
                                    privacyControlActivity6.showDialog((sy0) sk.l(privacyControlActivity6.getParentActivity(), rf6.M0(2131751161, null), rf6.M0(2131751166, null), null, new ss8(ts8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).b);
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
                                hseVar.setText(rf6.M0(2131746320, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new q1((Object) this, (Object) concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) rf6.M0(2131746322, null)).append((CharSequence) "\n\n").append((CharSequence) rf6.M0(2131746319, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                hseVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            hseVar.setText(rf6.M0(2131746367, null));
                        } else if (i24 == 4) {
                            hseVar.setText(rf6.M0(2131746309, null));
                        } else if (i24 == 9) {
                            hseVar.setText(rf6.M0(2131746398, null));
                        } else if (i24 == 14) {
                            hseVar.setText(rf6.M0(2131746335, null));
                        } else if (i24 == 11) {
                            hseVar.setText(rf6.M0(2131746392, null));
                        } else if (i24 == 12) {
                            hseVar.setText(rf6.M0(2131746361, null));
                        } else if (i24 == 3) {
                            hseVar.setText(rf6.M0(2131746381, null));
                        } else if (i24 == 2) {
                            hseVar.setText(rf6.M0(2131742188, null));
                        } else if (i24 == 1) {
                            hseVar.setText(rf6.M0(2131742190, null));
                        } else {
                            hseVar.setText(rf6.M0(2131751608, null));
                        }
                    } else if (i == privacyControlActivity6.Z) {
                        int i25 = privacyControlActivity6.H;
                        if (i25 == 6) {
                            hseVar.setText(rf6.M0(2131746321, null));
                        } else if (i25 == 5) {
                            hseVar.setText(rf6.M0(2131746366, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.N;
                            if (b5 == 2) {
                                hseVar.setText(pm.X2(rf6.M0(2131746306, null)));
                            } else if (b5 == 0) {
                                hseVar.setText(pm.X2(rf6.M0(2131746308, null)));
                            } else {
                                hseVar.setText(rf6.M0(2131746307, null));
                            }
                        } else if (i25 == 3) {
                            hseVar.setText(rf6.M0(2131751606, null));
                        } else if (i25 == 9) {
                            hseVar.setText(rf6.M0(2131746399, null));
                        } else if (i25 == 14) {
                            hseVar.setText(rf6.M0(2131746336, null));
                        } else if (i25 == 11) {
                            hseVar.setText(rf6.M0(2131746391, null));
                        } else if (i25 == 2) {
                            hseVar.setText(rf6.M0(2131751609, null));
                        } else if (i25 == 1) {
                            hseVar.setText(rf6.M0(2131751604, null));
                        } else if (i25 == 12) {
                            hseVar.setText(rf6.M0(2131751605, null));
                        } else if (i25 == 8) {
                            hseVar.setText(rf6.M0(2131746289, null));
                        } else if (i25 == 10) {
                            hseVar.setText(rf6.M0(2131746280, null));
                        } else {
                            hseVar.setText(rf6.M0(2131751603, null));
                        }
                    } else if (i == privacyControlActivity6.e0) {
                        hseVar.setText(rf6.M0(2131746798, null));
                    } else if (i == privacyControlActivity6.i0) {
                        hseVar.setText(rf6.M0(2131748954, null));
                    } else if (i == privacyControlActivity6.k0) {
                        hseVar.setText(rf6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746344 : 2131746345, null));
                    } else if (i == privacyControlActivity6.o0) {
                        float f = privacyControlActivity6.getMessagesController().r4.a2.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        hseVar.setText(rf6.a0(null, null, 2131746278, fc.R0(this.d.getMessagesController().r4.a2.f()), String.valueOf(((int) (((privacyControlActivity7.Q * f) / 1000.0d) * privacyControlActivity7.getMessagesController().r4.K3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.p0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        fn2 fn2Var = new fn2(R.drawable.msg_input_gift, 0);
                        fn2Var.L = 0.583f;
                        fn2Var.M = 0.583f;
                        spannableString2.setSpan(fn2Var, 0, 1, 33);
                        hseVar.setText(rf6.V(null, null, 2131746359, spannableString2));
                    } else if (i == privacyControlActivity6.v0) {
                        hseVar.setText(rf6.M0(2131746355, null));
                    }
                }
            }
            bwe.h(ave.U6, null, hseVar);
            return;
        }
        if (i15 == 2) {
            xi5 xi5Var = (xi5) rc9Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.S) {
                if (i == privacyControlActivity8.W) {
                    if (privacyControlActivity8.H == 10) {
                        xi5Var.setText(rf6.M0(2131746281, null));
                        return;
                    } else {
                        xi5Var.setText(rf6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.f0) {
                    xi5Var.setText(rf6.M0(2131746331, null));
                    return;
                }
                if (i == privacyControlActivity8.a0) {
                    xi5Var.setText(rf6.M0(2131746317, null));
                    return;
                }
                if (i == privacyControlActivity8.m0) {
                    xi5Var.setText(rf6.M0(2131746279, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    xi5Var.setText(rf6.M0(2131746356, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.H;
            if (i26 == 6) {
                xi5Var.setText(rf6.M0(2131746318, null));
                return;
            }
            if (i26 == 5) {
                xi5Var.setText(rf6.M0(2131746363, null));
                return;
            }
            if (i26 == 4) {
                xi5Var.setText(rf6.M0(2131746305, null));
                return;
            }
            if (i26 == 9) {
                xi5Var.setText(rf6.M0(2131746397, null));
                return;
            }
            if (i26 == 14) {
                xi5Var.setText(rf6.M0(2131746334, null));
                return;
            }
            if (i26 == 3) {
                xi5Var.setText(rf6.M0(2131747286, null));
                return;
            }
            if (i26 == 2) {
                xi5Var.setText(rf6.M0(2131742189, null));
                return;
            }
            if (i26 == 1) {
                xi5Var.setText(rf6.M0(2131742191, null));
                return;
            }
            if (i26 == 8) {
                xi5Var.setText(rf6.M0(2131746287, null));
                return;
            }
            if (i26 == 10) {
                xi5Var.setText(rf6.M0(2131746340, null));
                return;
            }
            if (i26 == 11) {
                xi5Var.setText(rf6.M0(2131746387, null));
                return;
            } else if (i26 == 12) {
                xi5Var.setText(rf6.M0(2131746358, null));
                return;
            } else {
                xi5Var.setText(rf6.M0(2131748648, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    hqa hqaVar = (hqa) rc9Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = hqa.a(new int[]{1, 10, 50, 100, ws7.d3, ws7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().r4.Z1.f());
                        kv7 kv7Var = new kv7(this, (byte) 25);
                        gqa gqaVar = new gqa();
                        gqaVar.c = a;
                        gqaVar.d = (byte) 20;
                        gqaVar.e = kv7Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        hqaVar.d((int) Utilities.k(privacyControlActivity9.Q, privacyControlActivity9.getMessagesController().r4.Z1.f(), 1L), gqaVar, new ss8(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            vre vreVar = (vre) rc9Var.a;
            vreVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                vreVar.f(rf6.M0(2131748955, null), this.d.G0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                vreVar.f(rf6.M0(2131746360, null), this.d.I0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.q0) {
                vreVar.f(rf6.M0(2131746351, null), this.d.K0, true);
                if (!this.d.getUserConfig().p() && this.d.K0) {
                    i16 = R.drawable.permission_locked;
                }
                vreVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                vreVar.f(rf6.M0(2131746354, null), this.d.M0, true);
                if (!this.d.getUserConfig().p() && this.d.M0) {
                    i17 = R.drawable.permission_locked;
                }
                vreVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.s0) {
                vreVar.f(rf6.M0(2131746352, null), this.d.O0, true);
                if (!this.d.getUserConfig().p() && this.d.O0) {
                    i18 = R.drawable.permission_locked;
                }
                vreVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.t0) {
                vreVar.f(rf6.M0(2131746357, null), this.d.Q0, true);
                if (!this.d.getUserConfig().p() && this.d.Q0) {
                    i19 = R.drawable.permission_locked;
                }
                vreVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.u0) {
                vreVar.f(rf6.M0(2131746353, null), this.d.S0, false);
                if (!this.d.getUserConfig().p() && this.d.S0) {
                    i20 = R.drawable.permission_locked;
                }
                vreVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        h79 h79Var = (h79) rc9Var.a;
        h79Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.T) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.l0) {
                        if (i == privacyControlActivity12.c0) {
                            h79Var.c(rf6.M0(2131748665, null), this.d.O == 1, false);
                        } else if (i == privacyControlActivity12.b0) {
                            h79Var.c(rf6.M0(2131748655, null), this.d.O == 0, true);
                        }
                        if (this.d.H != 12) {
                            h79Var.b(null, !r0.F0());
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
                h79Var.c(rf6.M0(2131747285, null), this.d.N == 0, true);
            } else {
                h79Var.c(rf6.M0(2131748655, null), this.d.N == 0, true);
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
                    String M02 = rf6.M0(2131747290, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.N == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    h79Var.c(M02, z, (i10 == -1 && this.d.l0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = rf6.M0(2131746342, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.N == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    h79Var.c(M03, z2, (i9 == -1 && this.d.l0 == -1) ? false : true);
                } else {
                    String M04 = rf6.M0(2131748665, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.N == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    h79Var.c(M04, z3, (i8 == -1 && this.d.l0 == -1) ? false : true);
                }
            }
            h79Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.H;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.l0;
            int i28 = privacyControlActivity13.H;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    h79Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                h79Var.c(rf6.M0(2131746284, null), this.d.N == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.H == 10) {
                        if (!privacyControlActivity18.getMessagesController().r4.F2.f) {
                        }
                    }
                    if (this.d.H != 3) {
                        h79Var.c(rf6.M0(2131747283, null), this.d.N == 1, false);
                    } else {
                        h79Var.c(rf6.M0(2131748652, null), this.d.N == 1, false);
                    }
                }
                h79Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.H != 3) {
                }
            }
        }
        if (this.d.H != 12) {
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        wue wueVar;
        wue wueVar2;
        wue wueVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                pte pteVar = new pte(context);
                pteVar.setCanDisable(true);
                view = pteVar;
                break;
            case 1:
                view = new hse(context);
                break;
            case 2:
                view = new xi5(context);
                break;
            case 3:
                view = new h79(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new iga(context, (dd8) null);
                break;
            case 6:
                rre rreVar = new rre(privacyControlActivity.getParentActivity());
                privacyControlActivity.z0 = rreVar;
                if (privacyControlActivity.C0 == null) {
                    rreVar.o(R.drawable.msg_addphoto, rf6.a0(null, null, 2131745040, new Object[0]), false);
                } else {
                    rreVar.o(R.drawable.msg_addphoto, rf6.a0("UpdatePhotoForRest", null, 2131743230, new Object[0]), true);
                }
                privacyControlActivity.z0.setBackgroundDrawable(ave.L0(false));
                privacyControlActivity.z0.g(ave.p6, ave.o6);
                privacyControlActivity.y0 = new a79(R.raw.camera_outline, pm.M(50.0f), pm.M(50.0f), false, null);
                privacyControlActivity.z0.e.setTranslationX(-pm.M(8.0f));
                privacyControlActivity.z0.e.setAnimation(privacyControlActivity.y0);
                view = privacyControlActivity.z0;
                break;
            case 7:
                privacyControlActivity.A0 = new wf0(privacyControlActivity.getParentActivity());
                privacyControlActivity.B0 = new lu2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.C0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.D0;
                    wf0 wf0Var = privacyControlActivity.A0;
                    if (photo != null) {
                        tq5 j = tq5.j(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        wf0Var.n(j, "50_50", null, zhf.h(i3).f());
                    } else {
                        tq5 e = tq5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        wf0Var.n(e, "50_50", null, zhf.h(i2).f());
                    }
                }
                privacyControlActivity.B0.addView(privacyControlActivity.A0, g2i.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.B0.k(rf6.M0(2131745820, null), false);
                privacyControlActivity.B0.getImageView().setVisibility(0);
                privacyControlActivity.B0.setBackgroundDrawable(ave.L0(false));
                lu2 lu2Var = privacyControlActivity.B0;
                int i4 = ave.j7;
                lu2Var.g(i4, i4);
                view = privacyControlActivity.B0;
                break;
            case 8:
                wueVar = ((e) privacyControlActivity).resourceProvider;
                view = new vre(context, wueVar);
                break;
            case 9:
                wueVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new hqa(context, wueVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                wueVar3 = ((e) privacyControlActivity).resourceProvider;
                k61 k61Var = new k61(wueVar3, context, true);
                k61Var.setRoundRadius(24);
                fn2 fn2Var = new fn2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131746285, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                k61Var.i(spannableStringBuilder, false, true);
                k61Var.setOnClickListener(new bo8(this, (byte) 6));
                frameLayout.addView(k61Var, g2i.d(-1, 48.0f, ws7.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new bb9(view);
    }
}
