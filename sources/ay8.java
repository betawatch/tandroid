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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ay8 extends ai9 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public ay8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = cj9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.d0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!yx2.r(i7).t(3)) {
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

    @Override // gi9
    public final int b() {
        return this.d.t0;
    }

    @Override // gi9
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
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
        int i15 = cj9Var.f;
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
            fzb fzbVar = (fzb) cj9Var.a;
            r1c.X(fzbVar.getTextView(), p0c.A6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.U) {
                String G = privacyControlActivity.I.size() != 0 ? wi6.G(E(this.d.I), "Users", new Object[0]) : wi6.M0(2131751117, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.F[privacyControlActivity2.K == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.I;
                    G = (arrayList == null || arrayList.isEmpty()) ? wi6.a0(null, null, 2131746374, new Object[0]) : wi6.a0(null, null, 2131746373, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.E != 10) {
                    boolean[] zArr = privacyControlActivity3.G;
                    byte b2 = privacyControlActivity3.K;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.I;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? wi6.a0(null, null, 2131746361, new Object[0]) : wi6.a0(null, null, 2131746360, G);
                    }
                }
                int i21 = this.d.E;
                if (i21 == 10) {
                    fzbVar.c(wi6.M0(2131746343, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    fzbVar.c(wi6.M0(2131754253, null), G, false, this.d.V != -1);
                } else {
                    fzbVar.c(wi6.M0(2131754254, null), G, false, this.d.V != -1);
                }
                if (this.d.E == 12) {
                    fzbVar.setEnabled(!r0.z0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.V) {
                if (i == privacyControlActivity.d0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    fzbVar.c(wi6.M0(2131746393, null), yx2.r(i2).t(3) ? wi6.M0(2131748448, null) : PrivacySettingsActivity.B0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.g0) {
                        fzbVar.b(wi6.M0(privacyControlActivity.getUserConfig().p() ? 2131746407 : 2131746408, null), false);
                        r1c.X(fzbVar.getTextView(), p0c.h6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.J.size() != 0 ? wi6.G(E(this.d.J), "Users", new Object[0]) : wi6.M0(2131751117, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.G;
            byte b3 = privacyControlActivity4.K;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.J;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? wi6.a0(null, null, 2131746361, new Object[0]) : wi6.a0(null, null, 2131746360, G2);
            }
            int i22 = this.d.E;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                fzbVar.c(wi6.M0(2131747953, null), G2, false, false);
            } else {
                fzbVar.c(wi6.M0(2131747954, null), G2, false, false);
            }
            if (this.d.E == 12) {
                fzbVar.setEnabled(!r0.z0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            wxb wxbVar = (wxb) cj9Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.S) {
                wxbVar.setText(wi6.M0(2131746344, null));
            } else {
                if (i == privacyControlActivity5.R) {
                    int i23 = privacyControlActivity5.E;
                    if (i23 == 10) {
                        String M0 = wi6.M0(2131746402, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        wxbVar.setText(bm.R2(M0, -1, 0, new Runnable(this) { // from class: yx8
                            public final /* synthetic */ ay8 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                ay8 ay8Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ay8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = ay8Var.d;
                                        privacyControlActivity6.showDialog((ry0) dk.l(privacyControlActivity6.getParentActivity(), wi6.M0(2131751194, null), wi6.M0(2131751199, null), null, new zx8(ay8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).b);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        wxbVar.setText(wi6.M0(2131746351, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    wxbVar.setText(bm.H2(bm.R2(wi6.M0(2131746451, null), -1, 0, new Runnable(this) { // from class: yx8
                        public final /* synthetic */ ay8 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            ay8 ay8Var = this.b;
                            switch (b5) {
                                case 0:
                                    ay8Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = ay8Var.d;
                                    privacyControlActivity6.showDialog((ry0) dk.l(privacyControlActivity6.getParentActivity(), wi6.M0(2131751194, null), wi6.M0(2131751199, null), null, new zx8(ay8Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).b);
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
                                wxbVar.setText(wi6.M0(2131746381, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new r1((Object) this, (Object) concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) wi6.M0(2131746383, null)).append((CharSequence) "\n\n").append((CharSequence) wi6.M0(2131746380, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                wxbVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            wxbVar.setText(wi6.M0(2131746428, null));
                        } else if (i24 == 4) {
                            wxbVar.setText(wi6.M0(2131746370, null));
                        } else if (i24 == 9) {
                            wxbVar.setText(wi6.M0(2131746459, null));
                        } else if (i24 == 14) {
                            wxbVar.setText(wi6.M0(2131746396, null));
                        } else if (i24 == 11) {
                            wxbVar.setText(wi6.M0(2131746453, null));
                        } else if (i24 == 12) {
                            wxbVar.setText(wi6.M0(2131746422, null));
                        } else if (i24 == 3) {
                            wxbVar.setText(wi6.M0(2131746442, null));
                        } else if (i24 == 2) {
                            wxbVar.setText(wi6.M0(2131742253, null));
                        } else if (i24 == 1) {
                            wxbVar.setText(wi6.M0(2131742255, null));
                        } else {
                            wxbVar.setText(wi6.M0(2131751641, null));
                        }
                    } else if (i == privacyControlActivity6.W) {
                        int i25 = privacyControlActivity6.E;
                        if (i25 == 6) {
                            wxbVar.setText(wi6.M0(2131746382, null));
                        } else if (i25 == 5) {
                            wxbVar.setText(wi6.M0(2131746427, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.K;
                            if (b5 == 2) {
                                wxbVar.setText(bm.W2(wi6.M0(2131746367, null)));
                            } else if (b5 == 0) {
                                wxbVar.setText(bm.W2(wi6.M0(2131746369, null)));
                            } else {
                                wxbVar.setText(wi6.M0(2131746368, null));
                            }
                        } else if (i25 == 3) {
                            wxbVar.setText(wi6.M0(2131751639, null));
                        } else if (i25 == 9) {
                            wxbVar.setText(wi6.M0(2131746460, null));
                        } else if (i25 == 14) {
                            wxbVar.setText(wi6.M0(2131746397, null));
                        } else if (i25 == 11) {
                            wxbVar.setText(wi6.M0(2131746452, null));
                        } else if (i25 == 2) {
                            wxbVar.setText(wi6.M0(2131751642, null));
                        } else if (i25 == 1) {
                            wxbVar.setText(wi6.M0(2131751637, null));
                        } else if (i25 == 12) {
                            wxbVar.setText(wi6.M0(2131751638, null));
                        } else if (i25 == 8) {
                            wxbVar.setText(wi6.M0(2131746350, null));
                        } else if (i25 == 10) {
                            wxbVar.setText(wi6.M0(2131746341, null));
                        } else {
                            wxbVar.setText(wi6.M0(2131751636, null));
                        }
                    } else if (i == privacyControlActivity6.b0) {
                        wxbVar.setText(wi6.M0(2131746859, null));
                    } else if (i == privacyControlActivity6.f0) {
                        wxbVar.setText(wi6.M0(2131748984, null));
                    } else if (i == privacyControlActivity6.h0) {
                        wxbVar.setText(wi6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746405 : 2131746406, null));
                    } else if (i == privacyControlActivity6.l0) {
                        float f = privacyControlActivity6.getMessagesController().n4.X1.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        wxbVar.setText(wi6.a0(null, null, 2131746339, fc.K0(this.d.getMessagesController().n4.X1.f()), String.valueOf(((int) (((privacyControlActivity7.N * f) / 1000.0d) * privacyControlActivity7.getMessagesController().n4.H3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.m0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        gp2 gp2Var = new gp2(R.drawable.msg_input_gift, 0);
                        gp2Var.I = 0.583f;
                        gp2Var.J = 0.583f;
                        spannableString2.setSpan(gp2Var, 0, 1, 33);
                        wxbVar.setText(wi6.V(null, null, 2131746420, spannableString2));
                    } else if (i == privacyControlActivity6.s0) {
                        wxbVar.setText(wi6.M0(2131746416, null));
                    }
                }
            }
            r1c.h(p0c.U6, null, wxbVar);
            return;
        }
        if (i15 == 2) {
            jm5 jm5Var = (jm5) cj9Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.P) {
                if (i == privacyControlActivity8.T) {
                    if (privacyControlActivity8.E == 10) {
                        jm5Var.setText(wi6.M0(2131746342, null));
                        return;
                    } else {
                        jm5Var.setText(wi6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.c0) {
                    jm5Var.setText(wi6.M0(2131746392, null));
                    return;
                }
                if (i == privacyControlActivity8.X) {
                    jm5Var.setText(wi6.M0(2131746378, null));
                    return;
                }
                if (i == privacyControlActivity8.j0) {
                    jm5Var.setText(wi6.M0(2131746340, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    jm5Var.setText(wi6.M0(2131746417, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.E;
            if (i26 == 6) {
                jm5Var.setText(wi6.M0(2131746379, null));
                return;
            }
            if (i26 == 5) {
                jm5Var.setText(wi6.M0(2131746424, null));
                return;
            }
            if (i26 == 4) {
                jm5Var.setText(wi6.M0(2131746366, null));
                return;
            }
            if (i26 == 9) {
                jm5Var.setText(wi6.M0(2131746458, null));
                return;
            }
            if (i26 == 14) {
                jm5Var.setText(wi6.M0(2131746395, null));
                return;
            }
            if (i26 == 3) {
                jm5Var.setText(wi6.M0(2131747347, null));
                return;
            }
            if (i26 == 2) {
                jm5Var.setText(wi6.M0(2131742254, null));
                return;
            }
            if (i26 == 1) {
                jm5Var.setText(wi6.M0(2131742256, null));
                return;
            }
            if (i26 == 8) {
                jm5Var.setText(wi6.M0(2131746348, null));
                return;
            }
            if (i26 == 10) {
                jm5Var.setText(wi6.M0(2131746401, null));
                return;
            }
            if (i26 == 11) {
                jm5Var.setText(wi6.M0(2131746448, null));
                return;
            } else if (i26 == 12) {
                jm5Var.setText(wi6.M0(2131746419, null));
                return;
            } else {
                jm5Var.setText(wi6.M0(2131748681, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    tya tyaVar = (tya) cj9Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = tya.a(new int[]{1, 10, 50, 100, xw7.d3, xw7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().n4.W1.f());
                        e78 e78Var = new e78(this, (byte) 18);
                        sya syaVar = new sya();
                        syaVar.c = a;
                        syaVar.d = (byte) 20;
                        syaVar.e = e78Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        tyaVar.d((int) Utilities.k(privacyControlActivity9.N, privacyControlActivity9.getMessagesController().n4.W1.f(), 1L), syaVar, new zx8(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            kxb kxbVar = (kxb) cj9Var.a;
            kxbVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                kxbVar.f(wi6.M0(2131748985, null), this.d.D0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                kxbVar.f(wi6.M0(2131746421, null), this.d.F0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.n0) {
                kxbVar.f(wi6.M0(2131746412, null), this.d.H0, true);
                if (!this.d.getUserConfig().p() && this.d.H0) {
                    i16 = R.drawable.permission_locked;
                }
                kxbVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.o0) {
                kxbVar.f(wi6.M0(2131746415, null), this.d.J0, true);
                if (!this.d.getUserConfig().p() && this.d.J0) {
                    i17 = R.drawable.permission_locked;
                }
                kxbVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.p0) {
                kxbVar.f(wi6.M0(2131746413, null), this.d.L0, true);
                if (!this.d.getUserConfig().p() && this.d.L0) {
                    i18 = R.drawable.permission_locked;
                }
                kxbVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.q0) {
                kxbVar.f(wi6.M0(2131746418, null), this.d.N0, true);
                if (!this.d.getUserConfig().p() && this.d.N0) {
                    i19 = R.drawable.permission_locked;
                }
                kxbVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                kxbVar.f(wi6.M0(2131746414, null), this.d.P0, false);
                if (!this.d.getUserConfig().p() && this.d.P0) {
                    i20 = R.drawable.permission_locked;
                }
                kxbVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        jd9 jd9Var = (jd9) cj9Var.a;
        jd9Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.Q) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.i0) {
                        if (i == privacyControlActivity12.Z) {
                            jd9Var.c(wi6.M0(2131748698, null), this.d.L == 1, false);
                        } else if (i == privacyControlActivity12.Y) {
                            jd9Var.c(wi6.M0(2131748688, null), this.d.L == 0, true);
                        }
                        if (this.d.E != 12) {
                            jd9Var.b(null, !r0.z0());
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
                jd9Var.c(wi6.M0(2131747346, null), this.d.K == 0, true);
            } else {
                jd9Var.c(wi6.M0(2131748688, null), this.d.K == 0, true);
            }
        } else if (i == privacyControlActivity13.Q) {
            if (privacyControlActivity13.E != 8 || privacyControlActivity13.getUserConfig().p()) {
                PrivacyControlActivity privacyControlActivity14 = this.d;
                if (privacyControlActivity14.E == 10) {
                    if (!privacyControlActivity14.getMessagesController().n4.C2.f) {
                    }
                }
                i7 = this.d.E;
                if (i7 != 3) {
                    String M02 = wi6.M0(2131747351, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.K == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    jd9Var.c(M02, z, (i10 == -1 && this.d.i0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = wi6.M0(2131746403, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.K == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    jd9Var.c(M03, z2, (i9 == -1 && this.d.i0 == -1) ? false : true);
                } else {
                    String M04 = wi6.M0(2131748698, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.K == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    jd9Var.c(M04, z3, (i8 == -1 && this.d.i0 == -1) ? false : true);
                }
            }
            jd9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.E;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.i0;
            int i28 = privacyControlActivity13.E;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    jd9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                jd9Var.c(wi6.M0(2131746345, null), this.d.K == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.E == 10) {
                        if (!privacyControlActivity18.getMessagesController().n4.C2.f) {
                        }
                    }
                    if (this.d.E != 3) {
                        jd9Var.c(wi6.M0(2131747344, null), this.d.K == 1, false);
                    } else {
                        jd9Var.c(wi6.M0(2131748685, null), this.d.K == 1, false);
                    }
                }
                jd9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.E != 3) {
                }
            }
        }
        if (this.d.E != 12) {
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        k0c k0cVar;
        k0c k0cVar2;
        k0c k0cVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                fzb fzbVar = new fzb(context);
                fzbVar.setCanDisable(true);
                view = fzbVar;
                break;
            case 1:
                view = new wxb(context);
                break;
            case 2:
                view = new jm5(context);
                break;
            case 3:
                view = new jd9(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new aoa(context, (nu9) null);
                break;
            case 6:
                gxb gxbVar = new gxb(privacyControlActivity.getParentActivity());
                privacyControlActivity.w0 = gxbVar;
                if (privacyControlActivity.z0 == null) {
                    gxbVar.o(R.drawable.msg_addphoto, wi6.a0(null, null, 2131745101, new Object[0]), false);
                } else {
                    gxbVar.o(R.drawable.msg_addphoto, wi6.a0("UpdatePhotoForRest", null, 2131743294, new Object[0]), true);
                }
                privacyControlActivity.w0.setBackgroundDrawable(p0c.L0(false));
                privacyControlActivity.w0.g(p0c.p6, p0c.o6);
                privacyControlActivity.v0 = new cd9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
                privacyControlActivity.w0.e.setTranslationX(-bm.M(8.0f));
                privacyControlActivity.w0.e.setAnimation(privacyControlActivity.v0);
                view = privacyControlActivity.w0;
                break;
            case 7:
                privacyControlActivity.x0 = new mf0(privacyControlActivity.getParentActivity());
                privacyControlActivity.y0 = new ow2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.z0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.A0;
                    mf0 mf0Var = privacyControlActivity.x0;
                    if (photo != null) {
                        gu5 i4 = gu5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        mf0Var.n(i4, "50_50", null, znc.h(i3).f());
                    } else {
                        gu5 e = gu5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        mf0Var.n(e, "50_50", null, znc.h(i2).f());
                    }
                }
                privacyControlActivity.y0.addView(privacyControlActivity.x0, n6f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.y0.k(wi6.M0(2131745881, null), false);
                privacyControlActivity.y0.getImageView().setVisibility(0);
                privacyControlActivity.y0.setBackgroundDrawable(p0c.L0(false));
                ow2 ow2Var = privacyControlActivity.y0;
                int i5 = p0c.j7;
                ow2Var.g(i5, i5);
                view = privacyControlActivity.y0;
                break;
            case 8:
                k0cVar = ((e) privacyControlActivity).resourceProvider;
                view = new kxb(context, k0cVar);
                break;
            case 9:
                k0cVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new tya(context, k0cVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                k0cVar3 = ((e) privacyControlActivity).resourceProvider;
                l61 l61Var = new l61(k0cVar3, context, true);
                l61Var.setRoundRadius(24);
                gp2 gp2Var = new gp2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wi6.M0(2131746346, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(gp2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                l61Var.i(spannableStringBuilder, false, true);
                l61Var.setOnClickListener(new aw8(this, (byte) 4));
                frameLayout.addView(l61Var, n6f.d(-1, 48.0f, xw7.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new lh9(view);
    }
}
