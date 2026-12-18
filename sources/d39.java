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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d39 extends an9 {
    public final Context c;
    public final /* synthetic */ PrivacyControlActivity d;

    public d39(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = co9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.g0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!gz2.r(i7).t(3)) {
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
                TLRPC.Chat M0 = this.d.getMessagesController().M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i += M0.participants_count;
                }
            }
        }
        return i;
    }

    @Override // gn9
    public final int b() {
        return this.d.w0;
    }

    @Override // gn9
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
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
        int i15 = co9Var.f;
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
            z4c z4cVar = (z4c) co9Var.a;
            m7c.X(z4cVar.getTextView(), j6c.A6, this.d.getResourceProvider());
            PrivacyControlActivity privacyControlActivity = this.d;
            if (i == privacyControlActivity.X) {
                String G = privacyControlActivity.L.size() != 0 ? on6.G(E(this.d.L), "Users", new Object[0]) : on6.M0(2131751120, null);
                PrivacyControlActivity privacyControlActivity2 = this.d;
                if (privacyControlActivity2.I[privacyControlActivity2.N == 2 ? (char) 0 : (char) 1]) {
                    ArrayList arrayList = privacyControlActivity2.L;
                    G = (arrayList == null || arrayList.isEmpty()) ? on6.a0(null, null, 2131746388, new Object[0]) : on6.a0(null, null, 2131746387, G);
                }
                PrivacyControlActivity privacyControlActivity3 = this.d;
                if (privacyControlActivity3.H != 10) {
                    boolean[] zArr = privacyControlActivity3.J;
                    byte b2 = privacyControlActivity3.N;
                    if (zArr[b2] && b2 != 0) {
                        ArrayList arrayList2 = privacyControlActivity3.L;
                        G = (arrayList2 == null || arrayList2.isEmpty()) ? on6.a0(null, null, 2131746375, new Object[0]) : on6.a0(null, null, 2131746374, G);
                    }
                }
                int i21 = this.d.H;
                if (i21 == 10) {
                    z4cVar.c(on6.M0(2131746357, null), G, false, false);
                } else if (i21 == 0 || i21 == 4 || i21 == 9 || i21 == 14) {
                    z4cVar.c(on6.M0(2131754253, null), G, false, this.d.Y != -1);
                } else {
                    z4cVar.c(on6.M0(2131754254, null), G, false, this.d.Y != -1);
                }
                if (this.d.H == 12) {
                    z4cVar.setEnabled(!r0.G0());
                    return;
                }
                return;
            }
            if (i != privacyControlActivity.Y) {
                if (i == privacyControlActivity.g0) {
                    i2 = ((e) privacyControlActivity).currentAccount;
                    z4cVar.c(on6.M0(2131746407, null), gz2.r(i2).t(3) ? on6.M0(2131748461, null) : PrivacySettingsActivity.I0(this.d.getAccountInstance(), 3), false, false);
                    return;
                } else {
                    if (i == privacyControlActivity.j0) {
                        z4cVar.b(on6.M0(privacyControlActivity.getUserConfig().p() ? 2131746421 : 2131746422, null), false);
                        m7c.X(z4cVar.getTextView(), j6c.h6, this.d.getResourceProvider());
                        return;
                    }
                    return;
                }
            }
            String G2 = privacyControlActivity.M.size() != 0 ? on6.G(E(this.d.M), "Users", new Object[0]) : on6.M0(2131751120, null);
            PrivacyControlActivity privacyControlActivity4 = this.d;
            boolean[] zArr2 = privacyControlActivity4.J;
            byte b3 = privacyControlActivity4.N;
            if (zArr2[b3] && b3 == 0) {
                ArrayList arrayList3 = privacyControlActivity4.M;
                G2 = (arrayList3 == null || arrayList3.isEmpty()) ? on6.a0(null, null, 2131746375, new Object[0]) : on6.a0(null, null, 2131746374, G2);
            }
            int i22 = this.d.H;
            if (i22 == 0 || i22 == 4 || i22 == 9 || i22 == 14) {
                z4cVar.c(on6.M0(2131747966, null), G2, false, false);
            } else {
                z4cVar.c(on6.M0(2131747967, null), G2, false, false);
            }
            if (this.d.H == 12) {
                z4cVar.setEnabled(!r0.G0());
                return;
            }
            return;
        }
        if (i15 == 1) {
            r3c r3cVar = (r3c) co9Var.a;
            PrivacyControlActivity privacyControlActivity5 = this.d;
            if (i == privacyControlActivity5.V) {
                r3cVar.setText(on6.M0(2131746358, null));
            } else {
                if (i == privacyControlActivity5.U) {
                    int i23 = privacyControlActivity5.H;
                    if (i23 == 10) {
                        String M0 = on6.M0(2131746416, null);
                        final byte b4 = r14 ? (byte) 1 : (byte) 0;
                        r3cVar.setText(cm.Q2(M0, -1, 0, new Runnable(this) { // from class: b39
                            public final /* synthetic */ d39 b;

                            {
                                this.b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b5 = b4;
                                d39 d39Var = this.b;
                                switch (b5) {
                                    case 0:
                                        d39Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                        break;
                                    default:
                                        PrivacyControlActivity privacyControlActivity6 = d39Var.d;
                                        privacyControlActivity6.showDialog((jz0) ek.l(privacyControlActivity6.getParentActivity(), on6.M0(2131751197, null), on6.M0(2131751202, null), null, new c39(d39Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).b);
                                        break;
                                }
                            }
                        }, null));
                    } else if (i23 == 8) {
                        r3cVar.setText(on6.M0(2131746365, null));
                    }
                }
                i3 = privacyControlActivity5.setBirthdayRow;
                if (i == i3) {
                    r3cVar.setText(cm.G2(cm.Q2(on6.M0(2131746465, null), -1, 0, new Runnable(this) { // from class: b39
                        public final /* synthetic */ d39 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b;
                            d39 d39Var = this.b;
                            switch (b5) {
                                case 0:
                                    d39Var.d.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                                    break;
                                default:
                                    PrivacyControlActivity privacyControlActivity6 = d39Var.d;
                                    privacyControlActivity6.showDialog((jz0) ek.l(privacyControlActivity6.getParentActivity(), on6.M0(2131751197, null), on6.M0(2131751202, null), null, new c39(d39Var, (byte) 1), null, false, false, privacyControlActivity6.getResourceProvider()).b);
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
                                r3cVar.setText(on6.M0(2131746395, null));
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                Locale locale = Locale.ENGLISH;
                                String concat = "https://t.me/+".concat(this.d.getUserConfig().d());
                                SpannableString spannableString = new SpannableString(concat);
                                spannableString.setSpan(new q1((Object) this, (Object) concat, (byte) 7), 0, concat.length(), 33);
                                spannableStringBuilder.append((CharSequence) on6.M0(2131746397, null)).append((CharSequence) "\n\n").append((CharSequence) on6.M0(2131746394, null)).append((CharSequence) "\n").append((CharSequence) spannableString);
                                r3cVar.setText(spannableStringBuilder);
                            }
                        } else if (i24 == 5) {
                            r3cVar.setText(on6.M0(2131746442, null));
                        } else if (i24 == 4) {
                            r3cVar.setText(on6.M0(2131746384, null));
                        } else if (i24 == 9) {
                            r3cVar.setText(on6.M0(2131746473, null));
                        } else if (i24 == 14) {
                            r3cVar.setText(on6.M0(2131746410, null));
                        } else if (i24 == 11) {
                            r3cVar.setText(on6.M0(2131746467, null));
                        } else if (i24 == 12) {
                            r3cVar.setText(on6.M0(2131746436, null));
                        } else if (i24 == 3) {
                            r3cVar.setText(on6.M0(2131746456, null));
                        } else if (i24 == 2) {
                            r3cVar.setText(on6.M0(2131742298, null));
                        } else if (i24 == 1) {
                            r3cVar.setText(on6.M0(2131742300, null));
                        } else {
                            r3cVar.setText(on6.M0(2131751644, null));
                        }
                    } else if (i == privacyControlActivity6.Z) {
                        int i25 = privacyControlActivity6.H;
                        if (i25 == 6) {
                            r3cVar.setText(on6.M0(2131746396, null));
                        } else if (i25 == 5) {
                            r3cVar.setText(on6.M0(2131746441, null));
                        } else if (i25 == 4) {
                            byte b5 = privacyControlActivity6.N;
                            if (b5 == 2) {
                                r3cVar.setText(cm.V2(on6.M0(2131746381, null)));
                            } else if (b5 == 0) {
                                r3cVar.setText(cm.V2(on6.M0(2131746383, null)));
                            } else {
                                r3cVar.setText(on6.M0(2131746382, null));
                            }
                        } else if (i25 == 3) {
                            r3cVar.setText(on6.M0(2131751642, null));
                        } else if (i25 == 9) {
                            r3cVar.setText(on6.M0(2131746474, null));
                        } else if (i25 == 14) {
                            r3cVar.setText(on6.M0(2131746411, null));
                        } else if (i25 == 11) {
                            r3cVar.setText(on6.M0(2131746466, null));
                        } else if (i25 == 2) {
                            r3cVar.setText(on6.M0(2131751645, null));
                        } else if (i25 == 1) {
                            r3cVar.setText(on6.M0(2131751640, null));
                        } else if (i25 == 12) {
                            r3cVar.setText(on6.M0(2131751641, null));
                        } else if (i25 == 8) {
                            r3cVar.setText(on6.M0(2131746364, null));
                        } else if (i25 == 10) {
                            r3cVar.setText(on6.M0(2131746355, null));
                        } else {
                            r3cVar.setText(on6.M0(2131751639, null));
                        }
                    } else if (i == privacyControlActivity6.e0) {
                        r3cVar.setText(on6.M0(2131746872, null));
                    } else if (i == privacyControlActivity6.i0) {
                        r3cVar.setText(on6.M0(2131748997, null));
                    } else if (i == privacyControlActivity6.k0) {
                        r3cVar.setText(on6.M0(privacyControlActivity6.getUserConfig().p() ? 2131746419 : 2131746420, null));
                    } else if (i == privacyControlActivity6.o0) {
                        float f = privacyControlActivity6.getMessagesController().q4.S1.f() / 1000.0f;
                        PrivacyControlActivity privacyControlActivity7 = this.d;
                        r3cVar.setText(on6.a0(null, null, 2131746353, fc.R0(this.d.getMessagesController().q4.S1.f()), String.valueOf(((int) (((privacyControlActivity7.Q * f) / 1000.0d) * privacyControlActivity7.getMessagesController().q4.C3.i)) / 100.0d)));
                    } else if (i == privacyControlActivity6.p0) {
                        SpannableString spannableString2 = new SpannableString("g");
                        mq2 mq2Var = new mq2(R.drawable.msg_input_gift, 0);
                        mq2Var.L = 0.583f;
                        mq2Var.M = 0.583f;
                        spannableString2.setSpan(mq2Var, 0, 1, 33);
                        r3cVar.setText(on6.V(null, null, 2131746434, spannableString2));
                    } else if (i == privacyControlActivity6.v0) {
                        r3cVar.setText(on6.M0(2131746430, null));
                    }
                }
            }
            m7c.h(j6c.U6, null, r3cVar);
            return;
        }
        if (i15 == 2) {
            qq5 qq5Var = (qq5) co9Var.a;
            PrivacyControlActivity privacyControlActivity8 = this.d;
            if (i != privacyControlActivity8.S) {
                if (i == privacyControlActivity8.W) {
                    if (privacyControlActivity8.H == 10) {
                        qq5Var.setText(on6.M0(2131746356, null));
                        return;
                    } else {
                        qq5Var.setText(on6.M0(2131754424, null));
                        return;
                    }
                }
                if (i == privacyControlActivity8.f0) {
                    qq5Var.setText(on6.M0(2131746406, null));
                    return;
                }
                if (i == privacyControlActivity8.a0) {
                    qq5Var.setText(on6.M0(2131746392, null));
                    return;
                }
                if (i == privacyControlActivity8.m0) {
                    qq5Var.setText(on6.M0(2131746354, null));
                    return;
                }
                i4 = privacyControlActivity8.giftTypesHeaderRow;
                if (i == i4) {
                    qq5Var.setText(on6.M0(2131746431, null));
                    return;
                }
                return;
            }
            int i26 = privacyControlActivity8.H;
            if (i26 == 6) {
                qq5Var.setText(on6.M0(2131746393, null));
                return;
            }
            if (i26 == 5) {
                qq5Var.setText(on6.M0(2131746438, null));
                return;
            }
            if (i26 == 4) {
                qq5Var.setText(on6.M0(2131746380, null));
                return;
            }
            if (i26 == 9) {
                qq5Var.setText(on6.M0(2131746472, null));
                return;
            }
            if (i26 == 14) {
                qq5Var.setText(on6.M0(2131746409, null));
                return;
            }
            if (i26 == 3) {
                qq5Var.setText(on6.M0(2131747360, null));
                return;
            }
            if (i26 == 2) {
                qq5Var.setText(on6.M0(2131742299, null));
                return;
            }
            if (i26 == 1) {
                qq5Var.setText(on6.M0(2131742301, null));
                return;
            }
            if (i26 == 8) {
                qq5Var.setText(on6.M0(2131746362, null));
                return;
            }
            if (i26 == 10) {
                qq5Var.setText(on6.M0(2131746415, null));
                return;
            }
            if (i26 == 11) {
                qq5Var.setText(on6.M0(2131746462, null));
                return;
            } else if (i26 == 12) {
                qq5Var.setText(on6.M0(2131746433, null));
                return;
            } else {
                qq5Var.setText(on6.M0(2131748694, null));
                return;
            }
        }
        if (i15 != 3) {
            if (i15 != 8) {
                if (i15 == 9) {
                    q4b q4bVar = (q4b) co9Var.a;
                    i14 = this.d.priceRow;
                    if (i == i14) {
                        int[] a = q4b.a(new int[]{1, 10, 50, 100, v18.d3, v18.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) this.d.getMessagesController().q4.R1.f());
                        td8 td8Var = new td8(this, (byte) 17);
                        p4b p4bVar = new p4b();
                        p4bVar.c = a;
                        p4bVar.d = (byte) 20;
                        p4bVar.e = td8Var;
                        PrivacyControlActivity privacyControlActivity9 = this.d;
                        q4bVar.d((int) Utilities.k(privacyControlActivity9.Q, privacyControlActivity9.getMessagesController().q4.R1.f(), 1L), p4bVar, new c39(this, r14 ? (byte) 1 : (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            }
            f3c f3cVar = (f3c) co9Var.a;
            f3cVar.setCheckBoxIcon(0);
            i12 = this.d.readRow;
            if (i == i12) {
                f3cVar.f(on6.M0(2131748998, null), this.d.G0, false);
                return;
            }
            i13 = this.d.showGiftIconRow;
            if (i == i13) {
                f3cVar.f(on6.M0(2131746435, null), this.d.I0, false);
                return;
            }
            PrivacyControlActivity privacyControlActivity10 = this.d;
            if (i == privacyControlActivity10.q0) {
                f3cVar.f(on6.M0(2131746426, null), this.d.K0, true);
                if (!this.d.getUserConfig().p() && this.d.K0) {
                    i16 = R.drawable.permission_locked;
                }
                f3cVar.setCheckBoxIcon(i16);
                return;
            }
            if (i == privacyControlActivity10.r0) {
                f3cVar.f(on6.M0(2131746429, null), this.d.M0, true);
                if (!this.d.getUserConfig().p() && this.d.M0) {
                    i17 = R.drawable.permission_locked;
                }
                f3cVar.setCheckBoxIcon(i17);
                return;
            }
            if (i == privacyControlActivity10.s0) {
                f3cVar.f(on6.M0(2131746427, null), this.d.O0, true);
                if (!this.d.getUserConfig().p() && this.d.O0) {
                    i18 = R.drawable.permission_locked;
                }
                f3cVar.setCheckBoxIcon(i18);
                return;
            }
            if (i == privacyControlActivity10.t0) {
                f3cVar.f(on6.M0(2131746432, null), this.d.Q0, true);
                if (!this.d.getUserConfig().p() && this.d.Q0) {
                    i19 = R.drawable.permission_locked;
                }
                f3cVar.setCheckBoxIcon(i19);
                return;
            }
            if (i == privacyControlActivity10.u0) {
                f3cVar.f(on6.M0(2131746428, null), this.d.S0, false);
                if (!this.d.getUserConfig().p() && this.d.S0) {
                    i20 = R.drawable.permission_locked;
                }
                f3cVar.setCheckBoxIcon(i20);
                return;
            }
            return;
        }
        ii9 ii9Var = (ii9) co9Var.a;
        ii9Var.setRadioIcon(null);
        i5 = this.d.everybodyRow;
        if (i != i5) {
            PrivacyControlActivity privacyControlActivity11 = this.d;
            if (i != privacyControlActivity11.T) {
                i11 = privacyControlActivity11.nobodyRow;
                if (i != i11) {
                    PrivacyControlActivity privacyControlActivity12 = this.d;
                    if (i != privacyControlActivity12.l0) {
                        if (i == privacyControlActivity12.c0) {
                            ii9Var.c(on6.M0(2131748711, null), this.d.O == 1, false);
                        } else if (i == privacyControlActivity12.b0) {
                            ii9Var.c(on6.M0(2131748701, null), this.d.O == 0, true);
                        }
                        if (this.d.H != 12) {
                            ii9Var.b(null, !r0.G0());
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
                ii9Var.c(on6.M0(2131747359, null), this.d.N == 0, true);
            } else {
                ii9Var.c(on6.M0(2131748701, null), this.d.N == 0, true);
            }
        } else if (i == privacyControlActivity13.T) {
            if (privacyControlActivity13.H != 8 || privacyControlActivity13.getUserConfig().p()) {
                PrivacyControlActivity privacyControlActivity14 = this.d;
                if (privacyControlActivity14.H == 10) {
                    if (!privacyControlActivity14.getMessagesController().q4.x2.f) {
                    }
                }
                i7 = this.d.H;
                if (i7 != 3) {
                    String M02 = on6.M0(2131747364, null);
                    PrivacyControlActivity privacyControlActivity15 = this.d;
                    boolean z = privacyControlActivity15.N == 2;
                    i10 = privacyControlActivity15.nobodyRow;
                    ii9Var.c(M02, z, (i10 == -1 && this.d.l0 == -1) ? false : true);
                } else if (i7 == 10) {
                    String M03 = on6.M0(2131746417, null);
                    PrivacyControlActivity privacyControlActivity16 = this.d;
                    boolean z2 = privacyControlActivity16.N == 2;
                    i9 = privacyControlActivity16.nobodyRow;
                    ii9Var.c(M03, z2, (i9 == -1 && this.d.l0 == -1) ? false : true);
                } else {
                    String M04 = on6.M0(2131748711, null);
                    PrivacyControlActivity privacyControlActivity17 = this.d;
                    boolean z3 = privacyControlActivity17.N == 2;
                    i8 = privacyControlActivity17.nobodyRow;
                    ii9Var.c(M04, z3, (i8 == -1 && this.d.l0 == -1) ? false : true);
                }
            }
            ii9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
            i7 = this.d.H;
            if (i7 != 3) {
            }
        } else {
            int i27 = privacyControlActivity13.l0;
            int i28 = privacyControlActivity13.H;
            if (i == i27) {
                if (i28 == 10 && !privacyControlActivity13.getUserConfig().p()) {
                    ii9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                }
                ii9Var.c(on6.M0(2131746359, null), this.d.N == 3, false);
            } else {
                if (i28 != 8 || privacyControlActivity13.getUserConfig().p()) {
                    PrivacyControlActivity privacyControlActivity18 = this.d;
                    if (privacyControlActivity18.H == 10) {
                        if (!privacyControlActivity18.getMessagesController().q4.x2.f) {
                        }
                    }
                    if (this.d.H != 3) {
                        ii9Var.c(on6.M0(2131747357, null), this.d.N == 1, false);
                    } else {
                        ii9Var.c(on6.M0(2131748698, null), this.d.N == 1, false);
                    }
                }
                ii9Var.setRadioIcon(this.d.getParentActivity().getResources().getDrawable(R.drawable.mini_switch_lock).mutate());
                if (this.d.H != 3) {
                }
            }
        }
        if (this.d.H != 12) {
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                z4c z4cVar = new z4c(context);
                z4cVar.setCanDisable(true);
                view = z4cVar;
                break;
            case 1:
                view = new r3c(context);
                break;
            case 2:
                view = new qq5(context);
                break;
            case 3:
                view = new ii9(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new aua(context, (le9) null);
                break;
            case 6:
                b3c b3cVar = new b3c(privacyControlActivity.getParentActivity());
                privacyControlActivity.z0 = b3cVar;
                if (privacyControlActivity.C0 == null) {
                    b3cVar.o(R.drawable.msg_addphoto, on6.a0(null, null, 2131745115, new Object[0]), false);
                } else {
                    b3cVar.o(R.drawable.msg_addphoto, on6.a0("UpdatePhotoForRest", null, 2131743339, new Object[0]), true);
                }
                privacyControlActivity.z0.setBackgroundDrawable(j6c.K0(false));
                privacyControlActivity.z0.g(j6c.p6, j6c.o6);
                privacyControlActivity.y0 = new bi9(R.raw.camera_outline, cm.M(50.0f), cm.M(50.0f), false, null);
                privacyControlActivity.z0.e.setTranslationX(-cm.M(8.0f));
                privacyControlActivity.z0.e.setAnimation(privacyControlActivity.y0);
                view = privacyControlActivity.z0;
                break;
            case 7:
                privacyControlActivity.A0 = new xf0(privacyControlActivity.getParentActivity());
                privacyControlActivity.B0 = new wx2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.C0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.D0;
                    xf0 xf0Var = privacyControlActivity.A0;
                    if (photo != null) {
                        qy5 i4 = qy5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        xf0Var.m(i4, "50_50", null, ztc.h(i3).f());
                    } else {
                        qy5 e = qy5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        xf0Var.m(e, "50_50", null, ztc.h(i2).f());
                    }
                }
                privacyControlActivity.B0.addView(privacyControlActivity.A0, zdf.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.B0.k(on6.M0(2131745895, null), false);
                privacyControlActivity.B0.getImageView().setVisibility(0);
                privacyControlActivity.B0.setBackgroundDrawable(j6c.K0(false));
                wx2 wx2Var = privacyControlActivity.B0;
                int i5 = j6c.j7;
                wx2Var.g(i5, i5);
                view = privacyControlActivity.B0;
                break;
            case 8:
                f6cVar = ((e) privacyControlActivity).resourceProvider;
                view = new f3c(context, f6cVar);
                break;
            case 9:
                f6cVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new q4b(context, f6cVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                f6cVar3 = ((e) privacyControlActivity).resourceProvider;
                f71 f71Var = new f71(f6cVar3, context, true);
                f71Var.setRoundRadius(24);
                mq2 mq2Var = new mq2(R.drawable.msg_mini_lock3, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131746360, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                f71Var.i(spannableStringBuilder, false, true);
                f71Var.setOnClickListener(new b19(this, (byte) 4));
                frameLayout.addView(f71Var, zdf.d(-1, 48.0f, v18.D1, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new lm9(view);
    }
}
