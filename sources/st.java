// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class st extends qb9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final /* synthetic */ Object e;

    public st(u7a u7aVar) {
        this.c = (byte) 28;
        this.e = u7aVar;
        this.d = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void G(rc9 rc9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        int i10;
        int i11;
        CharSequence charSequence;
        boolean z2;
        ks3 ks3Var;
        CharSequence M0;
        int i12;
        int i13;
        CharSequence charSequence2;
        int i14;
        int i15;
        int i16;
        CharSequence M02;
        int i17;
        CharSequence c;
        CharSequence charSequence3;
        boolean z3;
        int i18;
        int i19;
        DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) this.e;
        int i20 = rc9Var.f;
        View view = rc9Var.a;
        int i21 = 0;
        switch (i20) {
            case 1:
                pte pteVar = (pte) view;
                pteVar.setCanDisable(false);
                bwe.X(pteVar.getTextView(), ave.A6, null);
                i2 = dataSettingsActivity.useLessDataForCallsRow;
                if (i != i2) {
                    i3 = dataSettingsActivity.proxyRow;
                    if (i != i3) {
                        i4 = dataSettingsActivity.resetDownloadRow;
                        if (i != i4) {
                            i5 = dataSettingsActivity.clearDraftsRow;
                            if (i == i5) {
                                pteVar.setIcon(0);
                                pteVar.b(rf6.M0(2131746374, null), false);
                                break;
                            }
                        } else {
                            pteVar.setIcon(0);
                            pteVar.setCanDisable(true);
                            bwe.X(pteVar.getTextView(), ave.j7, null);
                            pteVar.b(rf6.M0(2131745639, null), false);
                            break;
                        }
                    } else {
                        pteVar.setIcon(0);
                        pteVar.b(rf6.M0(2131746132, null), false);
                        break;
                    }
                } else {
                    pteVar.setIcon(0);
                    int i22 = gg7.g1().getInt("VoipDataSaving", pei.c());
                    pteVar.c(rf6.M0(2131742637, null), i22 != 0 ? i22 != 1 ? i22 != 2 ? i22 != 3 ? null : rf6.M0(2131743206, null) : rf6.M0(2131743209, null) : rf6.M0(2131743207, null) : rf6.M0(2131743208, null), dataSettingsActivity.Y, true);
                    dataSettingsActivity.Y = false;
                    break;
                }
                break;
            case 2:
                xi5 xi5Var = (xi5) view;
                if (i != dataSettingsActivity.d) {
                    if (i != 0) {
                        if (i != dataSettingsActivity.Q) {
                            if (i != dataSettingsActivity.S) {
                                if (i != dataSettingsActivity.y) {
                                    if (i != dataSettingsActivity.M) {
                                        if (i == dataSettingsActivity.V) {
                                            xi5Var.setText(rf6.M0(2131745447, null));
                                            break;
                                        }
                                    } else {
                                        xi5Var.setText(rf6.M0(2131753718, null));
                                        break;
                                    }
                                } else {
                                    xi5Var.setText(rf6.M0(2131743851, null));
                                    break;
                                }
                            } else {
                                xi5Var.setText(rf6.M0(2131746142, null));
                                break;
                            }
                        } else {
                            xi5Var.setText(rf6.M0(2131752539, null));
                            break;
                        }
                    } else {
                        xi5Var.setText(rf6.M0(2131751599, null));
                        break;
                    }
                } else {
                    xi5Var.setText(rf6.M0(2131753721, null));
                    break;
                }
                break;
            case 3:
                vre vreVar = (vre) view;
                if (i != dataSettingsActivity.H) {
                    if (i != dataSettingsActivity.I) {
                        if (i != dataSettingsActivity.K) {
                            if (i != dataSettingsActivity.J) {
                                if (i != dataSettingsActivity.N) {
                                    if (i == dataSettingsActivity.O) {
                                        String M03 = rf6.M0(2131753717, null);
                                        boolean z4 = oia.a;
                                        vreVar.f(M03, a3i.e(1024), false);
                                        break;
                                    }
                                } else {
                                    String M04 = rf6.M0(2131753719, null);
                                    boolean z5 = oia.a;
                                    vreVar.f(M04, a3i.e(2048), true);
                                    break;
                                }
                            } else {
                                vreVar.f("(beta only) Stream All Videos", oia.w0, false);
                                break;
                            }
                        } else {
                            vreVar.f("(beta only) Show MKV as Video", oia.x0, true);
                            break;
                        }
                    }
                } else {
                    vreVar.f(rf6.M0(2131751067, null), oia.v0, dataSettingsActivity.J != -1);
                    break;
                }
                break;
            case 4:
                hse hseVar = (hse) view;
                if (i == dataSettingsActivity.L) {
                    hseVar.setText(rf6.M0(2131751081, null));
                    break;
                }
                break;
            case 5:
                iu7 iu7Var = (iu7) view;
                i6 = dataSettingsActivity.saveToGalleryPeerRow;
                if (i == i6) {
                    M02 = rf6.M0(2131745448, null);
                    jx9 jx9Var = r8i.a;
                    i18 = ((e) dataSettingsActivity).currentAccount;
                    c = jx9Var.c(i18);
                    z = r8i.a.a();
                } else {
                    i7 = dataSettingsActivity.saveToGalleryGroupsRow;
                    if (i == i7) {
                        M02 = rf6.M0(2131745455, null);
                        jx9 jx9Var2 = r8i.b;
                        i17 = ((e) dataSettingsActivity).currentAccount;
                        c = jx9Var2.c(i17);
                        z = r8i.b.a();
                    } else {
                        i8 = dataSettingsActivity.saveToGalleryChannelsRow;
                        if (i == i8) {
                            CharSequence M05 = rf6.M0(2131745457, null);
                            jx9 jx9Var3 = r8i.c;
                            i16 = ((e) dataSettingsActivity).currentAccount;
                            CharSequence c2 = jx9Var3.c(i16);
                            z = r8i.c.a();
                            charSequence = M05;
                            charSequence2 = c2;
                            z2 = false;
                            ks3Var = null;
                            if (ks3Var == null) {
                                long[] jArr = ks3Var.b;
                                StringBuilder sb = new StringBuilder();
                                int i23 = 0;
                                boolean z6 = false;
                                int i24 = 0;
                                boolean z7 = false;
                                boolean z8 = false;
                                while (true) {
                                    int[] iArr = ks3Var.a;
                                    if (i23 < iArr.length) {
                                        if (!z6 && (iArr[i23] & 1) != 0) {
                                            i24++;
                                            z6 = true;
                                        }
                                        if (!z7 && (iArr[i23] & 4) != 0) {
                                            i24++;
                                            z7 = true;
                                        }
                                        if (!z8 && (iArr[i23] & 8) != 0) {
                                            i24++;
                                            z8 = true;
                                        }
                                        i23++;
                                    } else {
                                        if (!ks3Var.g || i24 == 0) {
                                            sb.append(rf6.M0(2131747733, null));
                                        } else {
                                            if (z6) {
                                                sb.append(rf6.M0(2131753770, null));
                                            }
                                            if (z7) {
                                                if (sb.length() > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(rf6.M0(2131753759, null));
                                                sb.append(String.format(" (%1$s)", pm.j0(jArr[1], true, false)));
                                            }
                                            if (z8) {
                                                if (sb.length() > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(rf6.M0(2131753791, null));
                                                sb.append(String.format(" (%1$s)", pm.j0(jArr[ls3.x(8)], true, false)));
                                            }
                                        }
                                        if ((z6 || z7 || z8) && z) {
                                            i21 = 1;
                                        }
                                        charSequence3 = sb;
                                        z3 = i21;
                                    }
                                }
                            } else {
                                charSequence3 = charSequence2;
                                z3 = z;
                            }
                            iu7Var.setAnimationsEnabled(true);
                            iu7Var.b(charSequence, charSequence3, 0, z3, 0, true, z2, false);
                            break;
                        } else {
                            if (i == dataSettingsActivity.e) {
                                M0 = rf6.M0(2131742193, null);
                                i14 = ((e) dataSettingsActivity).currentAccount;
                                z = ls3.q(i14).Q.g;
                                i15 = ((e) dataSettingsActivity).currentAccount;
                                ks3Var = ls3.q(i15).n();
                            } else if (i == dataSettingsActivity.h) {
                                M0 = rf6.M0(2131742195, null);
                                i12 = ((e) dataSettingsActivity).currentAccount;
                                z = ls3.q(i12).R.g;
                                i13 = ((e) dataSettingsActivity).currentAccount;
                                ks3Var = ls3.q(i13).p();
                            } else {
                                CharSequence M06 = rf6.M0(2131742194, null);
                                i9 = ((e) dataSettingsActivity).currentAccount;
                                z = ls3.q(i9).S.g;
                                i10 = ((e) dataSettingsActivity).currentAccount;
                                ks3 o = ls3.q(i10).o();
                                i11 = dataSettingsActivity.resetDownloadRow;
                                charSequence = M06;
                                z2 = i11 >= 0;
                                ks3Var = o;
                                charSequence2 = null;
                                if (ks3Var == null) {
                                }
                                iu7Var.setAnimationsEnabled(true);
                                iu7Var.b(charSequence, charSequence3, 0, z3, 0, true, z2, false);
                            }
                            charSequence = M0;
                            z2 = true;
                            charSequence2 = null;
                            if (ks3Var == null) {
                            }
                            iu7Var.setAnimationsEnabled(true);
                            iu7Var.b(charSequence, charSequence3, 0, z3, 0, true, z2, false);
                        }
                    }
                }
                charSequence = M02;
                charSequence2 = c;
                z2 = true;
                ks3Var = null;
                if (ks3Var == null) {
                }
                iu7Var.setAnimationsEnabled(true);
                iu7Var.b(charSequence, charSequence3, 0, z3, 0, true, z2, false);
                break;
            case 6:
                rre rreVar = (rre) view;
                if (i == dataSettingsActivity.s) {
                    if (dataSettingsActivity.a0) {
                        rreVar.r(rf6.M0(2131744234, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                        rreVar.h(45, true, dataSettingsActivity.Z);
                    } else {
                        String M07 = rf6.M0(2131744234, null);
                        long j = dataSettingsActivity.b0;
                        rreVar.r(M07, j <= 0 ? "" : pm.j0(j, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                        rreVar.h(45, false, dataSettingsActivity.Z);
                    }
                    dataSettingsActivity.Z = false;
                } else if (i == dataSettingsActivity.w) {
                    i19 = ((e) dataSettingsActivity).currentAccount;
                    v4b c3 = v4b.c(i19);
                    rreVar.r(rf6.M0(2131747899, null), pm.j0(c3.e(2, 6) + c3.e(1, 6) + c3.e(0, 6) + c3.d(2, 6) + c3.d(1, 6) + c3.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                } else if (i == dataSettingsActivity.n) {
                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                    if (!TextUtils.isEmpty(oia.c0)) {
                        int size = dataSettingsActivity.c.size();
                        while (true) {
                            if (i21 < size) {
                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i21)).getAbsolutePath();
                                if (absolutePath2.startsWith(oia.c0)) {
                                    absolutePath = absolutePath2;
                                } else {
                                    i21++;
                                }
                            }
                        }
                    }
                    rreVar.r(rf6.M0(2131744238, null), rf6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748830 : 2131745369, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                }
                rreVar.setOffsetFromImage(64);
                break;
        }
    }

    private final void H(rc9 rc9Var, int i) {
        Activity activity = (Activity) this.d;
        my0 my0Var = (my0) rc9Var.a;
        jj4 jj4Var = (jj4) this.e;
        ArrayList arrayList = jj4Var.u1;
        ArrayList arrayList2 = jj4Var.t1;
        if (i >= arrayList2.size()) {
            my0Var.getImageView().setColorFilter((ColorFilter) null);
            Drawable drawable = activity.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
            ImageView imageView = my0Var.getImageView();
            int i2 = ave.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.x(imageView, drawable, i2, null, mode);
            bwe.x(my0Var.getImageView(), drawable2, ave.e7, null, mode);
            in2 in2Var = new in2(drawable, drawable2);
            bwe.X(my0Var.getTextView(), ave.k6, null);
            my0Var.a(rf6.M0(2131751639, null), 0, in2Var, false);
            return;
        }
        bwe.s(my0Var.getImageView(), ave.D5, null, PorterDuff.Mode.MULTIPLY);
        mf7 mf7Var = (mf7) arrayList2.get(i);
        bwe.X(my0Var.getTextView(), ave.d5, null);
        int i3 = mf7Var.g;
        int i4 = gg7.B5;
        int i5 = i3 & i4;
        boolean z = true;
        my0Var.a(z77.Q5(wx3.m(mf7Var.b, my0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), mf7Var.c, my0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new wp4(jj4Var.getContext(), i5 == 3 ? R.drawable.msg_openprofile : ((i3 & 64) == 0 || i5 != i4) ? i5 == 8 ? R.drawable.msg_channel : i5 == 4 ? R.drawable.msg_groups : i5 == 1 ? R.drawable.msg_contacts : i5 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, mf7Var.m), false);
        my0Var.getTextView().setEmojiColor(ave.u0(ave.xi, jj4Var.K0));
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            if (!mf7Var.a(l5.a(jj4Var.a), ((Long) arrayList.get(i6)).longValue())) {
                z = false;
            }
        }
        my0Var.setChecked(z);
    }

    private final void I(rc9 rc9Var, int i) {
        ug5 ug5Var = (ug5) this.e;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            pte pteVar = (pte) view;
            if (i == ug5Var.n) {
                pteVar.b(rf6.M0(2131751685, null), true);
                return;
            } else if (i == ug5Var.s) {
                pteVar.b(rf6.M0(2131744981, null), false);
                return;
            } else {
                if (i == ug5Var.r) {
                    pteVar.b(rf6.M0(2131745551, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                qre qreVar = (qre) view;
                kxb kxbVar = ug5Var.f;
                qreVar.a.setText(kxbVar != null ? kxbVar.link : "error");
                qreVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        hse hseVar = (hse) view;
        if (i == ug5Var.w) {
            hseVar.setText("");
            return;
        }
        if (i == ug5Var.h) {
            iqb O0 = ug5Var.getMessagesController().O0(Long.valueOf(ug5Var.d));
            if (!gd2.T(O0) || O0.megagroup) {
                hseVar.setText(rf6.M0(2131748547, null));
            } else {
                hseVar.setText(rf6.M0(2131752317, null));
            }
        }
    }

    private final void J(rc9 rc9Var, int i) {
        int i2;
        ch5 ch5Var = (ch5) this.e;
        boolean z = ch5Var.R;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        if (i3 == 0) {
            j6b j6bVar = (j6b) view;
            if (i == ch5Var.N) {
                j6bVar.b(false, false);
                j6bVar.d(ch5Var.r, false, false);
                j6bVar.setDeleteAction(new c15(this, (byte) 12));
                return;
            }
            i2 = ((e) ch5Var).currentAccount;
            ArrayList u0 = cw6.e0(i2).u0(ch5Var.l0());
            int i4 = i - ch5Var.I;
            dpd dpdVar = (dpd) u0.get(i4);
            j6bVar.d((dpd) u0.get(i4), i4 != u0.size() - 1, false);
            j6bVar.setDeleteAction(null);
            dpd dpdVar2 = ch5Var.r;
            j6bVar.b(dpdVar.set.id == (dpdVar2 != null ? dpdVar2.set.id : ch5Var.k0(ch5Var.w) != null ? ch5Var.k0(ch5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != ch5Var.y) {
                if (i == ch5Var.O) {
                    ((hse) view).setText(rf6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = rf6.M0(z ? 2131752052 : 2131752037, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((hse) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new lj((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                ((hse) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                qe4.g(e, true);
                ((hse) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == ch5Var.L) {
                ((xi5) view).setText(rf6.M0(2131754427, null));
                return;
            } else {
                ((xi5) view).setText(rf6.M0(z ? 2131752053 : 2131752038, null));
                return;
            }
        }
        if (i3 == 5) {
            ah5 ah5Var = (ah5) view;
            boolean z2 = ch5Var.N > 0;
            dpd dpdVar3 = ch5Var.r;
            ah5Var.b = z2;
            xv3 xv3Var = ah5Var.a;
            ez4 ez4Var = ah5Var.f;
            xv3Var.removeTextChangedListener(ez4Var);
            if (dpdVar3 == null) {
                xv3Var.setText("");
            } else {
                String str = dpdVar3.set.short_name;
                xv3Var.setText(str);
                xv3Var.setSelection(str.length());
            }
            xv3Var.addTextChangedListener(ez4Var);
        }
    }

    private final void K(rc9 rc9Var, int i) {
        TLObject O0;
        String str;
        oz5 oz5Var = (oz5) this.e;
        long G1 = z77.G1((bnc) oz5Var.r1.get(i));
        int i2 = oz5Var.a;
        if (G1 > 0) {
            O0 = gg7.w1(i2).b2(Long.valueOf(G1));
            str = rf6.M0(2131742757, null);
        } else {
            O0 = gg7.w1(i2).O0(Long.valueOf(-G1));
            str = null;
        }
        int i3 = oz5Var.u1;
        View view = rc9Var.a;
        if (i3 == 0) {
            ((eia) view).c(G1, G1 == z77.G1(oz5Var.v1), null);
        } else {
            ((tg5) view).e(O0, null, str, i != b() - 1);
        }
    }

    private final void L(rc9 rc9Var, int i) {
        wl6 wl6Var = (wl6) this.e;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            xi5 xi5Var = (xi5) view;
            if (i == 0) {
                xi5Var.setText(rf6.M0(2131754223, null));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                pte pteVar = (pte) view;
                if (i == wl6Var.r) {
                    bwe.X(pteVar.getTextView(), ave.j7, null);
                    pteVar.b(rf6.M0(2131748347, null), false);
                    return;
                }
                return;
            }
            if (i2 == 4) {
                hse hseVar = (hse) view;
                if (i == wl6Var.s) {
                    hseVar.setText(rf6.M0(2131748348, null));
                    return;
                }
                return;
            }
            return;
        }
        cse cseVar = (cse) view;
        if (i == wl6Var.c) {
            cseVar.b(R.drawable.msg_contact_add, rf6.M0(2131754461, null), rf6.M0(2131754460, null), true);
            return;
        }
        if (i == wl6Var.d) {
            cseVar.b(R.drawable.msg_permissions, rf6.M0(2131745044, null), rf6.M0(2131745043, null), true);
            return;
        }
        if (i == wl6Var.e) {
            cseVar.b(R.drawable.msg_clearcache, rf6.M0(2131752021, null), rf6.M0(2131752017, null), true);
        } else if (i == wl6Var.f) {
            cseVar.b(R.drawable.msg_newphone, rf6.M0(2131752480, null), rf6.M0(2131752479, null), true);
        } else if (i == wl6Var.h) {
            cseVar.b(R.drawable.msg_help, rf6.M0(2131751706, null), rf6.M0(2131751705, null), false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f8, code lost:
    
        if (r13 == (r11.I - 1)) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010c, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010a, code lost:
    
        if (r13 == (r11.M - 1)) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void M(rc9 rc9Var, int i) {
        kxb kxbVar;
        int i2;
        s8d s8dVar;
        Context context = (Context) this.d;
        zn6 zn6Var = (zn6) this.e;
        ArrayList arrayList = zn6Var.m0;
        long j = zn6Var.f;
        long j2 = zn6Var.n;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        boolean z = true;
        if (i3 == 1) {
            xi5 xi5Var = (xi5) view;
            if (i == zn6Var.s) {
                if (zn6Var.s0 && j == zhf.h(zn6Var.getAccountInstance().a).n) {
                    xi5Var.setText(rf6.M0(2131746122, null));
                    return;
                } else if (j == zhf.h(zn6Var.getAccountInstance().a).n) {
                    xi5Var.setText(rf6.M0(2131752334, null));
                    return;
                } else {
                    xi5Var.setText(rf6.M0(2131746852, null));
                    return;
                }
            }
            if (i == zn6Var.P) {
                xi5Var.setText(rf6.M0(2131745541, null));
                return;
            } else if (i == zn6Var.T) {
                xi5Var.setText(rf6.M0(2131748516, null));
                return;
            } else {
                if (i == zn6Var.W) {
                    xi5Var.setText(rf6.M0(2131748517, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            w86 w86Var = (w86) view;
            w86Var.setCanEdit(j == zhf.h(zn6Var.getAccountInstance().a).n);
            if (zn6Var.s0 && j == zhf.h(zn6Var.getAccountInstance().a).n) {
                if (zn6Var.d != null) {
                    w86Var.setLink("https://t.me/" + gd2.K(false, zn6Var.c));
                    w86Var.e(0, null, false);
                    w86Var.b(true);
                    return;
                }
                return;
            }
            w86Var.b(!zn6Var.t0);
            kxb kxbVar2 = zn6Var.e;
            if (kxbVar2 != null) {
                w86Var.setLink(kxbVar2.link);
                w86Var.c(kxbVar2, j2);
                return;
            } else {
                w86Var.setLink(null);
                w86Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            n23 n23Var = (n23) view;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = ave.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            bwe.x(n23Var, drawable, i4, null, mode);
            bwe.x(n23Var, drawable2, ave.e7, null, mode);
            in2 in2Var = new in2(drawable, drawable2);
            String M0 = rf6.M0(2131751636, null);
            boolean z2 = !arrayList.isEmpty();
            n23Var.a.l(M0, false);
            n23Var.b.setImageDrawable(in2Var);
            n23Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = zn6Var.H;
            if (i < i5 || i >= zn6Var.I) {
                kxbVar = (kxb) zn6Var.n0.get(i - zn6Var.L);
            } else {
                kxbVar = (kxb) arrayList.get(i - i5);
            }
            yn6 yn6Var = (yn6) view;
            yn6Var.b(kxbVar, i - zn6Var.H);
            yn6Var.L = z;
            return;
        }
        switch (i3) {
            case 9:
                hse hseVar = (hse) view;
                lqb P0 = zn6Var.getMessagesController().P0(j2);
                iqb O0 = zn6Var.getMessagesController().O0(Long.valueOf(j2));
                if (P0 == null || !P0.paid_media_allowed || !gd2.V(O0)) {
                    hseVar.setText(rf6.M0(2131752315, null));
                    break;
                } else {
                    hseVar.setText(rf6.M0(2131752314, null));
                    break;
                }
                break;
            case 10:
                nn6 nn6Var = (nn6) view;
                if (i != zn6Var.U) {
                    kqb kqbVar = (kqb) zn6Var.q0.get(i - zn6Var.Y);
                    s8d s8dVar2 = (s8d) zn6Var.o0.get(Long.valueOf(kqbVar.admin_id));
                    int i6 = kqbVar.invites_count;
                    if (i != zn6Var.Z - 1) {
                        i2 = i6;
                        s8dVar = s8dVar2;
                        if (s8dVar == null) {
                            nn6Var.c(s8dVar, uv2.m(0, s8dVar.first_name, s8dVar.last_name), rf6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        s8dVar = s8dVar2;
                    }
                } else {
                    s8dVar = zn6Var.getMessagesController().b2(Long.valueOf(j));
                    i2 = zn6Var.j0;
                }
                z = false;
                if (s8dVar == null) {
                }
                break;
            case 11:
                hse hseVar2 = (hse) view;
                if (i == zn6Var.K) {
                    lqb P02 = zn6Var.getMessagesController().P0(j2);
                    iqb O02 = zn6Var.getMessagesController().O0(Long.valueOf(j2));
                    if (P02 == null || !P02.paid_media_allowed || !gd2.V(O02)) {
                        hseVar2.setText(rf6.M0(2131752315, null));
                        break;
                    } else {
                        hseVar2.setText(rf6.M0(2131752314, null));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void N(rc9 rc9Var, int i) {
        String format;
        iqb iqbVar;
        iqb iqbVar2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        da7 da7Var = (da7) this.e;
        int i7 = rc9Var.f;
        View view = rc9Var.a;
        if (i7 != 0) {
            if (i7 == 1) {
                bwe.Z(view, (Context) this.d, R.drawable.greydivider_bottom, ave.V6);
                return;
            }
            if (i7 == 2) {
                xi5 xi5Var = (xi5) view;
                if (i == da7Var.S) {
                    xi5Var.setTopMargin(9);
                    xi5Var.setPadding(0, 0, 0, pm.M(8.0f));
                    xi5Var.setText(rf6.a0("StatisticOverview", null, 2131744313, new Object[0]));
                    return;
                } else {
                    xi5Var.setTopMargin(11);
                    xi5Var.setPadding(0, 0, 0, 0);
                    xi5Var.setText(rf6.a0("PublicShares", null, 2131746114, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                f4b f4bVar = (f4b) view;
                f4bVar.e(da7Var.r, false);
                f4bVar.setLayoutParams(new dc9(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    f4b f4bVar2 = (f4b) view;
                    f4bVar2.e(da7Var.s, false);
                    f4bVar2.setLayoutParams(new dc9(-1, -2));
                    return;
                }
                return;
            }
            ca7 ca7Var = (ca7) view;
            TextView[] textViewArr = ca7Var.a;
            TextView[] textViewArr2 = ca7Var.b;
            da7 da7Var2 = ca7Var.c;
            r4b r4bVar = da7Var2.i0;
            z77 z77Var = da7Var2.n;
            if (r4bVar != null) {
                i3 = r4bVar.d();
                i4 = r4bVar.a();
                i5 = r4bVar.c();
            } else {
                boolean K4 = z77Var.K4();
                e0d e0dVar = z77Var.l;
                int i8 = K4 ? e0dVar.views.views_count : z77Var.k.views;
                int i9 = z77Var.K4() ? e0dVar.views.forwards_count : z77Var.k.forwards;
                if (z77Var.K4()) {
                    i6 = e0dVar.views.reactions_count;
                } else if (z77Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < z77Var.k.reactions.results.size(); i10++) {
                        i6 += z77Var.k.reactions.results.get(i10).count;
                    }
                } else {
                    i3 = i8;
                    i4 = i9;
                    i5 = 0;
                }
                i3 = i8;
                i5 = i6;
                i4 = i9;
            }
            textViewArr[0].setText(pm.p0(i3, 0));
            textViewArr2[0].setText(rf6.M0(2131744311, null));
            textViewArr[1].setText(pm.p0(da7Var2.Y, 0));
            textViewArr2[1].setText(rf6.a0("PublicShares", null, 2131746114, new Object[0]));
            textViewArr[2].setText(pm.p0(i5, 0));
            textViewArr2[2].setText(rf6.a0("Reactions", null, 2131745918, new Object[0]));
            lqb lqbVar = da7Var2.a;
            if (lqbVar != null && (lqbVar.available_reactions instanceof btb) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(pm.p0(Math.max(0, i4 - da7Var2.Y), 0));
            textViewArr2[3].setText(rf6.a0("PrivateShares", null, 2131746277, new Object[0]));
            ca7Var.a();
            return;
        }
        nn6 nn6Var = (nn6) view;
        int i11 = da7Var.M;
        z77 z77Var2 = (i < i11 || i >= da7Var.N) ? null : (z77) da7Var.y.get(i - i11);
        fac facVar = z77Var2.k;
        e0d e0dVar2 = z77Var2.l;
        long E0 = z77.E0(facVar);
        if (z77Var2.K4()) {
            TLObject b2 = nth.D(E0) ? da7Var.getMessagesController().b2(Long.valueOf(E0)) : da7Var.getMessagesController().O0(Long.valueOf(-E0));
            x0d x0dVar = e0dVar2.views;
            nn6Var.c(b2, null, (x0dVar == null || (i2 = x0dVar.views_count) == 0) ? rf6.M0(2131747668, null) : rf6.G(i2, "Views", new Object[0]), i != da7Var.N - 1);
            kx5 kx5Var = new kx5(this, z77Var2, (byte) 13);
            nn6Var.r = e0dVar2;
            nn6Var.a.setOnClickListener(kx5Var);
            return;
        }
        nn6Var.r = null;
        nn6Var.a.setOnClickListener(null);
        if (!nth.D(E0)) {
            iqb O0 = da7Var.getMessagesController().O0(Long.valueOf(-E0));
            if (!gd2.T(O0) || O0.megagroup) {
                int i12 = O0.participants_count;
                iqbVar2 = O0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", rf6.G(i12, "Members", new Object[0]), rf6.G(z77Var2.k.views, "Views", new Object[0]));
                    iqbVar = O0;
                }
            } else {
                format = rf6.G(z77Var2.k.views, "Views", new Object[0]);
                iqbVar = O0;
            }
            if (iqbVar == null) {
                nn6Var.c(iqbVar, null, format, i != da7Var.N - 1);
                return;
            }
            return;
        }
        iqbVar2 = da7Var.getMessagesController().b2(Long.valueOf(E0));
        format = null;
        iqbVar = iqbVar2;
        if (iqbVar == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void O(rc9 rc9Var, int i) {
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
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        CharSequence M0;
        ArrayList arrayList;
        int i21;
        int i22;
        int i23;
        ArrayList arrayList2;
        int i24;
        int i25;
        int i26;
        int i27;
        boolean z;
        int i28;
        int i29;
        int i30;
        int i31 = rc9Var.f;
        if (i31 == 0) {
            xi5 xi5Var = (xi5) rc9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                xi5Var.setText(rf6.M0(2131747441, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.I) {
                xi5Var.setText(rf6.M0(2131748861, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.O) {
                xi5Var.setText(rf6.M0(2131750808, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.Q) {
                xi5Var.setText(rf6.M0(2131747423, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.W) {
                xi5Var.setText(rf6.M0(2131745646, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.K) {
                xi5Var.setText(rf6.M0(2131742687, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.R) {
                xi5Var.setText(rf6.M0(2131753687, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    xi5Var.setText(rf6.M0(2131744859, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            vre vreVar = (vre) rc9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = gg7.w1(i2).c4;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                vreVar.f(rf6.M0(2131748857, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                vreVar.f(rf6.M0(2131748856, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                vreVar.f(rf6.M0(2131748858, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                vreVar.g(rf6.M0(2131748860, null), rf6.M0(2131748859, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                vreVar.f(rf6.M0(2131751713, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                vreVar.f(rf6.M0(2131746759, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.T) {
                vreVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                vreVar.g(rf6.M0(2131747408, "NotificationsService"), rf6.M0(2131747405, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.Q3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                vreVar.g(rf6.M0(2131747407, "NotificationsServiceConnection"), rf6.M0(2131747406, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.R3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                vreVar.f(rf6.M0(2131753685, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().V, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                vreVar.f(rf6.M0(2131753686, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().W, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                vreVar.f(rf6.M0(2131753684, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().X, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                vreVar.f(rf6.M0(2131748855, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.L) {
                vreVar.f(rf6.M0(2131743027, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                vreVar.f(rf6.M0(2131754255, "AllAccounts"), gg7.h1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            cse cseVar = (cse) rc9Var.a;
            cseVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                cseVar.a(rf6.M0(2131745640, "ResetAllNotifications"), rf6.M0(2131743299, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    hse hseVar = (hse) rc9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        hseVar.setText(rf6.M0(2131744858, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            pte pteVar = (pte) rc9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = gg7.w1(i30).c4;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.M) {
                String string = sharedPreferences2.getString("CallsRingtone", rf6.M0(2131751522, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = rf6.M0(2131747687, "NoSound");
                }
                pteVar.c(rf6.M0(2131742649, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).a0, false);
                ((NotificationsSettingsActivity) this.e).a0 = false;
                return;
            }
            if (i != notificationsSettingsActivity4.L) {
                if (i == notificationsSettingsActivity4.U) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    pteVar.c(rf6.M0(2131745804, "RepeatNotifications"), i32 == 0 ? rf6.M0(2131745803, "RepeatNotificationsNever") : i32 < 60 ? rf6.G(i32, "Minutes", new Object[0]) : rf6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).b0, false);
                    ((NotificationsSettingsActivity) this.e).b0 = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                pteVar.c(rf6.M0(2131743027, "Vibrate"), rf6.M0(2131743026, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 1) {
                pteVar.c(rf6.M0(2131743027, "Vibrate"), rf6.M0(2131744889, "Short"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 2) {
                pteVar.c(rf6.M0(2131743027, "Vibrate"), rf6.M0(2131743025, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 3) {
                pteVar.c(rf6.M0(2131743027, "Vibrate"), rf6.M0(2131748329, "Long"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 4) {
                pteVar.c(rf6.M0(2131743027, "Vibrate"), rf6.M0(2131747353, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).Z, true);
            }
            ((NotificationsSettingsActivity) this.e).Z = false;
            return;
        }
        iu7 iu7Var = (iu7) rc9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = gg7.w1(i15).c4;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = rf6.M0(2131747410, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = rf6.M0(2131747464, null);
                    NotificationsSettingsActivity notificationsSettingsActivity5 = (NotificationsSettingsActivity) this.e;
                    ArrayList arrayList3 = notificationsSettingsActivity5.h;
                    ArrayList arrayList4 = notificationsSettingsActivity5.n;
                    if (sharedPreferences3.getBoolean("EnableAllStories", false)) {
                        i34 = 0;
                    }
                    i23 = R.drawable.msg_menu_stories;
                    i21 = i34;
                    arrayList = arrayList3;
                    arrayList2 = arrayList4;
                } else {
                    i20 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                    if (i == i20) {
                        M0 = rf6.M0(2131747468, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = rf6.M0(2131747453, null);
                        arrayList = ((NotificationsSettingsActivity) this.e).f;
                        i21 = sharedPreferences3.getInt("EnableChannel2", 0);
                        i22 = R.drawable.msg_channel;
                    }
                }
                i24 = i21 >= currentTime ? 1 : 0;
                if (i24 == 0 || i21 - 31536000 >= currentTime) {
                    i25 = 0;
                    i26 = 0;
                } else {
                    i26 = 0;
                    i25 = 2;
                }
                StringBuilder sb = new StringBuilder();
                i27 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                CharSequence charSequence = M0;
                if (i == i27) {
                    if (arrayList != null && !arrayList.isEmpty()) {
                        i24 = i21 < currentTime ? 1 : i26;
                        if (i24 != 0) {
                            sb.append(rf6.M0(2131747424, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(rf6.M0(2131747426, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = rf6.e1(i21);
                            sb.append(rf6.a0("NotificationsOffUntil", null, 2131747425, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(rf6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(rf6.M0(2131743674, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(rf6.M0(2131747426, "NotificationsOff"));
                        } else {
                            sb.append(rf6.M0(2131747424, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(rf6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(rf6.M0(2131747426, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(rf6.M0(2131747467, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(rf6.M0(2131747466, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                iu7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = rf6.M0(2131747439, null);
            arrayList = ((NotificationsSettingsActivity) this.e).e;
            i21 = sharedPreferences3.getInt("EnableGroup2", 0);
            i22 = R.drawable.msg_groups;
        }
        i23 = i22;
        arrayList2 = null;
        if (i21 >= currentTime) {
        }
        if (i24 == 0) {
        }
        i25 = 0;
        i26 = 0;
        StringBuilder sb2 = new StringBuilder();
        i27 = ((NotificationsSettingsActivity) this.e).reactionsRow;
        CharSequence charSequence2 = M0;
        if (i == i27) {
        }
        i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
        iu7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.F(r7).X() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void P(rc9 rc9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = rc9Var.f;
        View view = rc9Var.a;
        boolean z = true;
        if (i9 == 0) {
            vre vreVar = (vre) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                vreVar.f(rf6.M0(2131743286, null), oia.B, false);
                return;
            }
            if (i == passcodeActivity.R) {
                vreVar.f(rf6.M0(2131745370, null), oia.y, false);
                return;
            }
            if (i != passcodeActivity.O) {
                if (i == passcodeActivity.N) {
                    String M0 = rf6.M0(2131742571, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    vreVar.f(M0, c.F(i3).Y(), false);
                    return;
                }
                return;
            }
            String M02 = rf6.M0(2131742572, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.F(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            vreVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            pte pteVar = (pte) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                pteVar.b(rf6.M0(2131752487, null), true);
                if (oia.q.isEmpty()) {
                    int i10 = ave.y6;
                    pteVar.setTag(Integer.valueOf(i10));
                    bwe.X(pteVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = ave.A6;
                    pteVar.setTag(Integer.valueOf(i11));
                    bwe.X(pteVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = oia.w;
                pteVar.c(rf6.M0(2131753754, null), i12 == 0 ? rf6.a0("AutoLockDisabled", null, 2131753753, new Object[0]) : i12 < 3600 ? rf6.a0("AutoLockInTime", null, 2131753752, rf6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? rf6.a0("AutoLockInTime", null, 2131753752, rf6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : rf6.a0("AutoLockInTime", null, 2131753752, rf6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = ave.A6;
                pteVar.setTag(Integer.valueOf(i13));
                bwe.X(pteVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                pteVar.b(rf6.M0(2131751356, null), false);
                int i14 = ave.k7;
                pteVar.setTag(Integer.valueOf(i14));
                bwe.X(pteVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    t48 t48Var = (t48) view;
                    t48Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    t48Var.a.d();
                    return;
                }
                return;
            }
            xi5 xi5Var = (xi5) view;
            xi5Var.setHeight(46);
            if (i == passcodeActivity.Q) {
                xi5Var.setText(rf6.M0(2131745372, null));
                return;
            } else {
                if (i == passcodeActivity.M) {
                    xi5Var.setText(rf6.M0(2131742484, null));
                    return;
                }
                return;
            }
        }
        hse hseVar = (hse) view;
        if (i == passcodeActivity.K) {
            hseVar.setText(rf6.M0(2131747187, null));
            hseVar.setBackground(null);
            hseVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.L) {
            hseVar.setText(rf6.M0(2131753751, null));
            hseVar.getTextView().setGravity(rf6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            hseVar.setText(rf6.M0(2131742483, null));
            hseVar.getTextView().setGravity(rf6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.S) {
            hseVar.setText(rf6.M0(2131745371, null));
            hseVar.getTextView().setGravity(rf6.a0 ? 5 : 3);
        }
    }

    private final void Q(rc9 rc9Var, int i) {
        ge8 ge8Var = (ge8) this.e;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                qd8 qd8Var = (qd8) view;
                qd8Var.setTag(Integer.valueOf(i));
                if (i == ge8Var.H) {
                    qd8Var.a(ge8Var.R, rf6.M0(2131743525, null));
                    return;
                } else {
                    if (i == ge8Var.I) {
                        qd8Var.a(ge8Var.S, rf6.M0(2131743526, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        rd8 rd8Var = (rd8) view;
        rd8Var.setTag(Integer.valueOf(i));
        if (i == ge8Var.b) {
            rd8Var.a(rf6.M0(2131751049, null), 0, ge8Var.K);
            return;
        }
        if (i == ge8Var.r) {
            rd8Var.a(rf6.M0(2131748944, null), -100, ge8Var.T);
            return;
        }
        if (i == ge8Var.d) {
            rd8Var.a(rf6.M0(2131751692, null), -100, ge8Var.M);
            return;
        }
        if (i == ge8Var.c) {
            rd8Var.a(rf6.M0(2131750780, null), -100, ge8Var.L);
            return;
        }
        if (i == ge8Var.f) {
            rd8Var.a(rf6.M0(2131742258, null), -100, ge8Var.N);
            return;
        }
        if (i == ge8Var.e) {
            rd8Var.a(rf6.M0(2131745476, null), -100, ge8Var.O);
            return;
        }
        if (i == ge8Var.w) {
            rd8Var.a(rf6.M0(2131742933, null), 0, ge8Var.V);
            return;
        }
        if (i == ge8Var.s) {
            rd8Var.a(rf6.M0(2131744988, null), -100, ge8Var.U);
            return;
        }
        if (i == ge8Var.x) {
            rd8Var.a(rf6.M0(2131749183, null), 0, ge8Var.W);
            return;
        }
        if (i == ge8Var.y) {
            rd8Var.a(rf6.M0(2131744890, null), 0, ge8Var.b0);
        } else if (i == ge8Var.h) {
            rd8Var.a(rf6.M0(2131750769, null), 0, ge8Var.P);
        } else if (i == ge8Var.n) {
            rd8Var.a(rf6.M0(2131744785, null), 0, ge8Var.Q);
        }
    }

    private final void R(rc9 rc9Var, int i) {
        boolean R0;
        pe8 pe8Var = (pe8) this.e;
        ur6 ur6Var = pe8Var.N;
        ArrayList arrayList = pe8Var.n;
        ArrayList arrayList2 = pe8Var.c;
        HashMap hashMap = pe8Var.b;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            id8 id8Var = (id8) view;
            id8Var.setItemSize(pe8Var.V);
            id8Var.setUnderColor(ave.v0(null, pe8Var.y0, false));
            wf0 imageView = id8Var.getImageView();
            id8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (ur6Var != null) {
                ds6 ds6Var = (ds6) ur6Var.e.get(i);
                id8Var.h(ds6Var, arrayList2.size() > 1, true, false, false);
                int i3 = ds6Var.C;
                id8Var.e(pe8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                R0 = PhotoViewer.R0(ds6Var.I);
            } else {
                hs6 hs6Var = (hs6) pe8Var.f.get(i);
                id8Var.i(hs6Var);
                id8Var.getVideoInfoContainer().setVisibility(4);
                id8Var.e(pe8Var.e ? arrayList2.indexOf(hs6Var.B) : -1, hashMap.containsKey(hs6Var.B), false);
                R0 = PhotoViewer.R0(hs6Var.g());
            }
            imageView.getImageReceiver().t0(!R0, true);
            id8Var.getCheckBox().setVisibility((pe8Var.X != 0 || R0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = pe8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            ds6 ds6Var2 = (ds6) ur6Var.e.get(i);
            qia qiaVar = (qia) view;
            qiaVar.setPhotoEntry(ds6Var2);
            qiaVar.b(hashMap.containsKey(Integer.valueOf(ds6Var2.C)), false);
            qiaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            rre rreVar = (rre) view;
            if (i < arrayList.size()) {
                rreVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                rreVar.o(R.drawable.msg_clear_recent, rf6.M0(2131751990, null), false);
            }
        }
    }

    private final void S(rc9 rc9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        ue8 ue8Var = (ue8) rc9Var.a;
        int M = pm.M(85.0f);
        int M2 = i != 0 ? pm.M(6.0f) : 0;
        ue8Var.f = M;
        xg2 xg2Var = ue8Var.c;
        wf0 wf0Var = ue8Var.a;
        te8 te8Var = ue8Var.e;
        ue8Var.h = M2;
        ((FrameLayout.LayoutParams) ue8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) wf0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) te8Var.getLayoutParams()).rightMargin = M2;
        wf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof ds6)) {
            if (obj instanceof hs6) {
                hs6 hs6Var = (hs6) obj;
                ue8Var.setTag(hs6Var);
                ue8Var.setImage(hs6Var);
                te8Var.setVisibility(4);
                xg2Var.a.f(-1, true, false);
                xg2Var.setVisibility(0);
                return;
            }
            return;
        }
        ds6 ds6Var = (ds6) obj;
        int i2 = ds6Var.C;
        ue8Var.setTag(ds6Var);
        te8Var.setVisibility(4);
        String str = ds6Var.c;
        if (str != null) {
            wf0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (ds6Var.I != null) {
            wf0Var.s(ds6Var.J, ds6Var.K, true);
            if (!ds6Var.b || ds6Var.d()) {
                StringBuilder n = loa.n(i2, "thumb://", ":");
                n.append(ds6Var.I);
                wf0Var.p(n.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                te8Var.setVisibility(0);
                ue8Var.d.setText(pm.h0(ds6Var.E, false, false));
                wf0Var.p("vthumb://" + i2 + ":" + ds6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            wf0Var.setImageResource(R.drawable.nophotos);
        }
        xg2Var.a.f(-1, true, false);
        xg2Var.setVisibility(0);
    }

    private final void T(rc9 rc9Var, int i) {
        Context context = (Context) this.d;
        fn8 fn8Var = (fn8) this.e;
        byte b = fn8Var.R;
        boolean z = fn8Var.h0;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            xi5 xi5Var = (xi5) view;
            if (i == fn8Var.l0) {
                xi5Var.setText(rf6.M0(z ? fn8Var.D0 != null ? 2131743485 : 2131743465 : 2131746696, null));
                return;
            }
            if (i != fn8Var.q0) {
                if (i == fn8Var.u0) {
                    xi5Var.setText(rf6.M0(2131745018, null));
                    return;
                }
                return;
            } else if (b == 1) {
                xi5Var.setText(rf6.M0(2131745978, null));
                return;
            } else {
                xi5Var.setText(rf6.M0(z ? 2131743483 : 2131754199, null));
                return;
            }
        }
        if (i2 == 6) {
            vre vreVar = (vre) view;
            vreVar.setEnabled(!fn8Var.M);
            vreVar.getCheckBox().setAlpha(!fn8Var.M ? 1.0f : 0.6f);
            if (i == fn8Var.y0) {
                vreVar.f(rf6.M0(2131743504, null), fn8Var.L, true);
                vreVar.e(null, true);
                return;
            }
            if (i == fn8Var.z0) {
                vreVar.f(rf6.M0(2131743503, null), fn8Var.N, false);
                vreVar.e(null, true);
                return;
            }
            if (i == fn8Var.v0) {
                vreVar.f(rf6.M0(2131746709, null), fn8Var.K, (fn8Var.w0 == -1 && fn8Var.x0 == -1) ? false : true);
                vreVar.e(null, true);
                return;
            } else if (i == fn8Var.w0) {
                vreVar.f(rf6.M0(2131746697, null), fn8Var.O, fn8Var.x0 != -1);
                vreVar.e(null, true);
                return;
            } else {
                if (i == fn8Var.x0) {
                    vreVar.f(rf6.M0(2131746695, null), fn8Var.P, false);
                    vreVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        if (i2 != 2) {
            if (i2 == 3) {
                rre rreVar = (rre) view;
                rreVar.g(-1, ave.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = ave.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                bwe.x(rreVar, drawable, i3, null, mode);
                bwe.x(rreVar, drawable2, ave.e7, null, mode);
                rreVar.p(rf6.M0(z ? 2131743479 : 2131754464, null), new in2(drawable, drawable2), false);
                return;
            }
            return;
        }
        hse hseVar = (hse) view;
        hseVar.setFixedSize(0);
        bwe.Z(hseVar, context, R.drawable.greydivider_bottom, ave.V6);
        if (i == fn8Var.o0) {
            hseVar.setText(rf6.M0(2131754465, null));
            return;
        }
        if (i == fn8Var.A0) {
            hseVar.setFixedSize(12);
            hseVar.setText(null);
            return;
        }
        int i4 = fn8Var.n - fn8Var.H;
        if (i4 <= 0) {
            hseVar.setText(rf6.M0(z ? 2131743519 : 2131754462, null));
        } else if (z) {
            hseVar.setText(rf6.H(',', "TodoNewTaskInfo", i4));
        } else {
            hseVar.setText(rf6.a0("AddAnOptionInfo", null, 2131754463, rf6.G(i4, "Option", new Object[0])));
        }
    }

    private final void U(rc9 rc9Var, int i) {
        lr8 lr8Var = (lr8) rc9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = ((zq8) this.e).n;
        lr8Var.a((br8) premiumPreviewFragment.d.get(i), i != b() - 1);
        lr8Var.c(premiumPreviewFragment.e == i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void V(rc9 rc9Var, int i) {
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
        int i16;
        int i17;
        boolean z;
        int i18;
        String M0;
        boolean z2;
        int i19;
        boolean z3;
        String I0;
        String I02;
        String I03;
        String I04;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        String str;
        String str2;
        String str3;
        int i30;
        String str4;
        boolean z4;
        String str5;
        String str6;
        String c0;
        int i31 = rc9Var.f;
        byte b = 16;
        String str7 = null;
        boolean z5 = false;
        if (i31 == 0) {
            boolean z6 = rc9Var.a.getTag() != null && ((Integer) rc9Var.a.getTag()).intValue() == i;
            rc9Var.a.setTag(Integer.valueOf(i));
            pte pteVar = (pte) rc9Var.a;
            pteVar.setBetterLayout(true);
            i2 = ((PrivacySettingsActivity) this.e).webSessionsRow;
            if (i == i2) {
                pteVar.b(rf6.M0(2131742220, "WebSessionsTitle"), false);
            } else {
                i3 = ((PrivacySettingsActivity) this.e).phoneNumberRow;
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.e;
                if (i == i3) {
                    if (privacySettingsActivity.getContactsController().t(6)) {
                        z3 = true;
                        b = 30;
                    } else {
                        str7 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 6);
                        z3 = false;
                    }
                    pteVar.c(rf6.M0(2131746323, "PrivacyPhone"), str7, false, true);
                } else {
                    i4 = privacySettingsActivity.lastSeenRow;
                    PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.e;
                    if (i == i4) {
                        if (privacySettingsActivity2.getContactsController().t(0)) {
                            z3 = true;
                            b = 30;
                        } else {
                            str7 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 0);
                            z3 = false;
                        }
                        pteVar.c(rf6.M0(2131746348, "PrivacyLastSeen"), str7, false, true);
                    } else {
                        if (i == privacySettingsActivity2.n) {
                            if (privacySettingsActivity2.getContactsController().t(1)) {
                                I04 = null;
                                z = true;
                                b = 30;
                            } else {
                                I04 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 1);
                                z = false;
                            }
                            pteVar.c(rf6.M0(2131746350, null), I04, false, false);
                        } else {
                            i5 = privacySettingsActivity2.callsRow;
                            PrivacySettingsActivity privacySettingsActivity3 = (PrivacySettingsActivity) this.e;
                            if (i == i5) {
                                if (privacySettingsActivity3.getContactsController().t(2)) {
                                    z3 = true;
                                    b = 30;
                                } else {
                                    str7 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 2);
                                    z3 = false;
                                }
                                pteVar.c(rf6.M0(2131752539, "Calls"), str7, false, true);
                            } else {
                                i6 = privacySettingsActivity3.profilePhotoRow;
                                PrivacySettingsActivity privacySettingsActivity4 = (PrivacySettingsActivity) this.e;
                                if (i == i6) {
                                    if (privacySettingsActivity4.getContactsController().t(4)) {
                                        z3 = true;
                                        b = 30;
                                    } else {
                                        str7 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 4);
                                        z3 = false;
                                    }
                                    pteVar.c(rf6.M0(2131746310, "PrivacyProfilePhoto"), str7, false, true);
                                } else {
                                    i7 = privacySettingsActivity4.bioRow;
                                    PrivacySettingsActivity privacySettingsActivity5 = (PrivacySettingsActivity) this.e;
                                    if (i == i7) {
                                        if (privacySettingsActivity5.getContactsController().t(9)) {
                                            z3 = true;
                                            b = 30;
                                        } else {
                                            str7 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 9);
                                            z3 = false;
                                        }
                                        pteVar.c(rf6.M0(2131746400, "PrivacyBio"), str7, false, true);
                                    } else {
                                        i8 = privacySettingsActivity5.musicRow;
                                        PrivacySettingsActivity privacySettingsActivity6 = (PrivacySettingsActivity) this.e;
                                        if (i == i8) {
                                            if (privacySettingsActivity6.getContactsController().t(14)) {
                                                I03 = null;
                                                z = true;
                                                b = 30;
                                            } else {
                                                I03 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 14);
                                                z = false;
                                            }
                                            pteVar.c(rf6.M0(2131746337, null), I03, false, true);
                                        } else {
                                            i9 = privacySettingsActivity6.birthdayRow;
                                            PrivacySettingsActivity privacySettingsActivity7 = (PrivacySettingsActivity) this.e;
                                            if (i == i9) {
                                                if (privacySettingsActivity7.getContactsController().t(11)) {
                                                    I02 = null;
                                                    z = true;
                                                    b = 30;
                                                } else {
                                                    I02 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 11);
                                                    z = false;
                                                }
                                                pteVar.c(rf6.M0(2131746393, null), I02, false, true);
                                            } else {
                                                i10 = privacySettingsActivity7.giftsRow;
                                                PrivacySettingsActivity privacySettingsActivity8 = (PrivacySettingsActivity) this.e;
                                                if (i == i10) {
                                                    if (privacySettingsActivity8.getContactsController().t(12)) {
                                                        I0 = null;
                                                        z = true;
                                                        b = 30;
                                                    } else {
                                                        I0 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 12);
                                                        z = false;
                                                    }
                                                    pteVar.c(rf6.M0(2131746362, null), I0, false, true);
                                                } else {
                                                    i11 = privacySettingsActivity8.forwardsRow;
                                                    PrivacySettingsActivity privacySettingsActivity9 = (PrivacySettingsActivity) this.e;
                                                    if (i == i11) {
                                                        if (privacySettingsActivity9.getContactsController().t(5)) {
                                                            z3 = true;
                                                            b = 30;
                                                        } else {
                                                            str7 = PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 5);
                                                            z3 = false;
                                                        }
                                                        pteVar.c(rf6.M0(2131746370, "PrivacyForwards"), str7, false, true);
                                                    } else {
                                                        i12 = privacySettingsActivity9.voicesRow;
                                                        PrivacySettingsActivity privacySettingsActivity10 = (PrivacySettingsActivity) this.e;
                                                        int i32 = 2131747285;
                                                        if (i == i12) {
                                                            if (privacySettingsActivity10.getContactsController().t(8)) {
                                                                M0 = null;
                                                                z2 = true;
                                                                b = 30;
                                                            } else {
                                                                M0 = !((PrivacySettingsActivity) this.e).getUserConfig().p() ? rf6.M0(2131747285, null) : PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 8);
                                                                z2 = false;
                                                            }
                                                            SpannableStringBuilder H0 = ((PrivacySettingsActivity) this.e).H0(rf6.M0(2131746291, null));
                                                            i19 = ((PrivacySettingsActivity) this.e).noncontactsRow;
                                                            pteVar.c(H0, M0, false, i19 != -1);
                                                            bwe.s(pteVar.getValueImageView(), ave.g6, null, PorterDuff.Mode.MULTIPLY);
                                                            z5 = z2;
                                                        } else {
                                                            i13 = privacySettingsActivity10.noncontactsRow;
                                                            PrivacySettingsActivity privacySettingsActivity11 = (PrivacySettingsActivity) this.e;
                                                            if (i == i13) {
                                                                if (privacySettingsActivity11.c0) {
                                                                    i32 = 2131751702;
                                                                } else if (privacySettingsActivity11.b0) {
                                                                    i32 = 2131751701;
                                                                }
                                                                String M02 = rf6.M0(i32, null);
                                                                CharSequence H02 = (!((PrivacySettingsActivity) this.e).getMessagesController().r4.F2.f || ((PrivacySettingsActivity) this.e).getMessagesController().r4.c2.f) ? ((PrivacySettingsActivity) this.e).H0(rf6.M0(2131746343, null)) : rf6.M0(2131746343, null);
                                                                i18 = ((PrivacySettingsActivity) this.e).musicRow;
                                                                pteVar.c(H02, M02, false, i18 != -1);
                                                            } else if (i == privacySettingsActivity11.K) {
                                                                pteVar.b(rf6.M0(2131743650, "TelegramPassport"), true);
                                                            } else {
                                                                i14 = privacySettingsActivity11.deleteAccountRow;
                                                                PrivacySettingsActivity privacySettingsActivity12 = (PrivacySettingsActivity) this.e;
                                                                if (i == i14) {
                                                                    if (privacySettingsActivity12.getContactsController().K != 2) {
                                                                        z = true;
                                                                    } else {
                                                                        int i33 = ((PrivacySettingsActivity) this.e).getContactsController().L;
                                                                        str7 = i33 <= 182 ? rf6.G(i33 / 30, "Months", new Object[0]) : i33 == 365 ? rf6.G(12, "Months", new Object[0]) : i33 == 548 ? rf6.G(18, "Months", new Object[0]) : i33 == 730 ? rf6.G(24, "Months", new Object[0]) : i33 > 30 ? rf6.G((int) Math.round(i33 / 30.0d), "Months", new Object[0]) : rf6.G(i33, "Days", new Object[0]);
                                                                        z = false;
                                                                    }
                                                                    pteVar.c(rf6.M0(2131751518, "DeleteAccountIfAwayFor3"), str7, ((PrivacySettingsActivity) this.e).U, false);
                                                                    ((PrivacySettingsActivity) this.e).U = false;
                                                                } else {
                                                                    i15 = privacySettingsActivity12.paymentsClearRow;
                                                                    if (i == i15) {
                                                                        pteVar.b(rf6.M0(2131746330, "PrivacyPaymentsClear"), true);
                                                                    } else {
                                                                        PrivacySettingsActivity privacySettingsActivity13 = (PrivacySettingsActivity) this.e;
                                                                        if (i == privacySettingsActivity13.L) {
                                                                            pteVar.b(rf6.M0(2131746395, null), true);
                                                                        } else {
                                                                            i16 = privacySettingsActivity13.secretMapRow;
                                                                            if (i == i16) {
                                                                                int i34 = oia.j0;
                                                                                pteVar.c(rf6.M0(2131748295, "MapPreviewProvider"), i34 != 0 ? i34 != 1 ? i34 != 2 ? rf6.M0(2131748290, "MapPreviewProviderYandex") : rf6.M0(2131748293, "MapPreviewProviderNobody") : rf6.M0(2131748294, "MapPreviewProviderGoogle") : rf6.M0(2131748292, "MapPreviewProviderTelegram"), ((PrivacySettingsActivity) this.e).V, true);
                                                                                ((PrivacySettingsActivity) this.e).V = false;
                                                                            } else {
                                                                                i17 = ((PrivacySettingsActivity) this.e).contactsDeleteRow;
                                                                                if (i == i17) {
                                                                                    pteVar.b(rf6.M0(2131743709, "SyncContactsDelete"), true);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        z5 = z;
                    }
                }
                z5 = z3;
            }
            pteVar.r = z5;
            pteVar.H = b;
            if (z6) {
                pteVar.I = true;
            } else {
                pteVar.y = z5 ? 1.0f : 0.0f;
            }
            pteVar.invalidate();
            return;
        }
        if (i31 == 1) {
            hse hseVar = (hse) rc9Var.a;
            PrivacySettingsActivity privacySettingsActivity14 = (PrivacySettingsActivity) this.e;
            if (i == privacySettingsActivity14.I) {
                hseVar.setText(rf6.M0(2131751520, "DeleteAccountHelp"));
                return;
            }
            if (i == privacySettingsActivity14.r) {
                hseVar.setText(rf6.M0(2131749023, "GroupsAndChannelsHelp"));
                return;
            }
            if (i == privacySettingsActivity14.w) {
                hseVar.setText(rf6.M0(2131745075, "SessionsSettingsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.R) {
                hseVar.setText(rf6.M0(2131745212, "SecretWebPageInfo"));
                return;
            }
            if (i == privacySettingsActivity14.M) {
                hseVar.setText(rf6.M0(2131746382, "PrivacyBotsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.h) {
                hseVar.setText(rf6.M0(2131746349, null));
                return;
            } else if (i == privacySettingsActivity14.P) {
                hseVar.setText(rf6.M0(2131743823, "SuggestContactsInfo"));
                return;
            } else {
                if (i == privacySettingsActivity14.y) {
                    hseVar.setText(rf6.M0(2131754123, "ArchiveAndMuteInfo"));
                    return;
                }
                return;
            }
        }
        if (i31 == 2) {
            xi5 xi5Var = (xi5) rc9Var.a;
            PrivacySettingsActivity privacySettingsActivity15 = (PrivacySettingsActivity) this.e;
            if (i == privacySettingsActivity15.f) {
                xi5Var.setText(rf6.M0(2131746302, "PrivacyTitle"));
                return;
            }
            if (i == 0) {
                xi5Var.setText(rf6.M0(2131745205, "SecurityTitle"));
                return;
            }
            if (i == privacySettingsActivity15.H) {
                xi5Var.setText(rf6.M0(2131751441, "DeleteMyAccount"));
                return;
            }
            if (i == privacySettingsActivity15.Q) {
                xi5Var.setText(rf6.M0(2131745224, "SecretChat"));
                return;
            }
            if (i == privacySettingsActivity15.J) {
                xi5Var.setText(rf6.M0(2131746383, "PrivacyBots"));
                return;
            } else if (i == privacySettingsActivity15.O) {
                xi5Var.setText(rf6.M0(2131751703, "Contacts"));
                return;
            } else {
                if (i == privacySettingsActivity15.x) {
                    xi5Var.setText(rf6.M0(2131747886, "NewChatsFromNonContacts"));
                    return;
                }
                return;
            }
        }
        if (i31 == 3) {
            vre vreVar = (vre) rc9Var.a;
            i20 = ((PrivacySettingsActivity) this.e).secretWebpageRow;
            if (i == i20) {
                vreVar.f(rf6.M0(2131745213, "SecretWebPage"), ((PrivacySettingsActivity) this.e).getMessagesController().E2 == 1, false);
                return;
            }
            i21 = ((PrivacySettingsActivity) this.e).contactsSyncRow;
            if (i == i21) {
                vreVar.f(rf6.M0(2131743711, "SyncContacts"), ((PrivacySettingsActivity) this.e).X, true);
                return;
            }
            i22 = ((PrivacySettingsActivity) this.e).contactsSuggestRow;
            if (i == i22) {
                vreVar.f(rf6.M0(2131743825, "SuggestContacts"), ((PrivacySettingsActivity) this.e).Z, false);
                return;
            }
            i23 = ((PrivacySettingsActivity) this.e).newChatsRow;
            if (i == i23) {
                vreVar.f(rf6.M0(2131754124, "ArchiveAndMute"), ((PrivacySettingsActivity) this.e).a0, false);
                return;
            }
            return;
        }
        if (i31 == 5) {
            View view = rc9Var.a;
            rre rreVar = (rre) view;
            boolean z7 = view.getTag() != null && ((Integer) rc9Var.a.getTag()).intValue() == i;
            rc9Var.a.setTag(Integer.valueOf(i));
            rreVar.setPrioritizeTitleOverValue(false);
            i24 = ((PrivacySettingsActivity) this.e).autoDeleteMesages;
            PrivacySettingsActivity privacySettingsActivity16 = (PrivacySettingsActivity) this.e;
            if (i == i24) {
                int i35 = privacySettingsActivity16.getUserConfig().t0;
                if (i35 == -1) {
                    c0 = null;
                    z5 = true;
                } else {
                    c0 = i35 > 0 ? rf6.c0(i35 * 60) : rf6.M0(2131746971, "PasswordOff");
                }
                rreVar.u(rf6.M0(2131753804, "AutoDeleteMessages"), c0, true, R.drawable.msg2_autodelete, true);
            } else {
                String str8 = "";
                if (i == privacySettingsActivity16.s) {
                    if (privacySettingsActivity16.e0.p0() != 0) {
                        str6 = String.format(rf6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).e0.p0()));
                    } else if (((PrivacySettingsActivity) this.e).getMessagesController().a == 0) {
                        z5 = true;
                        str6 = str8;
                    } else {
                        str6 = String.format(rf6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).getMessagesController().a));
                    }
                    ((PrivacySettingsActivity) this.e).getMessagesController().a = ((PrivacySettingsActivity) this.e).e0.p0();
                    rreVar.u(rf6.M0(2131745074, null), str6, true, R.drawable.msg2_devices, false);
                } else {
                    i25 = privacySettingsActivity16.emailLoginRow;
                    PrivacySettingsActivity privacySettingsActivity17 = (PrivacySettingsActivity) this.e;
                    if (i == i25) {
                        led ledVar = privacySettingsActivity17.d;
                        if (ledVar == null) {
                            z4 = true;
                            str5 = str8;
                        } else {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(ledVar.login_email_pattern);
                            int indexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.indexOf(42);
                            int lastIndexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.lastIndexOf(42);
                            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                qte qteVar = new qte();
                                qteVar.a |= 256;
                                qteVar.b = indexOf;
                                int i36 = lastIndexOf + 1;
                                qteVar.c = i36;
                                valueOf.setSpan(new rte(qteVar, 0), indexOf, i36, 0);
                            }
                            z4 = false;
                            str5 = valueOf;
                        }
                        rreVar.setPrioritizeTitleOverValue(true);
                        String M03 = rf6.M0(2131751125, null);
                        rreVar.y = rreVar.getDefaultImageLeft();
                        rreVar.s = rreVar.c(false);
                        kpa kpaVar = rreVar.a;
                        kpaVar.l(M03, false);
                        kpaVar.i(null);
                        kpa kpaVar2 = rreVar.d;
                        kpaVar2.setVisibility(0);
                        kpaVar2.l(str5, false);
                        rreVar.c.setVisibility(8);
                        rreVar.h.setVisibility(8);
                        d79 d79Var = rreVar.e;
                        d79Var.setVisibility(0);
                        d79Var.setTranslationX(0.0f);
                        d79Var.setTranslationY(0.0f);
                        d79Var.setPadding(0, pm.M(7.0f), 0, 0);
                        d79Var.setImageResource(R.drawable.msg2_email);
                        rreVar.r = true;
                        rreVar.setWillNotDraw(false);
                        Switch r1 = rreVar.f;
                        if (r1 != null) {
                            r1.setVisibility(8);
                        }
                        cn cnVar = rreVar.P;
                        if (cnVar != null) {
                            cnVar.g(null, false);
                        }
                        z5 = z4;
                    } else {
                        i26 = privacySettingsActivity17.passwordRow;
                        PrivacySettingsActivity privacySettingsActivity18 = (PrivacySettingsActivity) this.e;
                        if (i == i26) {
                            led ledVar2 = privacySettingsActivity18.d;
                            int i37 = R.drawable.menu_2sv;
                            if (ledVar2 == null) {
                                i30 = R.drawable.menu_2sv;
                                z5 = true;
                                str4 = str8;
                            } else {
                                if (ledVar2.has_password) {
                                    String M04 = rf6.M0(2131746970, null);
                                    i37 = R.drawable.menu_2sv_on;
                                    str3 = M04;
                                } else {
                                    str3 = rf6.M0(2131746971, null);
                                }
                                i30 = i37;
                                str4 = str3;
                            }
                            rreVar.u(rf6.M0(2131743351, null), str4, true, i30, true);
                        } else {
                            i27 = privacySettingsActivity18.passkeysRow;
                            PrivacySettingsActivity privacySettingsActivity19 = (PrivacySettingsActivity) this.e;
                            if (i == i27) {
                                ArrayList arrayList = privacySettingsActivity19.e;
                                if (arrayList == null) {
                                    z5 = true;
                                    str2 = str8;
                                } else if (arrayList.size() == 1 && rreVar.c.getPaint().measureText(((tmc) ((PrivacySettingsActivity) this.e).e.get(0)).name) < pm.q.x / 3.0f) {
                                    str2 = ((tmc) ((PrivacySettingsActivity) this.e).e.get(0)).name;
                                } else if (((PrivacySettingsActivity) this.e).e.size() > 0) {
                                    str2 = ((PrivacySettingsActivity) this.e).e.size() + "";
                                } else {
                                    str2 = rf6.M0(2131746971, null);
                                }
                                rreVar.u(rf6.M0(2131747183, null), str2, true, R.drawable.msg2_permissions, true);
                            } else {
                                i28 = privacySettingsActivity19.passcodeRow;
                                if (i == i28) {
                                    rreVar.u(rf6.M0(2131747189, null), oia.q.length() != 0 ? rf6.M0(2131746970, null) : rf6.M0(2131746971, null), true, R.drawable.msg2_secret, true);
                                } else {
                                    i29 = ((PrivacySettingsActivity) this.e).blockedRow;
                                    if (i == i29) {
                                        int i38 = ((PrivacySettingsActivity) this.e).getMessagesController().D0;
                                        if (i38 == 0) {
                                            str = rf6.M0(2131753636, "BlockedEmpty");
                                        } else if (i38 > 0) {
                                            str = String.format(rf6.D0().y, "%d", Integer.valueOf(i38));
                                        } else {
                                            z5 = true;
                                            str = str8;
                                        }
                                        rreVar.u(rf6.M0(2131753635, "BlockedUsers"), str, true, R.drawable.msg2_block2, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            rreVar.h(16, z5, z7);
        }
    }

    private final void W(rc9 rc9Var, int i) {
        String M0;
        xs8 xs8Var = (xs8) this.e;
        boolean z = xs8Var.H;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 0) {
            nn6 nn6Var = (nn6) view;
            if (!z) {
                throw null;
            }
            long keyAt = xs8Var.getMessagesController().C0.keyAt(i - xs8Var.r);
            nn6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                iqb O0 = xs8Var.getMessagesController().O0(Long.valueOf(-keyAt));
                if (O0 != null) {
                    int i3 = O0.participants_count;
                    nn6Var.c(O0, null, i3 != 0 ? rf6.G(i3, "Members", new Object[0]) : O0.has_geo ? rf6.M0(2131748248, null) : !gd2.t0(O0) ? rf6.M0(2131748247, null) : rf6.M0(2131748244, null), i != xs8Var.s - 1);
                    return;
                }
                return;
            }
            s8d b2 = xs8Var.getMessagesController().b2(Long.valueOf(keyAt));
            if (b2 != null) {
                if (b2.bot) {
                    M0 = rf6.M0(2131753111, null).substring(0, 1).toUpperCase() + rf6.M0(2131753111, null).substring(1);
                } else {
                    String str = b2.phone;
                    M0 = (str == null || str.length() == 0) ? rf6.M0(2131747364, null) : loa.m(new StringBuilder("+"), b2.phone, oc8.g());
                }
                nn6Var.c(b2, null, M0, i != xs8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            hse hseVar = (hse) view;
            if (i != xs8Var.h) {
                if (i == xs8Var.w) {
                    hseVar.setFixedSize(12);
                    hseVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                hseVar.setFixedSize(0);
                hseVar.setText(rf6.M0(2131753631, null));
                return;
            } else {
                hseVar.setFixedSize(8);
                hseVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            kn6 kn6Var = (kn6) view;
            kn6Var.a(ave.p6, ave.o6);
            if (z) {
                kn6Var.b(R.drawable.msg_contact_add, 5, rf6.M0(2131753646, null), false);
                return;
            } else {
                rf6.M0(2131746401, null);
                throw null;
            }
        }
        if (i2 == 3) {
            xi5 xi5Var = (xi5) view;
            if (i == xs8Var.n) {
                if (z) {
                    xi5Var.setText(rf6.G(xs8Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                } else {
                    xi5Var.setText(rf6.M0(2131746373, null));
                }
            }
        }
    }

    private final void X(rc9 rc9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i4 = rc9Var.f;
        View view = rc9Var.a;
        switch (i4) {
            case 1:
                pte pteVar = (pte) view;
                bwe.X(pteVar.getTextView(), ave.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    pteVar.b(rf6.M0(2131754384, null), proxyListActivity.H != -1);
                    break;
                } else if (i == proxyListActivity.H) {
                    bwe.X(pteVar.getTextView(), ave.j7, null);
                    pteVar.b(rf6.M0(2131751503, null), false);
                    break;
                }
                break;
            case 2:
                xi5 xi5Var = (xi5) view;
                if (i == proxyListActivity.h) {
                    xi5Var.setText(rf6.M0(2131746136, null));
                    break;
                }
                break;
            case 3:
                vre vreVar = (vre) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    vreVar.f(rf6.M0(2131743196, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    vreVar.f(rf6.M0(2131743198, null), oia.W0, true);
                    break;
                }
                break;
            case 4:
                hse hseVar = (hse) view;
                if (i == proxyListActivity.y) {
                    hseVar.setText(rf6.M0(2131746134, null));
                    break;
                }
                break;
            case 5:
                g29 g29Var = (g29) view;
                nia niaVar = (nia) arrayList2.get(i - proxyListActivity.n);
                g29Var.setProxy(niaVar);
                g29Var.setChecked(oia.x1 == niaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                g29Var.h = contains;
                g29Var.f.a(contains, false);
                g29Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    fqa fqaVar = (fqa) view;
                    ArrayList arrayList3 = new ArrayList(h29.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = rf6.a0(null, null, 2131746133, arrayList3.get(i5));
                    }
                    fqaVar.setCallback(new h58((byte) 18));
                    fqaVar.b(oia.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void Y(rc9 rc9Var, int i) {
        int i2;
        int i3;
        g99 g99Var = (g99) this.e;
        if (d(i) != 1) {
            return;
        }
        uc0 uc0Var = (uc0) rc9Var.a;
        blb blbVar = (blb) g99Var.getMediaDataController().h.get(i - g99Var.d);
        String str = blbVar.reaction;
        i2 = ((e) g99Var).currentAccount;
        boolean contains = str.contains(cw6.e0(i2).T());
        i3 = ((e) g99Var).currentAccount;
        uc0Var.a(blbVar, contains, i3);
    }

    private final void Z(rc9 rc9Var, int i) {
        bnc bncVar;
        fac facVar;
        long j;
        iqb iqbVar;
        s8d s8dVar;
        String str;
        long j2;
        boolean z;
        float f;
        byte b;
        String str2;
        fac facVar2;
        u7a u7aVar = (u7a) this.e;
        ArrayList arrayList = (ArrayList) this.d;
        if (rc9Var.f != 1 || i < 0 || i >= arrayList.size()) {
            return;
        }
        o7a o7aVar = (o7a) arrayList.get(i);
        d89 d89Var = (d89) rc9Var.a;
        s0d s0dVar = o7aVar.b;
        o0d o0dVar = o7aVar.c;
        if (s0dVar != null) {
            if (s0dVar instanceof v0d) {
                bncVar = s0dVar.peer_id;
            } else if (!(s0dVar instanceof u0d) || (facVar2 = s0dVar.message) == null) {
                bncVar = new wnc();
                bncVar.user_id = s0dVar.user_id;
            } else {
                bncVar = facVar2.peer_id;
            }
        } else if (o0dVar != null) {
            bncVar = o0dVar.peer_id;
            if ((o0dVar instanceof q0d) && (facVar = o0dVar.message) != null) {
                bncVar = facVar.peer_id;
            }
        } else {
            bncVar = null;
        }
        long n = nth.n(bncVar);
        int i2 = u7aVar.w;
        if (n >= 0) {
            s8dVar = gg7.w1(i2).b2(Long.valueOf(n));
            j = n;
            iqbVar = null;
        } else {
            iqb O0 = gg7.w1(i2).O0(Long.valueOf(-n));
            j = n;
            iqbVar = O0;
            s8dVar = null;
        }
        boolean remove = u7aVar.J.p.remove(Long.valueOf(j));
        if (s0dVar == null) {
            qqc qqcVar = null;
            s8d s8dVar2 = s8dVar;
            if (o0dVar != null) {
                if (o0dVar instanceof p0d) {
                    p0d p0dVar = (p0d) o0dVar;
                    qqc qqcVar2 = p0dVar.reaction;
                    boolean z2 = (qqcVar2 == null || (str = p99.e(qqcVar2).f) == null || !str.equals("❤")) ? false : true;
                    if (!z2) {
                        qqcVar = p0dVar.reaction;
                    }
                    d89Var.c(s8dVar2, iqbVar, qqcVar, z2, p0dVar.date, null, false, true, remove);
                } else if (o0dVar instanceof r0d) {
                    d89Var.c(s8dVar2, iqbVar, null, false, 0L, ((r0d) o0dVar).story, false, true, remove);
                } else if (o0dVar instanceof q0d) {
                    long j3 = o0dVar.message != null ? r4.date : 0L;
                    a8a a8aVar = u7aVar.H;
                    d89Var.c(s8dVar2, iqbVar, null, false, j3, a8aVar == null ? null : a8aVar.a, true, true, remove);
                }
                byte b2 = i < arrayList.size() - 1 ? ((o7a) arrayList.get(i + 1)).a : (byte) -1;
                d89Var.a = b2 == 1 || b2 == 11 || b2 == 12;
                d89Var.a(false, 1.0f);
                return;
            }
            return;
        }
        qqc qqcVar3 = s0dVar.reaction;
        if (qqcVar3 == null || (str2 = p99.e(qqcVar3).f) == null || !str2.equals("❤")) {
            j2 = 0;
            z = false;
        } else {
            j2 = 0;
            z = true;
        }
        if (s0dVar instanceof v0d) {
            f = 1.0f;
            b = 11;
            d89Var.c(s8dVar, null, null, z, 0L, s0dVar.story, false, true, remove);
        } else {
            f = 1.0f;
            b = 11;
            qqc qqcVar4 = null;
            s8d s8dVar3 = s8dVar;
            if (s0dVar instanceof u0d) {
                long j4 = s0dVar.message != null ? r8.date : j2;
                a8a a8aVar2 = u7aVar.H;
                d89Var.c(s8dVar3, null, null, z, j4, a8aVar2 == null ? null : a8aVar2.a, true, true, remove);
            } else {
                if (!z) {
                    qqcVar4 = s0dVar.reaction;
                }
                d89Var.c(s8dVar3, null, qqcVar4, z, s0dVar.date, null, false, true, remove);
            }
        }
        byte b3 = i < arrayList.size() + (-1) ? ((o7a) arrayList.get(i + 1)).a : (byte) -1;
        d89Var.a = b3 == 1 || b3 == b || b3 == 12;
        d89Var.a(false, u7aVar.b(s0dVar) ? f : 0.5f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final rc9 a0(ViewGroup viewGroup, int i) {
        qd8 qd8Var;
        Context context = (Context) this.d;
        if (i == 0) {
            wue wueVar = ((ge8) this.e).M0;
            rd8 rd8Var = new rd8(context);
            rd8Var.e = new js6(rd8Var, (byte) 12);
            TextView textView = new TextView(context);
            rd8Var.a = textView;
            textView.setGravity(5);
            textView.setTextColor(-1);
            textView.setTextSize(1, 12.0f);
            textView.setMaxLines(1);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            rd8Var.addView(textView, g2i.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            TextView textView2 = new TextView(context);
            rd8Var.b = textView2;
            bwe.X(textView2, ave.ig, wueVar);
            textView2.setTextSize(1, 12.0f);
            textView2.setGravity(5);
            textView2.setSingleLine(true);
            rd8Var.addView(textView2, g2i.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            td8 td8Var = new td8(context);
            Paint paint = new Paint();
            td8Var.a = paint;
            Paint paint2 = new Paint(1);
            td8Var.b = paint2;
            td8Var.c = pm.M(16.0f);
            td8Var.d = 0;
            td8Var.e = 0.0f;
            td8Var.f = false;
            paint.setColor(-11711155);
            paint2.setColor(-1);
            rd8Var.c = td8Var;
            rd8Var.addView(td8Var, g2i.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
            rd8Var.setSeekBarDelegate(new kv7(this, (byte) 14));
            qd8Var = rd8Var;
        } else {
            qd8 qd8Var2 = new qd8(context);
            qd8Var2.setOnClickListener(new ln6(this, (byte) 19));
            qd8Var = qd8Var2;
        }
        return new bb9(qd8Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final rc9 b0(ViewGroup viewGroup, int i) {
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        pe8 pe8Var = (pe8) this.e;
        boolean z = pe8Var.v0;
        Context context = (Context) this.d;
        if (i != 0) {
            if (i == 1) {
                ViewGroup frameLayout = new FrameLayout(context);
                frameLayout.setLayoutParams(new dc9(-1, -2));
                RadialProgressView radialProgressView = new RadialProgressView(context, null);
                radialProgressView.setProgressColor(-11371101);
                frameLayout.addView(radialProgressView, g2i.c(-1.0f, -1));
                viewGroup3 = frameLayout;
            } else if (i == 2) {
                viewGroup3 = new qia(1, null, context);
            } else if (i != 3) {
                hr3 hr3Var = new hr3(context, null);
                hr3Var.setForceDarkTheme(z);
                viewGroup3 = hr3Var;
            } else {
                rre rreVar = new rre(23, context, true);
                rreVar.setLayoutParams(new dc9(-1, -2));
                viewGroup2 = rreVar;
                if (z) {
                    bwe.W(rreVar.a, pe8Var.z0, null);
                    bwe.s(rreVar.e, ave.ah, null, PorterDuff.Mode.MULTIPLY);
                    viewGroup2 = rreVar;
                }
            }
            return new bb9(viewGroup3);
        }
        id8 id8Var = new id8(context, null);
        id8Var.setDelegate(new fx6((Object) this, (byte) 11));
        id8Var.getCheckFrame().setVisibility(pe8Var.X != 0 ? 8 : 0);
        viewGroup2 = id8Var;
        viewGroup3 = viewGroup2;
        return new bb9(viewGroup3);
    }

    private final rc9 c0(ViewGroup viewGroup, int i) {
        Context context = (Context) this.d;
        ue8 ue8Var = new ue8(context);
        ue8Var.setWillNotDraw(false);
        wf0 wf0Var = new wf0(context);
        ue8Var.a = wf0Var;
        wf0Var.setRoundRadius(pm.M(4.0f));
        ue8Var.addView(wf0Var, g2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        ue8Var.b = frameLayout;
        ue8Var.addView(frameLayout, g2i.e(42, 42, 53));
        te8 te8Var = new te8(context);
        ue8Var.e = te8Var;
        te8Var.setWillNotDraw(false);
        te8Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        ue8Var.addView(te8Var, g2i.e(-1, 16, 83));
        te8Var.addView(of4.m(context, R.drawable.ic_video), g2i.e(-2, -2, 19));
        TextView textView = new TextView(context);
        ue8Var.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        te8Var.addView(textView, g2i.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
        xg2 xg2Var = new xg2(24, null, context);
        ue8Var.c = xg2Var;
        xg2Var.setDrawBackgroundAsArc(11);
        xg2Var.b(ave.Q9, ave.R9, ave.P9);
        ue8Var.addView(xg2Var, g2i.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
        xg2Var.setVisibility(0);
        ue8Var.setFocusable(true);
        frameLayout.setOnClickListener(new ln6(this, (byte) 23));
        return new bb9(ue8Var);
    }

    private final rc9 d0(ViewGroup viewGroup, int i) {
        View view;
        fn8 fn8Var = (fn8) this.e;
        boolean z = fn8Var.g0;
        Object obj = this.d;
        Context context = (Context) obj;
        if (i == 0) {
            View xi5Var = new xi5((Context) obj, ave.F6, 21, 15, false, null);
            bwe.h(ave.X5, null, xi5Var);
            view = xi5Var;
        } else if (i == 1) {
            view = new iga(context, (dd8) null);
        } else if (i != 2) {
            byte b = 3;
            if (i != 3) {
                byte b2 = 7;
                if (i == 4) {
                    bn8 bn8Var = new bn8(this, context, z ? 1 : 0);
                    bn8Var.e();
                    bwe.h(ave.X5, null, bn8Var);
                    bn8Var.d(new m00(this, bn8Var, b2));
                    view = bn8Var;
                } else if (i == 6) {
                    View vreVar = new vre(context);
                    bwe.h(ave.X5, null, vreVar);
                    view = vreVar;
                } else if (i != 7) {
                    dn8 dn8Var = new dn8(this, context, z ? 1 : 0, new ln6(fn8Var, (byte) 27));
                    bwe.h(ave.X5, null, dn8Var);
                    dn8Var.d(new m00(this, dn8Var, (byte) 9));
                    dn8Var.setShowNextButton(true);
                    EditTextBoldCursor textView = dn8Var.getTextView();
                    textView.setImeOptions(textView.getImeOptions() | 5);
                    textView.setOnEditorActionListener(new bh(this, dn8Var, b));
                    textView.setOnKeyListener(new z6(dn8Var, (byte) 5));
                    view = dn8Var;
                } else {
                    cn8 cn8Var = new cn8(this, context, z ? 1 : 0);
                    cn8Var.e();
                    bwe.h(ave.X5, null, cn8Var);
                    cn8Var.d(new m00(this, cn8Var, (byte) 8));
                    view = cn8Var;
                }
            } else {
                View rreVar = new rre(context);
                bwe.h(ave.X5, null, rreVar);
                view = rreVar;
            }
        } else {
            view = new hse(context);
        }
        return zo6.j(view, view, -1, -2);
    }

    private final rc9 e0(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Object obj = this.d;
        Context context = (Context) obj;
        if (i == 0) {
            nn6 nn6Var = new nn6(7, 6, null, (Context) obj, true);
            nn6Var.setDelegate(new kv7(this, (byte) 26));
            frameLayout = nn6Var;
        } else if (i == 1) {
            frameLayout = new hse(context);
        } else if (i == 2) {
            frameLayout = new kn6(context, null);
        } else if (i != 4) {
            xi5 xi5Var = new xi5((Context) obj, ave.F6, 21, 11, false, null);
            xi5Var.setHeight(43);
            frameLayout = xi5Var;
        } else {
            rre rreVar = new rre(viewGroup.getContext());
            rreVar.k(rf6.M0(2131747447, null), false);
            rreVar.g(-1, ave.j7);
            frameLayout = rreVar;
        }
        return new bb9(frameLayout);
    }

    private final rc9 f0(ViewGroup viewGroup, int i) {
        View igaVar;
        Context context = (Context) this.d;
        if (i == 0) {
            igaVar = new iga(context, (dd8) null);
        } else if (i == 1) {
            igaVar = new pte(context);
            bwe.h(ave.X5, null, igaVar);
        } else if (i == 2) {
            igaVar = new xi5(context);
            bwe.h(ave.X5, null, igaVar);
        } else if (i == 3) {
            igaVar = new vre(context);
            bwe.h(ave.X5, null, igaVar);
        } else if (i == 4) {
            igaVar = new hse(context);
        } else if (i != 6) {
            igaVar = new g29((ProxyListActivity) this.e, context);
            bwe.h(ave.X5, null, igaVar);
        } else {
            igaVar = new fqa(context, null);
            bwe.h(ave.X5, null, igaVar);
        }
        return zo6.j(igaVar, igaVar, -1, -2);
    }

    private final rc9 g0(ViewGroup viewGroup, int i) {
        fo5 fo5Var;
        View view;
        View view2;
        g99 g99Var = (g99) this.e;
        Context context = (Context) this.d;
        if (i != 0) {
            if (i == 2) {
                hse hseVar = new hse(context);
                hseVar.setText(rf6.M0(2131751275, null));
                view2 = hseVar;
            } else if (i == 3) {
                f99 f99Var = new f99(g99Var, context);
                f99Var.a(false);
                view = f99Var;
            } else if (i != 4) {
                view2 = new uc0(context, true, true);
            } else {
                View b72Var = new b72(context, (byte) 23);
                b72Var.setTag(-33024);
                view2 = b72Var;
            }
            return new bb9(view2);
        }
        fo5Var = ((e) g99Var).parentLayout;
        pxe pxeVar = new pxe(context, fo5Var, 2);
        pxeVar.setImportantForAccessibility(4);
        pxeVar.y = g99Var;
        view = pxeVar;
        view2 = view;
        return new bb9(view2);
    }

    private final rc9 h0(ViewGroup viewGroup, int i) {
        View view;
        u7a u7aVar = (u7a) this.e;
        int i2 = u7aVar.w;
        j63 j63Var = u7aVar.s;
        byte b = 17;
        byte b2 = 1;
        byte b3 = 0;
        switch (i) {
            case 0:
                view = new p7a(this, u7aVar.getContext(), b3);
                break;
            case 1:
                c97 c97Var = d89.L;
                view = new q7a(i2, this, j63Var, u7aVar.getContext());
                break;
            case 2:
            case 9:
            default:
                view = new p7a(this, u7aVar.getContext(), b2);
                break;
            case 3:
                view = new gm4(u7aVar.getContext(), 70, (byte) 0);
                break;
            case 4:
                zm4 zm4Var = new zm4(u7aVar.getContext(), j63Var);
                zm4Var.setIsSingleCell(true);
                zm4Var.setViewType(28);
                zm4Var.x = false;
                view = zm4Var;
                break;
            case 5:
            case 7:
            case 8:
            case 10:
                byte b4 = 5;
                l32 l32Var = new l32(u7aVar.J.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, this, j63Var, u7aVar.getContext());
                ysa ysaVar = l32Var.d;
                if (i == 7) {
                    ysaVar.setVisibility(8);
                    l32Var.setSubtitle(rf6.M0(2131747703, null));
                } else if (i == 8) {
                    ysaVar.setVisibility(8);
                    l32Var.setSubtitle(rf6.M0(2131747758, null));
                } else if (i == 10) {
                    ysaVar.setVisibility(0);
                    ysaVar.setText(rf6.M0(2131745085, null));
                    l32Var.setSubtitle(rf6.M0(2131745087, null));
                } else if (u7aVar.J.j) {
                    ysaVar.setVisibility(8);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pm.X2(rf6.M0(2131750794, null)));
                    boolean R3 = gg7.w1(i2).R3();
                    aa6 aa6Var = l32Var.e;
                    if (!R3) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) pm.S2(rf6.M0(2131750793, null), -1, 0, new d5a(u7aVar, b4), null));
                        String M0 = rf6.M0(2131748646, null);
                        d5a d5aVar = new d5a(u7aVar, b4);
                        ((LinearLayout.LayoutParams) aa6Var.getLayoutParams()).topMargin = pm.M(12.0f);
                        TextView textView = new TextView(l32Var.getContext());
                        textView.setText(M0);
                        int i3 = ave.Bi;
                        wue wueVar = l32Var.n;
                        bwe.X(textView, i3, wueVar);
                        textView.setPadding(pm.M(45.0f), pm.M(12.0f), pm.M(45.0f), pm.M(12.0f));
                        textView.setGravity(17);
                        textView.setTypeface(pm.o());
                        textView.setTextSize(1, 15.0f);
                        yi8 yi8Var = new yi8(l32Var.getContext(), (byte) 18);
                        yi8Var.setOnClickListener(new nea(d5aVar, b));
                        int M = pm.M(8.0f);
                        int i4 = ave.xi;
                        int u0 = ave.u0(i4, wueVar);
                        int p = en2.p(ave.u0(i3, wueVar), 30);
                        rq9 h0 = ave.h0(M, M, M, M, u0, p, p);
                        xve M2 = bwe.M(i4);
                        xve g = bwe.g(i3, 30);
                        yi8Var.setBackground(h0);
                        bwe.j(yi8Var, h0, M2, g, wueVar);
                        u8i.b(yi8Var, 0.05f, 1.5f);
                        yi8Var.addView(textView);
                        nve nveVar = l32Var.a;
                        nveVar.setClipChildren(false);
                        nveVar.addView(yi8Var, g2i.t(-2, -2, 1, 0, 28, 0, 4));
                    }
                    aa6Var.setText(spannableStringBuilder);
                } else {
                    ysaVar.setVisibility(0);
                    if (u7aVar.J.f) {
                        ysaVar.setText(rf6.M0(2131747711, null));
                        l32Var.setSubtitle(rf6.M0(2131747709, null));
                    } else {
                        ysaVar.setText(rf6.M0(2131747668, null));
                        l32Var.setSubtitle(rf6.M0(2131747667, null));
                    }
                }
                l32Var.e(false, false);
                view = l32Var;
                break;
            case 6:
                zm4 zm4Var2 = new zm4(u7aVar.getContext(), j63Var);
                zm4Var2.setIsSingleCell(true);
                zm4Var2.setIgnoreHeightCheck(true);
                zm4Var2.setItemsCount(20);
                zm4Var2.setViewType(28);
                zm4Var2.x = false;
                view = zm4Var2;
                break;
            case 11:
            case 12:
                aa6 aa6Var2 = new aa6(u7aVar.getContext(), null);
                aa6Var2.setTextSize(1, 13.0f);
                bwe.X(aa6Var2, ave.s6, j63Var);
                bwe.G(aa6Var2, ave.D6, j63Var);
                int M3 = pm.M(16.0f);
                int M4 = pm.M(21.0f);
                aa6Var2.setPadding(M4, M3, M4, M3);
                aa6Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                aa6Var2.setGravity(17);
                aa6Var2.setDisablePaddingsOffsetY(true);
                if (i == 11) {
                    aa6Var2.setText(pm.S2(rf6.M0(2131743860, null), -1, 0, new d5a(this, (byte) 4), null));
                } else {
                    aa6Var2.setText(rf6.M0(2131745086, null));
                }
                aa6Var2.setLayoutParams(new dc9(-1, -2));
                view = aa6Var2;
                break;
        }
        return new bb9(view);
    }

    @Override // vb9
    public final void A(rc9 rc9Var) {
        switch (this.c) {
            case 2:
                View view = rc9Var.a;
                if (view instanceof nn6) {
                    ((nn6) view).a();
                    break;
                }
                break;
            case 14:
                View view2 = rc9Var.a;
                if (view2 instanceof nn6) {
                    ((nn6) view2).a();
                    break;
                }
                break;
            case 15:
                View view3 = rc9Var.a;
                if (view3 instanceof nn6) {
                    ((nn6) view3).a();
                    break;
                }
                break;
        }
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
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
            case 1:
                int b2 = rc9Var.b();
                i72 i72Var = (i72) obj;
                if (b2 == i72Var.J0 || b2 == i72Var.V0 || b2 == i72Var.Q0 || b2 == i72Var.U0 || b2 == i72Var.R0 || b2 == i72Var.W0 || b2 == i72Var.S0 || b2 == i72Var.T0 || b2 == i72Var.X0 || b2 == i72Var.Y0 || b2 == i72Var.c1.b || b2 == i72Var.b1.b || b2 == i72Var.a1) {
                    break;
                }
                break;
            case 2:
                int i47 = rc9Var.f;
                if (i47 == 0 || i47 == 2) {
                    break;
                }
            case 3:
                break;
            case 4:
                int b3 = rc9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                i = dataAutoDownloadActivity.photosRow;
                if (b3 != i) {
                    i2 = dataAutoDownloadActivity.videosRow;
                    if (b3 != i2) {
                        i3 = dataAutoDownloadActivity.filesRow;
                        if (b3 != i3) {
                            i4 = dataAutoDownloadActivity.storiesRow;
                            if (b3 != i4) {
                            }
                        }
                    }
                }
                break;
            case 5:
                int b4 = rc9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s) {
                    i5 = dataSettingsActivity.useLessDataForCallsRow;
                    if (b4 != i5 && b4 != dataSettingsActivity.w) {
                        i6 = dataSettingsActivity.proxyRow;
                        if (b4 != i6) {
                            i7 = dataSettingsActivity.clearDraftsRow;
                            if (b4 != i7 && b4 != dataSettingsActivity.I && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.J && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.O && b4 != dataSettingsActivity.N && b4 != dataSettingsActivity.n) {
                                i8 = dataSettingsActivity.saveToGalleryGroupsRow;
                                if (b4 != i8) {
                                    i9 = dataSettingsActivity.saveToGalleryPeerRow;
                                    if (b4 != i9) {
                                        i10 = dataSettingsActivity.saveToGalleryChannelsRow;
                                        if (b4 != i10) {
                                            i11 = dataSettingsActivity.resetDownloadRow;
                                            if (b4 != i11) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                if (qp8.G(3)[rc9Var.f] == 1) {
                    break;
                }
                break;
            case 10:
                int b5 = rc9Var.b();
                ug5 ug5Var = (ug5) obj;
                if (b5 == ug5Var.r || b5 == ug5Var.n || b5 == ug5Var.s || b5 == 0) {
                    break;
                }
                break;
            case 11:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
            case 12:
                break;
            case 13:
                int b6 = rc9Var.b();
                wl6 wl6Var = (wl6) obj;
                if (b6 == wl6Var.c || b6 == wl6Var.d || b6 == wl6Var.e || b6 == wl6Var.f || b6 == wl6Var.h || b6 == wl6Var.r) {
                    break;
                }
                break;
            case 14:
                int b7 = rc9Var.b();
                zn6 zn6Var = (zn6) obj;
                if (zn6Var.U == b7 || zn6Var.y == b7 || ((b7 >= zn6Var.H && b7 < zn6Var.I) || ((b7 >= zn6Var.L && b7 < zn6Var.M) || b7 == zn6Var.R || (b7 >= zn6Var.Y && b7 < zn6Var.Z)))) {
                    break;
                }
                break;
            case 15:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
            case 16:
                int b8 = rc9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b8 != notificationsSettingsActivity.y && b8 != notificationsSettingsActivity.H && b8 != notificationsSettingsActivity.I && b8 != notificationsSettingsActivity.O && b8 != notificationsSettingsActivity.Q && b8 != notificationsSettingsActivity.W && b8 != notificationsSettingsActivity.R && b8 != notificationsSettingsActivity.P && b8 != notificationsSettingsActivity.V && b8 != notificationsSettingsActivity.J && b8 != notificationsSettingsActivity.K && b8 != notificationsSettingsActivity.S && b8 != notificationsSettingsActivity.r && b8 != notificationsSettingsActivity.s && b8 != notificationsSettingsActivity.X && b8 != notificationsSettingsActivity.N) {
                    break;
                }
                break;
            case 17:
                int b9 = rc9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i12 = passcodeActivity.fingerprintRow;
                if (b9 != i12) {
                    i13 = passcodeActivity.autoLockRow;
                    if (b9 != i13 && b9 != passcodeActivity.R) {
                        i14 = passcodeActivity.changePasscodeRow;
                        if (b9 != i14) {
                            i15 = passcodeActivity.disablePasscodeRow;
                            if (b9 != i15 && b9 != passcodeActivity.N && b9 != passcodeActivity.O) {
                            }
                        }
                    }
                }
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                pe8 pe8Var = (pe8) obj;
                if (pe8Var.N == null) {
                    if (TextUtils.isEmpty(pe8Var.w)) {
                        if (rc9Var.f != 3) {
                        }
                    } else if (rc9Var.b() >= pe8Var.f.size()) {
                    }
                }
                break;
            case 21:
                break;
            case 22:
                int b10 = rc9Var.b();
                fn8 fn8Var = (fn8) obj;
                if (b10 != fn8Var.m0 && b10 != fn8Var.y0 && b10 != fn8Var.z0) {
                    if (!fn8Var.M || b10 < (i16 = fn8Var.r0) || b10 >= fn8Var.H + i16) {
                        if (b10 != fn8Var.s0 && b10 != fn8Var.v0 && b10 != fn8Var.w0 && (fn8Var.R != 0 || b10 != fn8Var.x0)) {
                        }
                    } else if (b10 - i16 < fn8Var.y) {
                    }
                    break;
                } else {
                    break;
                }
                break;
            case 23:
                break;
            case 24:
                int b11 = rc9Var.b();
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                i17 = privacySettingsActivity.passcodeRow;
                if (b11 != i17) {
                    i18 = privacySettingsActivity.passwordRow;
                    if (b11 != i18) {
                        i19 = privacySettingsActivity.passkeysRow;
                        if (b11 != i19) {
                            i20 = privacySettingsActivity.blockedRow;
                            if (b11 != i20 && b11 != privacySettingsActivity.s) {
                                i21 = privacySettingsActivity.secretWebpageRow;
                                if (b11 != i21) {
                                    i22 = privacySettingsActivity.webSessionsRow;
                                    if (b11 != i22 && (b11 != privacySettingsActivity.n || privacySettingsActivity.getContactsController().t(1))) {
                                        i23 = privacySettingsActivity.lastSeenRow;
                                        if (b11 != i23 || privacySettingsActivity.getContactsController().t(0)) {
                                            i24 = privacySettingsActivity.callsRow;
                                            if (b11 != i24 || privacySettingsActivity.getContactsController().t(2)) {
                                                i25 = privacySettingsActivity.profilePhotoRow;
                                                if (b11 != i25 || privacySettingsActivity.getContactsController().t(4)) {
                                                    i26 = privacySettingsActivity.bioRow;
                                                    if (b11 != i26 || privacySettingsActivity.getContactsController().t(9)) {
                                                        i27 = privacySettingsActivity.musicRow;
                                                        if (b11 != i27 || privacySettingsActivity.getContactsController().t(14)) {
                                                            i28 = privacySettingsActivity.birthdayRow;
                                                            if (b11 != i28 || privacySettingsActivity.getContactsController().t(11)) {
                                                                i29 = privacySettingsActivity.giftsRow;
                                                                if (b11 != i29 || privacySettingsActivity.getContactsController().t(12)) {
                                                                    i30 = privacySettingsActivity.forwardsRow;
                                                                    if (b11 != i30 || privacySettingsActivity.getContactsController().t(5)) {
                                                                        i31 = privacySettingsActivity.phoneNumberRow;
                                                                        if (b11 != i31 || privacySettingsActivity.getContactsController().t(6)) {
                                                                            i32 = privacySettingsActivity.voicesRow;
                                                                            if (b11 != i32 || privacySettingsActivity.getContactsController().t(8)) {
                                                                                i33 = privacySettingsActivity.noncontactsRow;
                                                                                if (b11 != i33) {
                                                                                    i34 = privacySettingsActivity.deleteAccountRow;
                                                                                    if (b11 != i34 || privacySettingsActivity.getContactsController().K != 2) {
                                                                                        i35 = privacySettingsActivity.newChatsRow;
                                                                                        if (b11 != i35 || privacySettingsActivity.getContactsController().J != 2) {
                                                                                            i36 = privacySettingsActivity.emailLoginRow;
                                                                                            if (b11 != i36) {
                                                                                                i37 = privacySettingsActivity.paymentsClearRow;
                                                                                                if (b11 != i37) {
                                                                                                    i38 = privacySettingsActivity.secretMapRow;
                                                                                                    if (b11 != i38) {
                                                                                                        i39 = privacySettingsActivity.contactsSyncRow;
                                                                                                        if (b11 != i39 && b11 != privacySettingsActivity.K) {
                                                                                                            i40 = privacySettingsActivity.contactsDeleteRow;
                                                                                                            if (b11 != i40) {
                                                                                                                i41 = privacySettingsActivity.contactsSuggestRow;
                                                                                                                if (b11 != i41) {
                                                                                                                    i42 = privacySettingsActivity.autoDeleteMesages;
                                                                                                                    if (b11 != i42 && b11 != privacySettingsActivity.L) {
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                break;
            case 25:
                int i48 = rc9Var.f;
                if (i48 == 0 || i48 == 2 || i48 == 4) {
                    break;
                }
            case 26:
                int b12 = rc9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i43 = proxyListActivity.useProxyRow;
                if (b12 != i43 && b12 != proxyListActivity.w) {
                    i44 = proxyListActivity.proxyAddRow;
                    if (b12 != i44 && b12 != proxyListActivity.H && (b12 < proxyListActivity.n || b12 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 27:
                int i49 = rc9Var.f;
                if (i49 == 3 || i49 == 2) {
                    break;
                }
            case 28:
                if (rc9Var.f == 1) {
                    break;
                }
                break;
            default:
                int b13 = rc9Var.b();
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i45 = sessionsActivity.terminateAllSessionsRow;
                if (b13 != i45 && ((b13 < sessionsActivity.N || b13 >= sessionsActivity.O) && ((b13 < sessionsActivity.P || b13 >= sessionsActivity.Q) && ((b13 < sessionsActivity.J || b13 >= sessionsActivity.K) && b13 != sessionsActivity.y)))) {
                    i46 = sessionsActivity.ttlRow;
                    if (b13 != i46) {
                    }
                }
                break;
        }
        return true;
    }

    public final void E() {
        poa poaVar;
        poa poaVar2;
        poa poaVar3;
        poa poaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        poaVar = ((e) proxyListActivity).simpleActionBar;
        boolean M = poaVar.M();
        if (size <= 0) {
            if (M) {
                poaVar2 = ((e) proxyListActivity).simpleActionBar;
                poaVar2.L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        poaVar3 = ((e) proxyListActivity).simpleActionBar;
        poaVar3.Z(size, M);
        if (M) {
            return;
        }
        poaVar4 = ((e) proxyListActivity).simpleActionBar;
        poaVar4.g0();
        int i2 = proxyListActivity.n;
        n(i2, proxyListActivity.r - i2, 2);
    }

    public final void F() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        proxyListActivity.I.clear();
        int i = proxyListActivity.n;
        n(i, proxyListActivity.r - i, 1);
        E();
    }

    @Override // vb9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                return ((tt) obj2).K;
            case 1:
                return ((i72) obj2).f1;
            case 2:
                wa2 wa2Var = (wa2) obj2;
                if (!wa2Var.x || wa2Var.y) {
                    return wa2Var.Q;
                }
                return 0;
            case 3:
                return ((ArrayList) obj).size();
            case 4:
                return ((DataAutoDownloadActivity) obj2).y;
            case 5:
                return ((DataSettingsActivity) obj2).X;
            case 6:
                return ((qi4) obj2).h.size();
            case 7:
                hj4 hj4Var = (hj4) obj2;
                if (hj4Var.f.isEmpty()) {
                    return 0;
                }
                return ((int) Math.ceil(r0.size() / hj4Var.s)) + (!hj4Var.R ? 1 : 0);
            case 8:
                int size = ((jj4) obj2).t1.size();
                return size < 10 ? size + 1 : size;
            case 9:
                return ((rn4) obj2).I.size();
            case 10:
                ug5 ug5Var = (ug5) obj2;
                if (ug5Var.e) {
                    return 0;
                }
                return ug5Var.x;
            case 11:
                return ((ch5) obj2).K;
            case 12:
                return ((oz5) obj2).r1.size();
            case 13:
                return ((wl6) obj2).w;
            case 14:
                return ((zn6) obj2).b0;
            case 15:
                return ((da7) obj2).U;
            case 16:
                return ((NotificationsSettingsActivity) obj2).Y;
            case 17:
                return ((PasscodeActivity) obj2).T;
            case 18:
                if (((ad8) obj2).d != null) {
                    return (int) Math.ceil(r0.size() / r4.n);
                }
                return 0;
            case 19:
                return ((ge8) obj2).J;
            case 20:
                pe8 pe8Var = (pe8) obj2;
                ArrayList arrayList = pe8Var.n;
                ArrayList arrayList2 = pe8Var.f;
                ur6 ur6Var = pe8Var.N;
                if (ur6Var != null) {
                    return ur6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!pe8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(pe8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                ki8 ki8Var = photoViewer.d;
                if (ki8Var == null || ki8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 22:
                return ((fn8) obj2).B0;
            case 23:
                return ((zq8) obj2).n.d.size();
            case 24:
                return ((PrivacySettingsActivity) obj2).S;
            case 25:
                return ((xs8) obj2).e;
            case 26:
                return ((ProxyListActivity) obj2).e;
            case 27:
                g99 g99Var = (g99) obj2;
                return g99Var.f + (g99Var.e < 0 ? g99Var.getMediaDataController().h.size() : 0) + 1;
            case 28:
                return ((ArrayList) obj).size();
            default:
                return ((SessionsActivity) obj2).V;
        }
    }

    @Override // vb9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int hash;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 6:
                return ((qi4) obj).p0.get(i);
            case 19:
            case 20:
                return i;
            case 26:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f) {
                    return -1L;
                }
                if (i == proxyListActivity.s) {
                    return -2L;
                }
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    return -3L;
                }
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    return -4L;
                }
                if (i == proxyListActivity.h) {
                    return -6L;
                }
                if (i == proxyListActivity.H) {
                    return -8L;
                }
                if (i == proxyListActivity.w) {
                    return -9L;
                }
                if (i == proxyListActivity.x) {
                    return -10L;
                }
                if (i == proxyListActivity.y) {
                    return -11L;
                }
                if (i < proxyListActivity.n || i >= proxyListActivity.r) {
                    return -7L;
                }
                return ((nia) proxyListActivity.J.get(i - r9)).hashCode();
            case 29:
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i4 = sessionsActivity.terminateAllSessionsRow;
                if (i == i4) {
                    hash = Objects.hash(0, 0);
                } else if (i == sessionsActivity.H) {
                    hash = Objects.hash(0, 1);
                } else if (i == sessionsActivity.R) {
                    hash = Objects.hash(0, 2);
                } else if (i == sessionsActivity.L) {
                    hash = Objects.hash(0, 3);
                } else if (i == sessionsActivity.U) {
                    hash = Objects.hash(0, 4);
                } else if (i == sessionsActivity.X) {
                    hash = Objects.hash(0, 5);
                } else if (i == sessionsActivity.S) {
                    hash = Objects.hash(0, 6);
                } else if (i == sessionsActivity.x) {
                    hash = Objects.hash(0, 7);
                } else if (i == sessionsActivity.M) {
                    hash = Objects.hash(0, 8);
                } else if (i == sessionsActivity.I) {
                    hash = Objects.hash(0, 9);
                } else if (i == sessionsActivity.W) {
                    hash = Objects.hash(0, 10);
                } else if (i == sessionsActivity.y) {
                    hash = Objects.hash(0, 11);
                } else {
                    int i6 = sessionsActivity.N;
                    if (i < i6 || i >= sessionsActivity.O) {
                        int i7 = sessionsActivity.P;
                        if (i < i7 || i >= sessionsActivity.Q) {
                            int i8 = sessionsActivity.J;
                            if (i >= i8 && i < sessionsActivity.K) {
                                TLObject tLObject = (TLObject) sessionsActivity.e.get(i - i8);
                                if (tLObject instanceof ykb) {
                                    hash = Objects.hash(2, Long.valueOf(((ykb) tLObject).hash));
                                } else {
                                    if (tLObject instanceof ncd) {
                                        hash = Objects.hash(2, Long.valueOf(((ncd) tLObject).hash));
                                    }
                                    hash = Objects.hash(0, -1);
                                }
                            } else if (i == sessionsActivity.T) {
                                hash = Objects.hash(0, 12);
                            } else {
                                i5 = sessionsActivity.ttlRow;
                                if (i == i5) {
                                    hash = Objects.hash(0, 13);
                                }
                                hash = Objects.hash(0, -1);
                            }
                        } else {
                            hash = Objects.hash(3, Long.valueOf(((hub) sessionsActivity.f.get(i - i7)).bot_id));
                        }
                    } else {
                        TLObject tLObject2 = (TLObject) sessionsActivity.d.get(i - i6);
                        if (tLObject2 instanceof ykb) {
                            hash = Objects.hash(1, Long.valueOf(((ykb) tLObject2).hash));
                        } else {
                            if (tLObject2 instanceof ncd) {
                                hash = Objects.hash(1, Long.valueOf(((ncd) tLObject2).hash));
                            }
                            hash = Objects.hash(0, -1);
                        }
                    }
                }
                return hash;
            default:
                return super.c(i);
        }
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        int i47;
        int i48;
        int i49;
        int i50;
        int i51;
        int i52;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                tt ttVar = (tt) obj;
                if (i < ttVar.y || i >= ttVar.H) {
                    if (i == ttVar.I) {
                        return 1;
                    }
                    if (i == ttVar.J || i == ttVar.x) {
                        return 2;
                    }
                }
                return 0;
            case 1:
                i72 i72Var = (i72) obj;
                if (i == i72Var.Q0 || i == i72Var.U0 || i == i72Var.V0 || i == i72Var.R0 || i == i72Var.S0 || i == i72Var.T0 || i == i72Var.W0 || i == i72Var.b1.b || i == i72Var.c1.b) {
                    return 10;
                }
                if (i == i72Var.A0 || i == i72Var.H0 || i == i72Var.L0 || i == i72Var.D0) {
                    return 0;
                }
                if (i == i72Var.G0) {
                    return 1;
                }
                if (i == i72Var.K0 || i == i72Var.M0 || i == i72Var.F0 || i == i72Var.Z0) {
                    return 2;
                }
                if (i == i72Var.J0 || i == i72Var.X0 || i == i72Var.a1) {
                    return 3;
                }
                if (i == i72Var.B0) {
                    return 4;
                }
                if (i == i72Var.C0) {
                    return 11;
                }
                if (i == i72Var.E0) {
                    return 7;
                }
                if (i == i72Var.N0 || i == i72Var.O0 || i == i72Var.Y0) {
                    return 6;
                }
                if (i == i72Var.P0) {
                    return 8;
                }
                return i == 0 ? 9 : 5;
            case 2:
                wa2 wa2Var = (wa2) obj;
                if (i == 0) {
                    return 3;
                }
                if (i == wa2Var.J || i == wa2Var.M) {
                    return 2;
                }
                if (i < wa2Var.K || i >= wa2Var.L) {
                    return i == wa2Var.O ? 4 : 1;
                }
                return 0;
            case 3:
            case 23:
            default:
                return super.d(i);
            case 4:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                i2 = dataAutoDownloadActivity.autoDownloadRow;
                if (i == i2) {
                    return 0;
                }
                if (i == dataAutoDownloadActivity.s) {
                    return 1;
                }
                if (i == dataAutoDownloadActivity.r || i == dataAutoDownloadActivity.w) {
                    return 2;
                }
                i3 = dataAutoDownloadActivity.usageProgressRow;
                if (i == i3) {
                    return 3;
                }
                i4 = dataAutoDownloadActivity.photosRow;
                if (i != i4) {
                    i5 = dataAutoDownloadActivity.videosRow;
                    if (i != i5) {
                        i6 = dataAutoDownloadActivity.filesRow;
                        if (i != i6) {
                            i7 = dataAutoDownloadActivity.storiesRow;
                            if (i != i7) {
                                return 5;
                            }
                        }
                    }
                }
                return 4;
            case 5:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (i == dataSettingsActivity.r || i == dataSettingsActivity.x || i == dataSettingsActivity.R || i == dataSettingsActivity.T || i == dataSettingsActivity.P || i == dataSettingsActivity.U || i == dataSettingsActivity.W) {
                    return 0;
                }
                if (i == dataSettingsActivity.d || i == dataSettingsActivity.y || i == dataSettingsActivity.Q || i == 0 || i == dataSettingsActivity.S || i == dataSettingsActivity.M || i == dataSettingsActivity.V) {
                    return 2;
                }
                if (i == dataSettingsActivity.I || i == dataSettingsActivity.H || i == dataSettingsActivity.J || i == dataSettingsActivity.K || i == dataSettingsActivity.N || i == dataSettingsActivity.O) {
                    return 3;
                }
                if (i == dataSettingsActivity.L) {
                    return 4;
                }
                if (i != dataSettingsActivity.e && i != dataSettingsActivity.h && i != dataSettingsActivity.f) {
                    i8 = dataSettingsActivity.saveToGalleryGroupsRow;
                    if (i != i8) {
                        i9 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i != i9) {
                            i10 = dataSettingsActivity.saveToGalleryChannelsRow;
                            if (i != i10) {
                                return (i == dataSettingsActivity.s || i == dataSettingsActivity.w || i == dataSettingsActivity.n) ? 6 : 1;
                            }
                        }
                    }
                }
                return 5;
            case 6:
                return 0;
            case 7:
                hj4 hj4Var = (hj4) obj;
                return i < ((int) Math.ceil((double) (((float) hj4Var.f.size()) / ((float) hj4Var.s)))) ? 0 : 1;
            case 8:
                return 0;
            case 9:
                return qp8.F(((jn4) ((rn4) obj).I.get(i)).b);
            case 10:
                ug5 ug5Var = (ug5) obj;
                if (i != ug5Var.n && i != ug5Var.s && i != ug5Var.r) {
                    if (i == ug5Var.w || i == ug5Var.h) {
                        return 1;
                    }
                    if (i == 0) {
                        return 2;
                    }
                }
                return 0;
            case 11:
                ch5 ch5Var = (ch5) obj;
                if ((i < ch5Var.I || i >= ch5Var.J) && i != ch5Var.N) {
                    if (i == ch5Var.H || i == ch5Var.L) {
                        return 4;
                    }
                    if (i == ch5Var.y || i == ch5Var.O) {
                        return 1;
                    }
                    if (i == ch5Var.M) {
                        return 5;
                    }
                }
                return 0;
            case 12:
                return 0;
            case 13:
                wl6 wl6Var = (wl6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == wl6Var.c || i == wl6Var.d || i == wl6Var.e || i == wl6Var.f || i == wl6Var.h) {
                    return 1;
                }
                if (i == wl6Var.n) {
                    return 2;
                }
                return i != wl6Var.r ? 4 : 3;
            case 14:
                zn6 zn6Var = (zn6) obj;
                if (i == zn6Var.r) {
                    return 0;
                }
                if (i != zn6Var.s && i != zn6Var.P && i != zn6Var.W && i != zn6Var.T) {
                    if (i == zn6Var.w) {
                        return 2;
                    }
                    if (i == zn6Var.y) {
                        return 3;
                    }
                    if (i == zn6Var.x || i == zn6Var.N || i == zn6Var.Q || i == zn6Var.V || i == zn6Var.X) {
                        return 4;
                    }
                    if ((i >= zn6Var.H && i < zn6Var.I) || (i >= zn6Var.L && i < zn6Var.M)) {
                        return 5;
                    }
                    if (i == zn6Var.J) {
                        return 6;
                    }
                    if (i == zn6Var.O) {
                        return 7;
                    }
                    if (i == zn6Var.R) {
                        return 8;
                    }
                    if (i == zn6Var.S) {
                        return 9;
                    }
                    if (i == zn6Var.U) {
                        return 10;
                    }
                    if (i >= zn6Var.Y && i < zn6Var.Z) {
                        return 10;
                    }
                    if (i == zn6Var.K) {
                        return 11;
                    }
                }
                return 1;
            case 15:
                da7 da7Var = (da7) obj;
                if (da7Var.V.contains(Integer.valueOf(i))) {
                    return 1;
                }
                if (i == da7Var.L || i == da7Var.S) {
                    return 2;
                }
                if (i == da7Var.O) {
                    return 3;
                }
                if (i == da7Var.P) {
                    return 4;
                }
                if (i == da7Var.R) {
                    return 5;
                }
                if (i == da7Var.T) {
                    return 6;
                }
                return i != da7Var.Q ? 0 : 7;
            case 16:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (i == notificationsSettingsActivity.O || i == notificationsSettingsActivity.Q || i == notificationsSettingsActivity.W || i == notificationsSettingsActivity.K || i == notificationsSettingsActivity.R || i == notificationsSettingsActivity.I || i == notificationsSettingsActivity.y || i == notificationsSettingsActivity.r) {
                    return 0;
                }
                i11 = notificationsSettingsActivity.inappSoundRow;
                if (i != i11) {
                    i12 = notificationsSettingsActivity.inappVibrateRow;
                    if (i != i12 && i != notificationsSettingsActivity.x) {
                        i13 = notificationsSettingsActivity.inappPreviewRow;
                        if (i != i13) {
                            i14 = notificationsSettingsActivity.contactJoinedRow;
                            if (i != i14) {
                                i15 = notificationsSettingsActivity.pinnedMessageRow;
                                if (i != i15 && i != notificationsSettingsActivity.w) {
                                    i16 = notificationsSettingsActivity.badgeNumberMutedRow;
                                    if (i != i16) {
                                        i17 = notificationsSettingsActivity.badgeNumberMessagesRow;
                                        if (i != i17) {
                                            i18 = notificationsSettingsActivity.badgeNumberShowRow;
                                            if (i != i18) {
                                                i19 = notificationsSettingsActivity.inappPriorityRow;
                                                if (i != i19) {
                                                    i20 = notificationsSettingsActivity.inchatSoundRow;
                                                    if (i != i20 && i != notificationsSettingsActivity.T) {
                                                        i21 = notificationsSettingsActivity.accountsAllRow;
                                                        if (i != i21) {
                                                            i22 = notificationsSettingsActivity.resetNotificationsRow;
                                                            if (i == i22) {
                                                                return 2;
                                                            }
                                                            i23 = notificationsSettingsActivity.privateRow;
                                                            if (i != i23) {
                                                                i24 = notificationsSettingsActivity.groupRow;
                                                                if (i != i24) {
                                                                    i25 = notificationsSettingsActivity.channelsRow;
                                                                    if (i != i25) {
                                                                        i26 = notificationsSettingsActivity.storiesRow;
                                                                        if (i != i26) {
                                                                            i27 = notificationsSettingsActivity.reactionsRow;
                                                                            if (i != i27) {
                                                                                if (i == notificationsSettingsActivity.N || i == notificationsSettingsActivity.H || i == notificationsSettingsActivity.P || i == notificationsSettingsActivity.V || i == notificationsSettingsActivity.J || i == notificationsSettingsActivity.S || i == notificationsSettingsActivity.X) {
                                                                                    return 4;
                                                                                }
                                                                                return i != notificationsSettingsActivity.s ? 5 : 6;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            return 3;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return 1;
            case 17:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i28 = passcodeActivity.fingerprintRow;
                if (i != i28 && i != passcodeActivity.R && i != passcodeActivity.O && i != passcodeActivity.N) {
                    i29 = passcodeActivity.changePasscodeRow;
                    if (i != i29) {
                        i30 = passcodeActivity.autoLockRow;
                        if (i != i30) {
                            i31 = passcodeActivity.disablePasscodeRow;
                            if (i != i31) {
                                if (i == passcodeActivity.L || i == passcodeActivity.S || i == passcodeActivity.K || i == passcodeActivity.P) {
                                    return 2;
                                }
                                if (i == passcodeActivity.Q || i == passcodeActivity.M) {
                                    return 3;
                                }
                                if (i == 0) {
                                    return 4;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return 0;
            case 18:
                return 0;
            case 19:
                ge8 ge8Var = (ge8) obj;
                return (i == ge8Var.H || i == ge8Var.I) ? 1 : 0;
            case 20:
                pe8 pe8Var = (pe8) obj;
                ArrayList arrayList = pe8Var.f;
                if (pe8Var.c0) {
                    return 2;
                }
                if (pe8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        return i == pe8Var.n.size() ? 4 : 3;
                    }
                    if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 21:
                return 0;
            case 22:
                fn8 fn8Var = (fn8) obj;
                if (i == fn8Var.l0 || i == fn8Var.q0 || i == fn8Var.u0) {
                    return 0;
                }
                if (i == fn8Var.p0) {
                    return 1;
                }
                if (i == fn8Var.t0 || i == fn8Var.A0 || i == fn8Var.o0) {
                    return 2;
                }
                if (i == fn8Var.s0) {
                    return 3;
                }
                if (i == fn8Var.m0) {
                    return 4;
                }
                if (i != fn8Var.n0) {
                    return (i == fn8Var.v0 || i == fn8Var.w0 || i == fn8Var.x0 || i == fn8Var.y0 || i == fn8Var.z0) ? 6 : 5;
                }
                return 7;
            case 24:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                if (i != privacySettingsActivity.K) {
                    i32 = privacySettingsActivity.lastSeenRow;
                    if (i != i32) {
                        i33 = privacySettingsActivity.phoneNumberRow;
                        if (i != i33) {
                            i34 = privacySettingsActivity.deleteAccountRow;
                            if (i != i34) {
                                i35 = privacySettingsActivity.webSessionsRow;
                                if (i != i35 && i != privacySettingsActivity.n) {
                                    i36 = privacySettingsActivity.paymentsClearRow;
                                    if (i != i36) {
                                        i37 = privacySettingsActivity.secretMapRow;
                                        if (i != i37) {
                                            i38 = privacySettingsActivity.contactsDeleteRow;
                                            if (i != i38 && i != privacySettingsActivity.L) {
                                                if (i == privacySettingsActivity.h || i == privacySettingsActivity.I || i == privacySettingsActivity.r || i == privacySettingsActivity.w || i == privacySettingsActivity.R || i == privacySettingsActivity.M || i == privacySettingsActivity.P || i == privacySettingsActivity.y) {
                                                    return 1;
                                                }
                                                if (i == 0 || i == privacySettingsActivity.H || i == privacySettingsActivity.f || i == privacySettingsActivity.Q || i == privacySettingsActivity.J || i == privacySettingsActivity.O || i == privacySettingsActivity.x) {
                                                    return 2;
                                                }
                                                i39 = privacySettingsActivity.secretWebpageRow;
                                                if (i != i39) {
                                                    i40 = privacySettingsActivity.contactsSyncRow;
                                                    if (i != i40) {
                                                        i41 = privacySettingsActivity.contactsSuggestRow;
                                                        if (i != i41) {
                                                            i42 = privacySettingsActivity.newChatsRow;
                                                            if (i != i42) {
                                                                if (i == privacySettingsActivity.N) {
                                                                    return 4;
                                                                }
                                                                i43 = privacySettingsActivity.autoDeleteMesages;
                                                                if (i == i43 || i == privacySettingsActivity.s) {
                                                                    return 5;
                                                                }
                                                                i44 = privacySettingsActivity.emailLoginRow;
                                                                if (i == i44) {
                                                                    return 5;
                                                                }
                                                                i45 = privacySettingsActivity.passwordRow;
                                                                if (i == i45) {
                                                                    return 5;
                                                                }
                                                                i46 = privacySettingsActivity.passkeysRow;
                                                                if (i == i46) {
                                                                    return 5;
                                                                }
                                                                i47 = privacySettingsActivity.passcodeRow;
                                                                if (i == i47) {
                                                                    return 5;
                                                                }
                                                                i48 = privacySettingsActivity.blockedRow;
                                                                if (i == i48) {
                                                                    return 5;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                return 3;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return 0;
            case 25:
                xs8 xs8Var = (xs8) obj;
                if (i == xs8Var.x) {
                    return 4;
                }
                if (i == xs8Var.n) {
                    return 3;
                }
                if (i == xs8Var.f) {
                    return 2;
                }
                return (i == xs8Var.h || i == xs8Var.w) ? 1 : 0;
            case 26:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f || i == proxyListActivity.s) {
                    return 0;
                }
                i49 = proxyListActivity.proxyAddRow;
                if (i == i49 || i == proxyListActivity.H) {
                    return 1;
                }
                i50 = proxyListActivity.useProxyRow;
                if (i == i50 || i == proxyListActivity.w) {
                    return 3;
                }
                if (i == proxyListActivity.h) {
                    return 2;
                }
                if (i != proxyListActivity.x) {
                    return (i < proxyListActivity.n || i >= proxyListActivity.r) ? 4 : 5;
                }
                return 6;
            case 27:
                g99 g99Var = (g99) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == g99Var.c) {
                    return 2;
                }
                if (i != g99Var.e) {
                    return i == b() - 1 ? 4 : 1;
                }
                return 3;
            case 28:
                return ((o7a) ((ArrayList) this.d).get(i)).a;
            case 29:
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i51 = sessionsActivity.terminateAllSessionsRow;
                if (i != i51) {
                    if (i == sessionsActivity.H || i == sessionsActivity.R || i == sessionsActivity.L || i == sessionsActivity.U || i == sessionsActivity.X || i == sessionsActivity.S) {
                        return 1;
                    }
                    if (i == sessionsActivity.x || i == sessionsActivity.M || i == sessionsActivity.I || i == sessionsActivity.W) {
                        return 2;
                    }
                    if (i == sessionsActivity.y || ((i >= sessionsActivity.N && i < sessionsActivity.O) || ((i >= sessionsActivity.P && i < sessionsActivity.Q) || (i >= sessionsActivity.J && i < sessionsActivity.K)))) {
                        return 4;
                    }
                    if (i == sessionsActivity.T) {
                        return 5;
                    }
                    i52 = sessionsActivity.ttlRow;
                    if (i == i52) {
                        return 6;
                    }
                }
                return 0;
        }
    }

    public final void i0(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        nia niaVar = (nia) proxyListActivity.J.get(i - i2);
        if (arrayList.contains(niaVar)) {
            arrayList.remove(niaVar);
        } else {
            arrayList.add(niaVar);
        }
        h(i, 1);
        E();
    }

    public final void j0() {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        u7a u7aVar = (u7a) this.e;
        t7a t7aVar = u7aVar.I;
        int i = 0;
        if (u7aVar.U) {
            arrayList.add(new o7a(0));
            arrayList.add(new o7a(6));
        } else {
            arrayList.add(new o7a(0));
            if (t7aVar != null) {
                j7a j7aVar = t7aVar.s;
                boolean z = t7aVar.j;
                if (t7aVar.b() <= 0 && (z || (!t7aVar.e && !t7aVar.m))) {
                    if (!TextUtils.isEmpty(j7aVar.c)) {
                        arrayList.add(new o7a(7));
                    } else if (z) {
                        arrayList.add(new o7a(5));
                    } else if (t7aVar.a <= 0) {
                        arrayList.add(new o7a(5));
                    } else if (j7aVar.b) {
                        arrayList.add(new o7a(8));
                    } else {
                        arrayList.add(new o7a(10));
                    }
                }
            }
            if (t7aVar != null) {
                ArrayList arrayList2 = t7aVar.g;
                ArrayList arrayList3 = t7aVar.i;
                if (t7aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new o7a((o0d) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new o7a((s0d) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (t7aVar != null) {
                if (t7aVar.e || t7aVar.m) {
                    if (t7aVar.b() <= 0) {
                        arrayList.add(new o7a(6));
                    } else {
                        arrayList.add(new o7a(4));
                    }
                } else if (t7aVar.k) {
                    arrayList.add(new o7a(11));
                } else {
                    j7a j7aVar2 = t7aVar.s;
                    if (t7aVar.b() < t7aVar.a && TextUtils.isEmpty(j7aVar2.c) && !j7aVar2.b) {
                        arrayList.add(new o7a(12));
                    }
                }
            }
        }
        arrayList.add(new o7a(9));
        f();
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        String str;
        int i2;
        int i3;
        boolean z;
        String i0;
        int i4;
        int i5;
        int i6;
        int i7;
        String M0;
        int i8;
        ks3 o;
        int i9;
        int i10;
        int i11;
        int i12;
        StringBuilder sb;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = 0;
        switch (this.c) {
            case 0:
                View view = rc9Var.a;
                tt ttVar = (tt) this.e;
                ArrayList arrayList = ttVar.h;
                if (d(i) != 0) {
                    if (d(i) == 2) {
                        hse hseVar = (hse) view;
                        if (i != ttVar.x) {
                            hseVar.setTopPadding(10);
                            hseVar.setBottomPadding(17);
                            hseVar.setText(null);
                            break;
                        } else {
                            hseVar.setTopPadding(17);
                            hseVar.setBottomPadding(10);
                            if (ttVar.L == 5) {
                                i2 = 2131754088;
                                str = null;
                            } else {
                                str = null;
                                i2 = 2131754077;
                            }
                            hseVar.setText(rf6.M0(i2, str));
                            break;
                        }
                    }
                } else {
                    int i18 = i - ttVar.y;
                    rt rtVar = (rt) view;
                    szc szcVar = (szc) arrayList.get(i18);
                    rtVar.b(szcVar, i18 != arrayList.size() - 1);
                    w09 w09Var = rtVar.f;
                    i3 = ((e) ttVar).currentAccount;
                    boolean E0 = cw6.e0(i3).E0(szcVar.set.id, true);
                    rtVar.a(E0, false, false);
                    bm6 bm6Var = ttVar.a;
                    if (E0) {
                        bm6Var.l(szcVar.set.id);
                        if (w09Var != null) {
                            w09Var.a(false, false);
                        }
                    } else {
                        r13 = bm6Var.h(szcVar.set.id) >= 0;
                        if (w09Var != null) {
                            w09Var.a(r13, false);
                        }
                    }
                    rtVar.setOnCheckedChangeListener(new n(this, szcVar, (byte) 13));
                    break;
                }
                break;
            case 1:
                Context context = (Context) this.d;
                i72 i72Var = (i72) this.e;
                boolean z2 = i72Var.t0;
                lkf lkfVar = i72Var.b1;
                lkf lkfVar2 = i72Var.c1;
                wue wueVar = i72Var.c;
                boolean z3 = i72Var.M;
                int i19 = rc9Var.f;
                View view2 = rc9Var.a;
                if (i19 == 0) {
                    xi5 xi5Var = (xi5) view2;
                    if (i != i72Var.A0) {
                        if (i != i72Var.D0) {
                            xi5Var.getTextView().setGravity((rf6.a0 ? 5 : 3) | 16);
                            if (i != i72Var.H0) {
                                if (i == i72Var.L0) {
                                    xi5Var.setText(rf6.M0(2131745018, null));
                                    break;
                                }
                            } else if (!z2) {
                                xi5Var.setText(rf6.M0(z3 ? 2131743483 : 2131754199, null));
                                break;
                            } else {
                                xi5Var.setText(rf6.M0(2131745978, null));
                                break;
                            }
                        } else {
                            xi5Var.getTextView().setGravity(19);
                            xi5Var.setText(rf6.M0(2131754466, null));
                            break;
                        }
                    } else {
                        xi5Var.getTextView().setGravity(19);
                        xi5Var.setText(rf6.M0(z3 ? 2131743465 : 2131746696, null));
                        break;
                    }
                } else if (i19 == 6) {
                    vre vreVar = (vre) view2;
                    if (i != i72Var.N0) {
                        if (i != i72Var.O0) {
                            if (i == i72Var.Y0) {
                                vreVar.f(rf6.M0(2131746670, null), i72Var.o0, false);
                                vreVar.e(null, true);
                                break;
                            }
                        } else {
                            vreVar.f(rf6.M0(2131743503, null), i72Var.v0, false);
                            vreVar.e(null, true);
                            break;
                        }
                    } else {
                        vreVar.f(rf6.M0(2131743504, null), i72Var.u0, i72Var.O0 != -1);
                        vreVar.e(null, true);
                        break;
                    }
                } else if (i19 == 2) {
                    hse hseVar2 = (hse) view2;
                    hseVar2.setFixedSize(0);
                    new in2(new ColorDrawable(ave.u0(ave.U6, wueVar)), ave.Y0(context, R.drawable.greydivider_bottom, ave.V6)).x = true;
                    if (i != i72Var.F0) {
                        if (i != i72Var.M0) {
                            int i20 = i72Var.b0 - i72Var.e0;
                            if (i20 > 0) {
                                if (!z3) {
                                    if (i != i72Var.Z0) {
                                        hseVar2.setText(rf6.a0(null, null, 2131754463, rf6.G(i20, "Option", new Object[0])));
                                        break;
                                    } else {
                                        hseVar2.setText(rf6.M0(2131746669, null));
                                        break;
                                    }
                                } else {
                                    hseVar2.setText(rf6.H(',', "TodoNewTaskInfo", i20));
                                    break;
                                }
                            } else {
                                hseVar2.setText(rf6.M0(z3 ? 2131743519 : 2131754462, null));
                                break;
                            }
                        } else {
                            hseVar2.setFixedSize(12);
                            hseVar2.setText(null);
                            break;
                        }
                    } else {
                        hseVar2.setText(rf6.M0(2131754465, null));
                        break;
                    }
                } else if (i19 == 3) {
                    rre rreVar = (rre) view2;
                    if (i != i72Var.a1) {
                        if (i != i72Var.X0) {
                            rreVar.g(-1, ave.Rl);
                            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                            int u0 = ave.u0(ave.H6, wueVar);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                            drawable2.setColorFilter(new PorterDuffColorFilter(ave.u0(ave.e7, wueVar), mode));
                            i72Var.D1 = drawable;
                            i72Var.E1 = drawable2;
                            rreVar.p(rf6.M0(z3 ? 2131743479 : 2131754464, null), new in2(drawable, drawable2), false);
                            rreVar.y = 20;
                            rreVar.s = 58;
                            break;
                        } else {
                            i72Var.i0(rreVar, false);
                            break;
                        }
                    } else {
                        String M02 = rf6.M0(2131746676, null);
                        ArrayList arrayList2 = i72Var.e1;
                        if (arrayList2.isEmpty()) {
                            i0 = rf6.M0(2131745340, null);
                            z = false;
                        } else {
                            z = false;
                            i0 = arrayList2.size() == 1 ? rf6.i0(2131750439, (String) arrayList2.get(0)) : rf6.G(arrayList2.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                        }
                        rreVar.q(M02, i0, z, true);
                        break;
                    }
                } else if (i19 == 9) {
                    view2.requestLayout();
                    break;
                } else if (i19 == 10) {
                    gn8 gn8Var = (gn8) view2;
                    gn8Var.setDivider(false);
                    if (i == i72Var.Q0) {
                        gn8Var.a(rf6.M0(2131746655, null), rf6.M0(2131746654, null), xo5.c, R.drawable.filled_poll_view_24, !i72Var.p0);
                    } else {
                        if (i == i72Var.U0) {
                            gn8Var.a(rf6.M0(2131746680, null), rf6.M0(2131746679, null), xo5.f, R.drawable.filled_poll_multiple_24, i72Var.q0);
                        } else if (i == i72Var.S0) {
                            gn8Var.a(rf6.M0(2131746678, null), rf6.M0(2131746677, null), xo5.w, R.drawable.filled_poll_revote_24, i72Var.j0);
                        } else if (i == i72Var.R0) {
                            gn8Var.a(rf6.M0(2131746682, null), rf6.M0(2131746681, null), xo5.s, R.drawable.filled_poll_add_24, i72Var.l0);
                        } else if (i == i72Var.T0) {
                            gn8Var.a(rf6.M0(2131746653, null), rf6.M0(2131746652, null), xo5.h, R.drawable.filled_poll_shuffle_24, i72Var.k0);
                        } else if (i == i72Var.V0) {
                            gn8Var.a(rf6.M0(2131746657, null), rf6.M0(2131746656, null), xo5.n, R.drawable.filled_poll_correct_24, i72Var.r0);
                        } else if (i == lkfVar2.b) {
                            gn8Var.a(rf6.M0(2131746668, null), rf6.M0(2131746667, null), xo5.e, R.drawable.filled_location, lkfVar2.a);
                        } else if (i == lkfVar.b) {
                            gn8Var.a(rf6.M0(2131746660, null), rf6.M0(2131746659, null), xo5.d, R.drawable.msg_folders_groups, lkfVar.a);
                        } else if (i == i72Var.W0) {
                            gn8Var.a(rf6.M0(2131746666, null), rf6.M0(2131746665, null), xo5.r, R.drawable.filled_poll_deadline_24, (i72Var.m0 == 0 && i72Var.n0 == 0) ? false : true);
                            gn8Var = gn8Var;
                            gn8Var.setDivider((i72Var.m0 == 0 && i72Var.n0 == 0) ? false : true);
                        }
                        gn8Var = gn8Var;
                    }
                    if (i != i72Var.V0) {
                        if (i != i72Var.R0) {
                            gn8Var.getCheckBox().a.a(false, false);
                            break;
                        } else {
                            Switch checkBox = gn8Var.getCheckBox();
                            if (!i72Var.r0 && !i72Var.p0) {
                                r13 = false;
                            }
                            checkBox.a.a(r13, false);
                            break;
                        }
                    } else {
                        gn8Var.getCheckBox().a.a(z2, false);
                        break;
                    }
                }
                break;
            case 2:
                wa2 wa2Var = (wa2) this.e;
                boolean z4 = wa2Var.s;
                int i21 = rc9Var.f;
                View view3 = rc9Var.a;
                if (i21 == 0) {
                    nn6 nn6Var = (nn6) view3;
                    nn6Var.setTag(Integer.valueOf(i));
                    iqb iqbVar = (iqb) wa2Var.w.get(i - wa2Var.K);
                    String K = gd2.K(false, iqbVar);
                    String i22 = TextUtils.isEmpty(K) ? null : c50.i("@", K);
                    if (i == wa2Var.L - 1 && wa2Var.h.linked_chat_id == 0) {
                        r13 = false;
                    }
                    nn6Var.c(iqbVar, null, i22, r13);
                    break;
                } else if (i21 == 1) {
                    hse hseVar3 = (hse) view3;
                    if (i != wa2Var.P) {
                        if (i == wa2Var.N) {
                            if (!z4) {
                                hseVar3.setText(rf6.M0(2131751306, null));
                                break;
                            } else {
                                hseVar3.setText(rf6.M0(2131751310, null));
                                break;
                            }
                        }
                    } else {
                        hseVar3.setText(rf6.M0(2131752228, null));
                        break;
                    }
                } else if (i21 == 2) {
                    kn6 kn6Var = (kn6) view3;
                    if (!z4) {
                        int i23 = ave.j7;
                        kn6Var.a(i23, i23);
                        kn6Var.b(R.drawable.msg_remove, 5, rf6.M0(2131751296, null), false);
                        break;
                    } else if (wa2Var.h.linked_chat_id == 0) {
                        kn6Var.a(ave.p6, ave.o6);
                        kn6Var.b(R.drawable.msg_groups, 5, rf6.M0(2131751308, null), true);
                        break;
                    } else {
                        int i24 = ave.j7;
                        kn6Var.a(i24, i24);
                        kn6Var.b(R.drawable.msg_remove, 5, rf6.M0(2131751294, null), false);
                        break;
                    }
                }
                break;
            case 3:
                yw2 yw2Var = (yw2) rc9Var.a;
                szc szcVar2 = (szc) ((ArrayList) this.d).get(i);
                wf0 wf0Var = yw2Var.a;
                yw2Var.d = szcVar2;
                boolean z5 = szcVar2 instanceof xzc;
                kpa kpaVar = yw2Var.b;
                if (!z5) {
                    kpaVar.l(szcVar2.set.title, false);
                    TLRPC.Document document = szcVar2.cover;
                    if (document == null) {
                        wf0Var.k(null, null, null, null, null, 0);
                        break;
                    } else {
                        TLRPC.PhotoSize y = le4.y(document.thumbs, 90, false, null, false);
                        ijb f = lr3.f(szcVar2.cover, ave.U6, 1.0f, yw2Var.c);
                        TLRPC.Document document2 = szcVar2.cover;
                        if (f == null) {
                            wf0Var.o(tq5.d(y, document2), null, "webp", null, szcVar2);
                            break;
                        } else if (y == null) {
                            wf0Var.o(tq5.c(document2), null, "webp", f, szcVar2);
                            break;
                        } else {
                            wf0Var.o(tq5.d(y, document2), null, "webp", f, szcVar2);
                            break;
                        }
                    }
                } else {
                    kpaVar.l(rf6.M0(2131747863, null), false);
                    wf0Var.setImageResource(R.drawable.msg_addbot);
                    break;
                }
            case 4:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) this.e;
                int i25 = dataAutoDownloadActivity.f;
                ks3 ks3Var = dataAutoDownloadActivity.K;
                int i26 = rc9Var.f;
                View view4 = rc9Var.a;
                if (i26 == 0) {
                    vre vreVar2 = (vre) view4;
                    i4 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i4) {
                        vreVar2.setDrawCheckRipple(true);
                        vreVar2.f(rf6.M0(2131753784, null), ks3Var.g, false);
                        vreVar2.setTag(Integer.valueOf(ks3Var.g ? ave.Z5 : ave.Y5));
                        bwe.h(ks3Var.g ? ave.Z5 : ave.Y5, null, vreVar2);
                        break;
                    }
                } else if (i26 == 2) {
                    xi5 xi5Var2 = (xi5) view4;
                    if (i != dataAutoDownloadActivity.r) {
                        if (i == dataAutoDownloadActivity.w) {
                            xi5Var2.setText(rf6.M0(2131753762, null));
                            break;
                        }
                    } else {
                        xi5Var2.setText(rf6.M0(2131753793, null));
                        break;
                    }
                } else if (i26 == 3) {
                    dataAutoDownloadActivity.y0((fqa) view4);
                    break;
                } else if (i26 == 4) {
                    iu7 iu7Var = (iu7) view4;
                    iu7Var.setDrawLine(true);
                    i5 = dataAutoDownloadActivity.photosRow;
                    if (i == i5) {
                        M0 = rf6.M0(2131753771, null);
                        r9 = 1;
                    } else {
                        i6 = dataAutoDownloadActivity.videosRow;
                        if (i == i6) {
                            M0 = rf6.M0(2131753760, null);
                            r9 = 4;
                        } else {
                            i7 = dataAutoDownloadActivity.storiesRow;
                            if (i == i7) {
                                M0 = rf6.M0(2131753763, null);
                                iu7Var.setDrawLine(false);
                            } else {
                                M0 = rf6.M0(2131753792, null);
                                r9 = 8;
                            }
                        }
                    }
                    if (i25 == 0) {
                        i15 = ((e) dataAutoDownloadActivity).currentAccount;
                        o = ls3.q(i15).n();
                    } else if (i25 == 1) {
                        i9 = ((e) dataAutoDownloadActivity).currentAccount;
                        o = ls3.q(i9).p();
                    } else {
                        i8 = ((e) dataAutoDownloadActivity).currentAccount;
                        o = ls3.q(i8).o();
                    }
                    long j = o.b[ls3.x(r9)];
                    StringBuilder sb2 = new StringBuilder();
                    i10 = dataAutoDownloadActivity.storiesRow;
                    if (i != i10) {
                        int i27 = 0;
                        i11 = 0;
                        while (true) {
                            int[] iArr = o.a;
                            if (i27 < iArr.length) {
                                if ((iArr[i27] & r9) != 0) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    if (i27 == 0) {
                                        sb2.append(rf6.M0(2131753795, null));
                                    } else if (i27 == 1) {
                                        sb2.append(rf6.M0(2131753768, null));
                                    } else if (i27 == 2) {
                                        sb2.append(rf6.M0(2131753789, null));
                                    } else if (i27 == 3) {
                                        sb2.append(rf6.M0(2131753796, null));
                                    }
                                    i11++;
                                }
                                i27++;
                            } else {
                                if (i11 == 4) {
                                    sb2.setLength(0);
                                    i13 = dataAutoDownloadActivity.photosRow;
                                    if (i == i13) {
                                        sb2.append(rf6.M0(2131753780, null));
                                    } else {
                                        sb2.append(rf6.a0("AutoDownloadUpToOnAllChats", null, 2131753761, pm.j0(j, false, false)));
                                    }
                                } else if (i11 == 0) {
                                    sb2.append(rf6.M0(2131753782, null));
                                } else {
                                    i12 = dataAutoDownloadActivity.photosRow;
                                    sb = i == i12 ? new StringBuilder(rf6.a0("AutoDownloadOnFor", null, 2131753779, sb2.toString())) : new StringBuilder(rf6.a0("AutoDownloadOnUpToFor", null, 2131753774, pm.j0(j, false, false), sb2.toString()));
                                }
                                sb = sb2;
                            }
                        }
                    } else if (o.e) {
                        sb = new StringBuilder(rf6.a0("AutoDownloadOn", null, 2131753781, sb2.toString()));
                        i11 = 1;
                    } else {
                        sb = new StringBuilder(rf6.a0("AutoDownloadOff", null, 2131753782, sb2.toString()));
                        i11 = 0;
                    }
                    if (dataAutoDownloadActivity.h) {
                        iu7Var.setChecked(i11 != 0);
                    }
                    boolean z6 = i11 != 0;
                    i14 = dataAutoDownloadActivity.storiesRow;
                    iu7Var.b(M0, sb, 0, z6, 0, true, i != i14, false);
                    break;
                } else if (i26 == 5) {
                    hse hseVar4 = (hse) view4;
                    if (i != dataAutoDownloadActivity.x) {
                        if (i == dataAutoDownloadActivity.n) {
                            if (dataAutoDownloadActivity.r != -1) {
                                hseVar4.setText(null);
                                hseVar4.setFixedSize(12);
                                hseVar4.setImportantForAccessibility(4);
                                break;
                            } else {
                                if (i25 == 0) {
                                    hseVar4.setText(rf6.M0(2131753777, null));
                                } else if (i25 == 1) {
                                    hseVar4.setText(rf6.M0(2131753772, null));
                                } else if (i25 == 2) {
                                    hseVar4.setText(rf6.M0(2131753775, null));
                                }
                                hseVar4.setImportantForAccessibility(1);
                                break;
                            }
                        }
                    } else {
                        hseVar4.setText(rf6.M0(2131753797, null));
                        hseVar4.setFixedSize(0);
                        hseVar4.setImportantForAccessibility(1);
                        break;
                    }
                }
                break;
            case 5:
                G(rc9Var, i);
                break;
            case 6:
                oi4 oi4Var = (oi4) rc9Var.a;
                r9 = oi4Var.b != null ? oi4Var.getId() : -1;
                mi4 mi4Var = (mi4) ((qi4) this.e).h.get(i);
                oi4Var.b = mi4Var;
                oi4Var.e = i;
                oi4Var.setContentDescription(mi4Var.b);
                oi4Var.requestLayout();
                boolean z7 = oi4Var.n;
                mi4 mi4Var2 = oi4Var.b;
                if (z7 != (mi4Var2 != null && mi4Var2.g)) {
                    pn.release(oi4Var, oi4Var.r);
                    pn.release(oi4Var, oi4Var.S);
                    pn.release(oi4Var, oi4Var.U);
                    pn.release(oi4Var, oi4Var.W);
                    if (oi4Var.p0) {
                        oi4Var.r = pn.update(oi4Var.b.g ? 26 : 0, oi4Var, oi4Var.r, oi4Var.s);
                        oi4Var.S = pn.update(oi4Var.b.g ? 26 : 0, oi4Var, oi4Var.S, oi4Var.T);
                        oi4Var.U = pn.update(oi4Var.b.g ? 26 : 0, oi4Var, oi4Var.U, oi4Var.V);
                        oi4Var.W = pn.update(oi4Var.b.g ? 26 : 0, oi4Var, oi4Var.W, oi4Var.a0);
                    }
                    oi4Var.n = oi4Var.b.g;
                }
                if (r9 != oi4Var.getId()) {
                    oi4Var.o0 = oi4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 7:
                hj4 hj4Var = (hj4) this.e;
                bj4 bj4Var = hj4Var.W;
                ArrayList arrayList3 = hj4Var.f;
                int i28 = rc9Var.f;
                View view5 = rc9Var.a;
                if (i28 != 0) {
                    if (i28 != 3) {
                        if (i28 == 1) {
                            int ceil = (int) Math.ceil(arrayList3.size() / hj4Var.s);
                            byte b = hj4Var.s;
                            ((zm4) view5).w = b - ((ceil * b) - arrayList3.size());
                            break;
                        }
                    } else {
                        hh3 hh3Var = (hh3) view5;
                        hh3Var.w2 = i != b() - 1;
                        z77 z77Var = (z77) arrayList3.get(i);
                        r13 = hh3Var.getMessage() != null && hh3Var.getMessage().j1() == z77Var.j1();
                        hh3Var.R = hj4Var.t0;
                        hh3Var.b0(z77.E0(z77Var.k), z77Var, z77Var.k.date, false, false);
                        if (!hj4Var.s0.R()) {
                            hh3Var.a0(false, r13);
                            break;
                        } else {
                            int j1 = z77Var.j1();
                            bj4Var.a = z77.E0(z77Var.k);
                            bj4Var.b = j1;
                            hh3Var.a0(hj4Var.s0.g(bj4Var), r13);
                            break;
                        }
                    }
                } else {
                    xla xlaVar = (xla) view5;
                    xlaVar.setItemsCount(hj4Var.s);
                    xlaVar.setIsFirst(i == 0);
                    int i29 = 0;
                    while (true) {
                        byte b2 = hj4Var.s;
                        if (i29 >= b2) {
                            xlaVar.requestLayout();
                            break;
                        } else {
                            int i30 = (b2 * i) + i29;
                            if (i30 < arrayList3.size()) {
                                z77 z77Var2 = (z77) arrayList3.get(i30);
                                xlaVar.c(i29, arrayList3.indexOf(z77Var2), z77Var2);
                                if (hj4Var.s0.R()) {
                                    int j12 = z77Var2.j1();
                                    bj4Var.a = z77.E0(z77Var2.k);
                                    bj4Var.b = j12;
                                    xlaVar.b(i29, hj4Var.s0.g(bj4Var), true);
                                } else {
                                    xlaVar.b(i29, false, true);
                                }
                            } else {
                                xlaVar.c(i29, i30, null);
                            }
                            i29++;
                        }
                    }
                }
                break;
            case 8:
                H(rc9Var, i);
                break;
            case 9:
                View view6 = rc9Var.a;
                jn4 jn4Var = (jn4) ((rn4) this.e).I.get(i);
                int i31 = jn4Var.b;
                gp gpVar = jn4Var.f;
                String str2 = jn4Var.a;
                int F = qp8.F(i31);
                if (F == 0) {
                    me meVar = (me) view6;
                    meVar.setTextColor(ave.v0(null, ave.d5, false));
                    meVar.a(0, str2);
                    break;
                } else if (F == 1) {
                    xi5 xi5Var3 = (xi5) view6;
                    xi5Var3.setTextColor(ave.v0(null, ave.F6, false));
                    xi5Var3.setText(str2);
                    break;
                } else if (F == 2) {
                    qn4 qn4Var = (qn4) view6;
                    qn4Var.f = str2.toString();
                    qn4Var.d = ((Float) gpVar.get(null)).floatValue();
                    qn4Var.b = jn4Var.d;
                    qn4Var.c = jn4Var.e;
                    qn4Var.e = gpVar;
                    qn4Var.invalidate();
                    break;
                }
                break;
            case 10:
                I(rc9Var, i);
                break;
            case 11:
                J(rc9Var, i);
                break;
            case 12:
                K(rc9Var, i);
                break;
            case 13:
                L(rc9Var, i);
                break;
            case 14:
                M(rc9Var, i);
                break;
            case 15:
                N(rc9Var, i);
                break;
            case 16:
                O(rc9Var, i);
                break;
            case 17:
                P(rc9Var, i);
                break;
            case 18:
                se8 se8Var = (se8) rc9Var.a;
                ad8 ad8Var = (ad8) this.e;
                se8Var.setAlbumsCount(ad8Var.n);
                while (true) {
                    byte b3 = ad8Var.n;
                    if (i17 >= b3) {
                        se8Var.requestLayout();
                        break;
                    } else {
                        int i32 = (b3 * i) + i17;
                        if (i32 < ad8Var.d.size()) {
                            se8Var.a(i17, (ur6) ad8Var.d.get(i32));
                        } else {
                            se8Var.a(i17, null);
                        }
                        i17++;
                    }
                }
            case 19:
                Q(rc9Var, i);
                break;
            case 20:
                R(rc9Var, i);
                break;
            case 21:
                S(rc9Var, i);
                break;
            case 22:
                T(rc9Var, i);
                break;
            case 23:
                U(rc9Var, i);
                break;
            case 24:
                V(rc9Var, i);
                break;
            case 25:
                W(rc9Var, i);
                break;
            case 26:
                X(rc9Var, i);
                break;
            case 27:
                Y(rc9Var, i);
                break;
            case 28:
                Z(rc9Var, i);
                break;
            default:
                int i33 = rc9Var.f;
                if (i33 == 0) {
                    rre rreVar2 = (rre) rc9Var.a;
                    i16 = ((SessionsActivity) this.e).terminateAllSessionsRow;
                    if (i != i16) {
                        if (i == ((SessionsActivity) this.e).T) {
                            int i34 = ave.k6;
                            rreVar2.g(i34, i34);
                            rreVar2.setTag(Integer.valueOf(i34));
                            rreVar2.o(R.drawable.msg_qrcode, rf6.M0(2131753848, null), !((SessionsActivity) this.e).d.isEmpty());
                            break;
                        }
                    } else {
                        int i35 = ave.j7;
                        rreVar2.g(i35, i35);
                        rreVar2.setTag(Integer.valueOf(i35));
                        if (!((SessionsActivity) this.e).w) {
                            rreVar2.o(R.drawable.msg_block2, rf6.M0(2131743621, null), false);
                            break;
                        } else {
                            rreVar2.o(R.drawable.msg_block2, rf6.M0(2131743620, null), false);
                            break;
                        }
                    }
                } else if (i33 == 1) {
                    hse hseVar5 = (hse) rc9Var.a;
                    hseVar5.setFixedSize(0);
                    SessionsActivity sessionsActivity = (SessionsActivity) this.e;
                    if (i != sessionsActivity.H) {
                        if (i != sessionsActivity.R) {
                            if (i != sessionsActivity.L) {
                                if (i == sessionsActivity.U || i == sessionsActivity.X || i == sessionsActivity.S) {
                                    hseVar5.setText("");
                                    hseVar5.setFixedSize(12);
                                    break;
                                }
                            } else {
                                hseVar5.setText(rf6.M0(2131748344, null));
                                break;
                            }
                        } else if (!sessionsActivity.w) {
                            if (!sessionsActivity.d.isEmpty()) {
                                hseVar5.setText(rf6.M0(2131745077, null));
                                break;
                            } else {
                                hseVar5.setText("");
                                break;
                            }
                        } else {
                            hseVar5.setText(rf6.M0(2131743616, null));
                            break;
                        }
                    } else if (!sessionsActivity.w) {
                        hseVar5.setText(rf6.M0(2131751997, null));
                        break;
                    } else {
                        hseVar5.setText(rf6.M0(2131751996, null));
                        break;
                    }
                } else if (i33 == 2) {
                    xi5 xi5Var4 = (xi5) rc9Var.a;
                    SessionsActivity sessionsActivity2 = (SessionsActivity) this.e;
                    if (i != sessionsActivity2.x) {
                        if (i != sessionsActivity2.M) {
                            if (i != sessionsActivity2.I) {
                                if (i == sessionsActivity2.W) {
                                    xi5Var4.setText(rf6.M0(2131743619, null));
                                    break;
                                }
                            } else {
                                xi5Var4.setText(rf6.M0(2131748345, null));
                                break;
                            }
                        } else if (!sessionsActivity2.w) {
                            xi5Var4.setText(rf6.M0(2131747298, null));
                            break;
                        } else {
                            xi5Var4.setText(rf6.M0(2131747295, null));
                            break;
                        }
                    } else {
                        xi5Var4.setText(rf6.M0(2131751616, null));
                        break;
                    }
                } else if (i33 != 5) {
                    View view7 = rc9Var.a;
                    if (i33 == 6) {
                        pte pteVar = (pte) view7;
                        int i36 = ((SessionsActivity) this.e).s;
                        pteVar.c(rf6.M0(2131748914, null), (i36 <= 30 || i36 > 183) ? i36 == 365 ? rf6.G(i36 / 365, "Years", new Object[0]) : rf6.G(i36 / 7, "Weeks", new Object[0]) : rf6.G(i36 / 30, "Months", new Object[0]), true, false);
                        break;
                    } else {
                        yca ycaVar = (yca) view7;
                        SessionsActivity sessionsActivity3 = (SessionsActivity) this.e;
                        if (i != sessionsActivity3.y) {
                            int i37 = sessionsActivity3.N;
                            if (i >= i37 && i < sessionsActivity3.O) {
                                ycaVar.c((TLObject) sessionsActivity3.d.get(i - i37), i != ((SessionsActivity) this.e).O - 1);
                                break;
                            } else {
                                int i38 = sessionsActivity3.P;
                                if (i >= i38 && i < sessionsActivity3.Q) {
                                    int i39 = i - i38;
                                    ArrayList arrayList4 = sessionsActivity3.f;
                                    if (arrayList4 != null && i39 >= 0 && i39 < arrayList4.size()) {
                                        hub hubVar = (hub) ((SessionsActivity) this.e).f.get(i39);
                                        SessionsActivity sessionsActivity4 = (SessionsActivity) this.e;
                                        ycaVar.c(hubVar, (i == sessionsActivity4.Q - 1 || i == sessionsActivity4.O - 1) ? false : true);
                                        break;
                                    }
                                } else {
                                    int i40 = sessionsActivity3.J;
                                    if (i >= i40 && i < sessionsActivity3.K) {
                                        ycaVar.c((TLObject) sessionsActivity3.e.get(i - i40), i != ((SessionsActivity) this.e).K - 1);
                                        break;
                                    }
                                }
                            }
                        } else {
                            ykb ykbVar = sessionsActivity3.h;
                            if (ykbVar == null) {
                                ykb ykbVar2 = new ykb();
                                ykbVar2.flags = 1;
                                ykbVar2.current = true;
                                ykbVar2.platform = "Android";
                                ykbVar2.device_model = Build.MANUFACTURER + " " + Build.MODEL;
                                StringBuilder sb3 = new StringBuilder("SDK ");
                                sb3.append(Build.VERSION.SDK_INT);
                                ykbVar2.system_version = sb3.toString();
                                ykbVar2.app_name = "Telegram Android";
                                ykbVar2.app_version = "";
                                try {
                                    PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                                    ykbVar2.app_version = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                                    boolean z8 = n21.a;
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append(ykbVar2.app_version);
                                    sb4.append(" beta");
                                    ykbVar2.app_version = sb4.toString();
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                                ykbVar2.country = "";
                                ykbVar2.region = "";
                                ykbVar2.ip = "";
                                ykbVar = ykbVar2;
                            }
                            if (((SessionsActivity) this.e).d.isEmpty() && ((SessionsActivity) this.e).e.isEmpty() && ((SessionsActivity) this.e).T == -1) {
                                r13 = false;
                            }
                            ycaVar.c(ykbVar, r13);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // vb9
    public final void w(rc9 rc9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 26:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i3 = rc9Var.f;
                View view = rc9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    g29 g29Var = (g29) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != g29Var.h) {
                        g29Var.h = contains;
                        g29Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        g29Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (rc9Var.f != 3 || !list.contains(0)) {
                    t(rc9Var, i);
                    break;
                } else {
                    vre vreVar = (vre) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            vreVar.setChecked(oia.W0);
                            break;
                        }
                    } else {
                        vreVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(rc9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v153, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, yca] */
    /* JADX WARN: Type inference failed for: r0v22, types: [ea2] */
    /* JADX WARN: Type inference failed for: r0v65, types: [xi4, zm4] */
    /* JADX WARN: Type inference failed for: r0v72, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object, qn4] */
    /* JADX WARN: Type inference failed for: r0v81, types: [ah5] */
    /* JADX WARN: Type inference failed for: r0v90, types: [android.view.View, cse] */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.view.View, android.view.ViewGroup, c6] */
    /* JADX WARN: Type inference failed for: r23v2, types: [java.lang.Object, w86] */
    /* JADX WARN: Type inference failed for: r3v20, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, ta2] */
    /* JADX WARN: Type inference failed for: r4v4, types: [c72] */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v4, types: [int] */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View xi5Var;
        FrameLayout nn6Var;
        View view;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        View tg5Var;
        View view2;
        View view3;
        wue wueVar;
        wue wueVar2;
        View view4;
        View xi5Var2;
        wue wueVar3;
        wue wueVar4;
        wue wueVar5;
        wue wueVar6;
        wue wueVar7;
        View vreVar;
        FrameLayout frameLayout5;
        byte b = this.c;
        byte b2 = 13;
        byte b3 = 21;
        byte b4 = 7;
        Object obj = this.e;
        byte b5 = 4;
        final ?? r8 = 0;
        final byte b6 = 2;
        View view5 = null;
        final byte b7 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    rt rtVar = new rt(context, true);
                    bwe.h(ave.X5, null, rtVar);
                    view5 = rtVar;
                } else if (i == 1) {
                    view5 = new fe6(context);
                } else if (i == 2) {
                    view5 = new hse(context);
                }
                view5.setLayoutParams(new dc9(-1, -2));
                return new bb9(view5);
            case 1:
                Context context2 = (Context) obj2;
                i72 i72Var = (i72) obj;
                boolean z = i72Var.M;
                wue wueVar8 = i72Var.c;
                switch (i) {
                    case 0:
                        xi5Var = new xi5((Context) obj2, ave.F6, 21, 15, false, i72Var.c);
                        break;
                    case 1:
                        View igaVar = new iga(context2, (dd8) null);
                        new in2(new ColorDrawable(ave.u0(ave.U6, wueVar8)), ave.Y0(context2, R.drawable.greydivider, ave.V6)).x = true;
                        xi5Var = igaVar;
                        break;
                    case 2:
                        xi5Var = new hse(context2, wueVar8);
                        break;
                    case 3:
                        xi5Var = new rre(context2, wueVar8);
                        break;
                    case 4:
                    case 11:
                        d72 d72Var = new d72(this, (Context) obj2, i72Var.a0 ? 1 : 0, i72Var.c, i);
                        if (i == 11 && !z) {
                            d72Var.setTextRight(98);
                            d72Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: c72
                                public final /* synthetic */ st b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view6) {
                                    byte b8 = r8;
                                    st stVar = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((i72) stVar.e).s0(-2);
                                            break;
                                        case 1:
                                            ((i72) stVar.e).s0(-3);
                                            break;
                                        default:
                                            ((i72) stVar.e).l0(view6, (in8) view6.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        d72Var.e();
                        d72Var.setIconsColor(ave.i7);
                        d72Var.d(new e72(this, d72Var, i));
                        xi5Var = d72Var;
                        break;
                    case 5:
                    default:
                        g72 g72Var = new g72(this, (Context) obj2, i72Var.a0 ? 1 : 0, new View.OnClickListener(this) { // from class: c72
                            public final /* synthetic */ st b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view6) {
                                byte b8 = b6;
                                st stVar = this.b;
                                switch (b8) {
                                    case 0:
                                        ((i72) stVar.e).s0(-2);
                                        break;
                                    case 1:
                                        ((i72) stVar.e).s0(-3);
                                        break;
                                    default:
                                        ((i72) stVar.e).l0(view6, (in8) view6.getParent(), true);
                                        break;
                                }
                            }
                        }, i72Var.c);
                        if (!z) {
                            g72Var.setTextRight(ws7.V1);
                            g72Var.b().setOnClickListener(new sc1((Object) this, (Object) g72Var, (byte) 11));
                        }
                        int i2 = ave.i7;
                        g72Var.setIconsColor(i2);
                        xg2 xg2Var = g72Var.r;
                        if (xg2Var != null) {
                            xg2Var.getCheckBoxBase().i(pm.M(6.0f));
                            CheckBoxBase checkBoxBase = xg2Var.getCheckBoxBase();
                            float f = g72Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        g72Var.getCheckBox().b(-1, i2, ave.e7);
                        g72Var.d(new m00(this, g72Var, b6));
                        g72Var.setShowNextButton(true);
                        EditTextBoldCursor textView = g72Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new bh(this, g72Var, b6));
                        textView.setOnKeyListener(new z6(g72Var, b6));
                        xi5Var = g72Var;
                        break;
                    case 6:
                        xi5Var = new vre(context2, wueVar8);
                        break;
                    case 7:
                        f72 f72Var = new f72(this, context2, i72Var.a0 ? 1 : 0);
                        f72Var.e();
                        if (!z) {
                            f72Var.setTextRight(98);
                            f72Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: c72
                                public final /* synthetic */ st b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view6) {
                                    byte b8 = b7;
                                    st stVar = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((i72) stVar.e).s0(-2);
                                            break;
                                        case 1:
                                            ((i72) stVar.e).s0(-3);
                                            break;
                                        default:
                                            ((i72) stVar.e).l0(view6, (in8) view6.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        f72Var.setIconsColor(ave.i7);
                        f72Var.d(new m00(this, f72Var, b7));
                        xi5Var = f72Var;
                        break;
                    case 8:
                        View b72Var = new b72(context2, r8);
                        b72Var.setTag(-33024);
                        xi5Var = b72Var;
                        break;
                    case 9:
                        View wbVar = new wb(b4, context2, this);
                        wbVar.setTag(-33024);
                        xi5Var = wbVar;
                        break;
                    case 10:
                        gn8 gn8Var = new gn8(context2, wueVar8);
                        gn8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        xi5Var = gn8Var;
                        break;
                }
                return zo6.j(xi5Var, xi5Var, -1, -2);
            case 2:
                wa2 wa2Var = (wa2) obj;
                boolean z2 = wa2Var.s;
                Context context3 = (Context) obj2;
                if (i == 0) {
                    nn6Var = new nn6(6, 2, null, (Context) obj2, false);
                } else if (i == 1) {
                    nn6Var = new hse(context3);
                } else if (i == 2) {
                    nn6Var = new kn6(context3, null);
                } else if (i != 4) {
                    ?? c6Var = new c6(context3, b4);
                    ?? ta2Var = new ta2(context3);
                    ta2Var.c = zhf.w0;
                    ta2Var.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
                    ta2Var.setOrientation(1);
                    wf0 wf0Var = new wf0(context3);
                    ta2Var.a = wf0Var;
                    ke6 ke6Var = new ke6(wf0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", pm.M(104.0f), pm.M(104.0f));
                    ta2Var.b = ke6Var;
                    wf0Var.setImageDrawable(ke6Var);
                    ta2Var.addView(wf0Var, g2i.t(ws7.o1, ws7.o1, 49, 0, 2, 0, 0));
                    c6Var.addView(ta2Var, g2i.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                    TextView textView2 = new TextView(context3);
                    bwe.X(textView2, ave.a9, null);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    if (z2) {
                        lqb lqbVar = wa2Var.h;
                        if (lqbVar == null || lqbVar.linked_chat_id == 0) {
                            textView2.setText(rf6.M0(2131751309, null));
                        } else {
                            iqb O0 = wa2Var.getMessagesController().O0(Long.valueOf(wa2Var.h.linked_chat_id));
                            if (O0 != null) {
                                dd8.p("DiscussionChannelGroupSetHelp2", null, 2131751311, new Object[]{O0.title}, textView2);
                            }
                        }
                    } else {
                        iqb O02 = wa2Var.getMessagesController().O0(Long.valueOf(wa2Var.h.linked_chat_id));
                        if (O02 != null) {
                            dd8.p("DiscussionGroupHelp", null, 2131751307, new Object[]{O02.title}, textView2);
                        }
                    }
                    c6Var.addView(textView2, g2i.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                    c6Var.setTag(-33024);
                    nn6Var = c6Var;
                } else {
                    iqb iqbVar = z2 ? (iqb) wa2Var.w.get(0) : wa2Var.f;
                    ?? ea2Var = new ea2(this, context3, iqbVar, iqbVar, (byte) 1);
                    wa2Var.H = ea2Var;
                    nn6Var = ea2Var;
                }
                return new bb9(nn6Var);
            case 3:
                yw2 yw2Var = new yw2(viewGroup.getContext(), ((zw2) obj).c0);
                yw2Var.setLayoutParams(new dc9(-2, pm.M(48.0f)));
                return new bb9(yw2Var);
            case 4:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    vre vreVar2 = new vre(context4);
                    vreVar2.d(ave.a6, ave.I6, ave.J6, ave.K6, ave.L6);
                    vreVar2.setTypeface(pm.o());
                    vreVar2.setHeight(56);
                    view = vreVar2;
                } else if (i == 1) {
                    view = new iga(context4, (dd8) null);
                } else if (i == 2) {
                    view = new xi5(context4);
                } else if (i != 3) {
                    view = i != 4 ? new hse(context4) : new iu7(context4);
                } else {
                    fqa fqaVar = new fqa(context4, null);
                    fqaVar.setCallback(new mm2(this, (byte) 15));
                    view = fqaVar;
                }
                return zo6.j(view, view, -1, -2);
            case 5:
                Context context5 = (Context) obj2;
                View rreVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new rre(context5) : new iu7(context5) : new hse(context5) : new vre(context5) : new xi5(context5, 22) : new pte(context5) : new iga(context5, (dd8) null);
                return zo6.j(rreVar, rreVar, -1, -2);
            case 6:
                return new bb9(new oi4((qi4) obj, (Context) obj2));
            case 7:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    xla xlaVar = new xla(context6);
                    Paint paint = new Paint();
                    xlaVar.n = paint;
                    xlaVar.s = zhf.w0;
                    xlaVar.r = true;
                    paint.setColor(ave.v0(null, ave.ui, false));
                    xlaVar.b = new z77[6];
                    xlaVar.a = new ula[6];
                    xlaVar.c = new int[6];
                    while (r8 < 6) {
                        xlaVar.a[r8] = new ula(xlaVar, context6);
                        xlaVar.addView(xlaVar.a[r8]);
                        xlaVar.a[r8].setVisibility(4);
                        xlaVar.a[r8].setTag(Integer.valueOf((int) r8));
                        xlaVar.a[r8].setOnClickListener(new nea(xlaVar, b5));
                        xlaVar.a[r8].setOnLongClickListener(new lu(xlaVar, (byte) 18));
                        r8++;
                    }
                    xlaVar.setDelegate(new bn3(this, b5));
                    frameLayout = xlaVar;
                } else if (i != 2) {
                    ?? xi4Var = new xi4(b7, context6, this);
                    xi4Var.setIsSingleCell(true);
                    xi4Var.setViewType(2);
                    frameLayout = xi4Var;
                } else {
                    FrameLayout qa5Var = new qa5(context6, null);
                    qa5Var.setBackgroundColor(ave.v0(null, ave.Y6, false) & (-218103809));
                    frameLayout = qa5Var;
                }
                return zo6.j(frameLayout, frameLayout, -1, -2);
            case 8:
                my0 my0Var = new my0(0, null, (Activity) obj2);
                my0Var.setBackground(null);
                my0Var.setLayoutParams(new dc9(-1, -2));
                return new bb9(my0Var);
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = qp8.F(qp8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new xi5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new me(launchActivity, null);
                } else {
                    ?? qn4Var = new qn4(launchActivity);
                    qn4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    qn4Var.h = textPaint;
                    textPaint.setTextSize(pm.M(16.0f));
                    v2a v2aVar = new v2a(launchActivity);
                    qn4Var.a = v2aVar;
                    v2aVar.setReportChanges(true);
                    v2aVar.setDelegate(new b93((Object) qn4Var));
                    v2aVar.setImportantForAccessibility(2);
                    qn4Var.addView(v2aVar, g2i.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = qn4Var;
                }
                frameLayout2.setLayoutParams(new dc9(-1, -2));
                return new bb9(frameLayout2);
            case 10:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    FrameLayout pteVar = new pte(context7);
                    bwe.h(ave.X5, null, pteVar);
                    frameLayout3 = pteVar;
                } else if (i != 1) {
                    qre qreVar = new qre(context7);
                    TextView textView3 = new TextView(context7);
                    qreVar.a = textView3;
                    bwe.X(textView3, ave.A6, null);
                    textView3.setTextSize(1, 16.0f);
                    textView3.setGravity((rf6.a0 ? 5 : 3) | 16);
                    qreVar.addView(textView3, g2i.d(-1, -2.0f, (rf6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                    bwe.h(ave.X5, null, qreVar);
                    frameLayout3 = qreVar;
                } else {
                    frameLayout3 = new hse(context7);
                }
                return new bb9(frameLayout3);
            case 11:
                ch5 ch5Var = (ch5) obj;
                Context context8 = (Context) obj2;
                if (i == 0) {
                    FrameLayout j6bVar = new j6b(context8, 3);
                    bwe.h(ave.X5, null, j6bVar);
                    frameLayout4 = j6bVar;
                } else if (i == 1) {
                    frameLayout4 = new hse(context8);
                } else if (i != 5) {
                    FrameLayout xi5Var3 = new xi5(context8);
                    bwe.h(ave.X5, null, xi5Var3);
                    frameLayout4 = xi5Var3;
                } else {
                    ?? ah5Var = new ah5(ch5Var, context8);
                    ch5Var.S = ah5Var;
                    frameLayout4 = ah5Var;
                }
                frameLayout4.setLayoutParams(new dc9(-1, -2));
                return new bb9(frameLayout4);
            case 12:
                int i3 = ((oz5) obj).u1;
                if (i3 == 0) {
                    tg5Var = new eia(2, null, (Context) obj2);
                    tg5Var.setLayoutParams(new dc9(pm.M(80.0f), pm.M(100.0f)));
                } else {
                    tg5Var = new tg5(2, 0, null, (Context) obj2, false, i3 == 2);
                }
                return new bb9(tg5Var);
            case 13:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    View xi5Var4 = new xi5(context9);
                    bwe.h(ave.X5, null, xi5Var4);
                    view2 = xi5Var4;
                } else if (i == 1) {
                    ?? cseVar = new cse(context9);
                    cseVar.setMultilineDetail(true);
                    bwe.h(ave.X5, null, cseVar);
                    view2 = cseVar;
                } else if (i == 2) {
                    view2 = new iga(context9, (dd8) null);
                } else if (i != 3) {
                    view2 = new hse(context9);
                } else {
                    View pteVar2 = new pte(context9);
                    bwe.h(ave.X5, null, pteVar2);
                    view2 = pteVar2;
                }
                return zo6.j(view2, view2, -1, -2);
            case 14:
                zn6 zn6Var = (zn6) obj;
                Context context10 = (Context) obj2;
                switch (i) {
                    case 1:
                        view3 = new xi5(context10, 23);
                        break;
                    case 2:
                        ?? w86Var = new w86((Context) obj2, zn6Var, null, true, zn6Var.h);
                        w86Var.setPermanent(true);
                        w86Var.setDelegate(new nw3(this, w86Var, r8, (byte) 15));
                        view3 = w86Var;
                        break;
                    case 3:
                        wueVar = ((e) zn6Var).resourceProvider;
                        view3 = new n23(64, wueVar, context10);
                        break;
                    case 4:
                        view3 = new iga(context10, (dd8) null);
                        break;
                    case 5:
                        view3 = new yn6(zn6Var, context10);
                        break;
                    case 6:
                        zm4 zm4Var = new zm4(context10, null);
                        zm4Var.setIsSingleCell(true);
                        zm4Var.setViewType(9);
                        zm4Var.x = false;
                        view3 = zm4Var;
                        break;
                    case 7:
                        view3 = new iga(context10, (dd8) null);
                        break;
                    case 8:
                        pte pteVar3 = new pte(context10);
                        pteVar3.b(rf6.M0(2131751498, null), false);
                        bwe.X(pteVar3.getTextView(), ave.j7, null);
                        view3 = pteVar3;
                        break;
                    case 9:
                        view3 = new hse(context10);
                        break;
                    case 10:
                        view3 = new nn6(8, 6, null, (Context) obj2, false);
                        break;
                    case 11:
                        wueVar2 = ((e) zn6Var).resourceProvider;
                        view3 = new hse(context10, wueVar2);
                        break;
                    default:
                        FrameLayout c6Var2 = new c6(context10, (byte) 24);
                        c6Var2.addView(new vn6(context10), g2i.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView4 = new TextView(context10);
                        bwe.X(textView4, ave.a9, null);
                        textView4.setTextSize(1, 14.0f);
                        textView4.setGravity(17);
                        textView4.setText(rf6.M0(zn6Var.h ? 2131746403 : 2131746404, null));
                        c6Var2.addView(textView4, g2i.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        c6Var2.setTag(-33024);
                        view3 = c6Var2;
                        break;
                }
                return zo6.j(view3, view3, -1, -2);
            case 15:
                Context context11 = (Context) obj2;
                da7 da7Var = (da7) obj;
                if (i == 0) {
                    nn6 nn6Var2 = new nn6(6, 2, da7Var.getResourceProvider(), (Context) obj2, false);
                    nn6Var2.setDividerColor(ave.X6);
                    view4 = nn6Var2;
                } else if (i == 1) {
                    da7Var.getResourceProvider();
                    view4 = new iga(context11, (dd8) null);
                } else if (i != 2) {
                    if (i != 4) {
                        if (i == 5) {
                            View ca7Var = new ca7(da7Var, context11);
                            ca7Var.setLayoutParams(new dc9(-1, -2));
                            view4 = ca7Var;
                        } else if (i == 6) {
                            View b44Var = new b44(context11, 16);
                            b44Var.setLayoutParams(new dc9(-1, 16));
                            view4 = b44Var;
                        } else if (i != 7) {
                            view4 = new fe6(context11, pm.M(40.0f), pm.M(120.0f));
                        }
                    }
                    Context context12 = (Context) obj2;
                    int i4 = i == 4 ? 1 : 2;
                    gh0 gh0Var = new gh0(da7Var.getResourceProvider());
                    da7Var.g0 = gh0Var;
                    view4 = new ba7(this, context12, i4, gh0Var, da7Var.getResourceProvider());
                } else {
                    xi5 xi5Var5 = new xi5((Context) obj2, ave.A6, 16, 11, false, da7Var.getResourceProvider());
                    xi5Var5.setHeight(43);
                    view4 = xi5Var5;
                }
                return new bb9(view4);
            case 16:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context13 = (Context) obj2;
                if (i == 0) {
                    wueVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    xi5Var2 = new xi5(context13, wueVar3);
                } else if (i == 1) {
                    wueVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    xi5Var2 = new vre(context13, wueVar4);
                } else if (i == 2) {
                    xi5Var2 = new cse(context13);
                } else if (i == 3) {
                    wueVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    xi5Var2 = new iu7(21, 64, wueVar5, (Context) obj2, true);
                } else if (i == 4) {
                    xi5Var2 = new iga(context13, (dd8) null);
                } else if (i != 5) {
                    wueVar7 = ((e) notificationsSettingsActivity).resourceProvider;
                    xi5Var2 = new hse(context13, wueVar7);
                } else {
                    wueVar6 = ((e) notificationsSettingsActivity).resourceProvider;
                    xi5Var2 = new pte(0, wueVar6, context13);
                }
                return new bb9(xi5Var2);
            case 17:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    vreVar = new vre(context14);
                } else if (i == 1) {
                    vreVar = new pte(context14);
                } else if (i == 3) {
                    vreVar = new xi5(context14);
                } else if (i != 4) {
                    vreVar = new hse(context14);
                } else {
                    vreVar = new t48(context14);
                    vreVar.setTag(-33024);
                }
                return new bb9(vreVar);
            case 18:
                Context context15 = (Context) obj2;
                se8 se8Var = new se8(context15);
                se8Var.e = new Paint();
                se8Var.b = new ur6[4];
                se8Var.a = new qe8[4];
                for (int i5 = 0; i5 < 4; i5++) {
                    se8Var.a[i5] = new qe8(se8Var, context15);
                    se8Var.addView(se8Var.a[i5]);
                    se8Var.a[i5].setVisibility(4);
                    se8Var.a[i5].setTag(Integer.valueOf(i5));
                    se8Var.a[i5].setOnClickListener(new ln6(se8Var, b3));
                }
                se8Var.setDelegate(new kv7(this, b2));
                return new bb9(se8Var);
            case 19:
                return a0(viewGroup, i);
            case 20:
                return b0(viewGroup, i);
            case 21:
                return c0(viewGroup, i);
            case 22:
                return d0(viewGroup, i);
            case 23:
                yq8 yq8Var = new yq8(this, (Context) obj2);
                yq8Var.setCirclePaintProvider(new ga8(this, yq8Var, b2));
                return new bb9(yq8Var);
            case 24:
                Context context16 = (Context) obj2;
                return new bb9(i != 0 ? i != 1 ? i != 2 ? i != 4 ? i != 5 ? new vre(context16) : new rre(context16) : new iga(context16, (dd8) null) : new xi5(context16) : new hse(context16) : new pte(context16));
            case 25:
                return e0(viewGroup, i);
            case 26:
                return f0(viewGroup, i);
            case 27:
                return g0(viewGroup, i);
            case 28:
                return h0(viewGroup, i);
            default:
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                Context context17 = (Context) obj2;
                if (i == 0) {
                    frameLayout5 = new rre(context17);
                } else if (i == 1) {
                    frameLayout5 = new hse(context17);
                } else if (i == 2) {
                    frameLayout5 = new xi5(context17);
                } else if (i == 5) {
                    frameLayout5 = new oea(sessionsActivity, context17);
                } else if (i != 6) {
                    boolean z3 = sessionsActivity.w;
                    ?? ycaVar = new yca(context17);
                    ycaVar.s = new un((View) ycaVar);
                    ycaVar.x = zhf.w0;
                    LinearLayout linearLayout = new LinearLayout(context17);
                    ycaVar.w = linearLayout;
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ycaVar.a = z3;
                    if (z3) {
                        boolean z4 = rf6.a0;
                        ycaVar.addView(linearLayout, g2i.d(-1, 30.0f, (z4 ? 5 : 3) | 48, z4 ? 15 : 49, 11.0f, z4 ? 49 : 15, 0.0f));
                        nd0 nd0Var = new nd0((wue) null);
                        ycaVar.n = nd0Var;
                        nd0Var.s(pm.M(10.0f));
                        wf0 wf0Var2 = new wf0(context17);
                        ycaVar.h = wf0Var2;
                        wf0Var2.setRoundRadius(pm.M(10.0f));
                        boolean z5 = rf6.a0;
                        ycaVar.addView(wf0Var2, g2i.d(20, 20.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 21, 13.0f, z5 ? 21 : 0, 0.0f));
                    } else {
                        wf0 wf0Var3 = new wf0(context17);
                        ycaVar.f = wf0Var3;
                        wf0Var3.setRoundRadius(pm.M(10.0f));
                        boolean z6 = rf6.a0;
                        ycaVar.addView(wf0Var3, g2i.d(42, 42.0f, (z6 ? 5 : 3) | 48, z6 ? 0 : 16, 9.0f, z6 ? 16 : 0, 0.0f));
                        ycaVar.n = new nd0((wue) null);
                        wf0 wf0Var4 = new wf0(context17);
                        ycaVar.h = wf0Var4;
                        wf0Var4.setRoundRadius(pm.M(10.0f));
                        boolean z7 = rf6.a0;
                        ycaVar.addView(wf0Var4, g2i.d(42, 42.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : 16, 9.0f, z7 ? 16 : 0, 0.0f));
                        boolean z8 = rf6.a0;
                        ycaVar.addView(linearLayout, g2i.d(-1, 30.0f, (z8 ? 5 : 3) | 48, z8 ? 15 : 72, 6.333f, z8 ? 72 : 15, 0.0f));
                    }
                    TextView textView5 = new TextView(context17);
                    ycaVar.b = textView5;
                    int i6 = ave.A6;
                    bwe.X(textView5, i6, null);
                    textView5.setTextSize(1, !z3 ? 15.0f : 16.0f);
                    textView5.setLines(1);
                    textView5.setTypeface(pm.o());
                    textView5.setMaxLines(1);
                    textView5.setSingleLine(true);
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    textView5.setEllipsize(truncateAt);
                    textView5.setGravity((rf6.a0 ? 5 : 3) | 48);
                    TextView textView6 = new TextView(context17);
                    ycaVar.c = textView6;
                    textView6.setTextSize(1, !z3 ? 12.0f : 13.0f);
                    textView6.setGravity((rf6.a0 ? 3 : 5) | 48);
                    if (rf6.a0) {
                        linearLayout.addView(textView6, g2i.t(-2, -1, 51, 0, 2, 0, 0));
                        linearLayout.addView(textView5, g2i.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
                    } else {
                        linearLayout.addView(textView5, g2i.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                        linearLayout.addView(textView6, g2i.t(-2, -1, 53, 0, 2, 0, 0));
                    }
                    if (!rf6.a0) {
                        b3 = z3 ? (byte) 21 : (byte) 72;
                        r3 = 21;
                    } else if (z3) {
                        r3 = 21;
                    }
                    TextView textView7 = new TextView(context17);
                    ycaVar.d = textView7;
                    bwe.X(textView7, i6, null);
                    qp8.x(textView7, 1, !z3 ? 13.0f : 14.0f, 1, 1);
                    textView7.setSingleLine(true);
                    textView7.setEllipsize(truncateAt);
                    textView7.setGravity((rf6.a0 ? 5 : 3) | 48);
                    float f2 = b3;
                    float f3 = r3;
                    ycaVar.addView(textView7, g2i.d(-1, -2.0f, (rf6.a0 ? 5 : 3) | 48, f2, !z3 ? 28.0f : 36.0f, f3, 0.0f));
                    TextView textView8 = new TextView(context17);
                    ycaVar.e = textView8;
                    bwe.X(textView8, ave.u6, null);
                    qp8.x(textView8, 1, !z3 ? 13.0f : 14.0f, 1, 1);
                    textView8.setSingleLine(true);
                    textView8.setEllipsize(truncateAt);
                    textView8.setGravity((rf6.a0 ? 5 : 3) | 48);
                    ycaVar.addView(textView8, g2i.d(-1, -2.0f, (rf6.a0 ? 5 : 3) | 48, f2, !z3 ? 46.0f : 59.0f, f3, 0.0f));
                    frameLayout5 = ycaVar;
                } else {
                    frameLayout5 = new pte(context17);
                }
                return new bb9(frameLayout5);
        }
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                i72 i72Var = (i72) obj;
                sm8 sm8Var = i72Var.C1;
                boolean z = i72Var.M;
                int i2 = rc9Var.f;
                View view = rc9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                in8 in8Var = (in8) view;
                                in8Var.setTag(1);
                                CharSequence charSequence = i72Var.h0;
                                in8Var.o(charSequence != null ? charSequence : "", rf6.M0(2131754467, null), false);
                                in8Var.setTag(null);
                                if (!z) {
                                    in8Var.e.a(sm8Var.b(-3), false);
                                }
                                i72Var.w0(rc9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = rc9Var.b();
                            in8 in8Var2 = (in8) view;
                            in8Var2.setTag(1);
                            in8Var2.a.a(i72Var.q0, false);
                            int i3 = b2 - i72Var.I0;
                            in8Var2.o(i72Var.c0[i3], rf6.M0(z ? 2131743466 : 2131747306, null), true);
                            in8Var2.setTag(null);
                            if (i72Var.z0 == b2) {
                                EditTextBoldCursor textView = in8Var2.getTextView();
                                textView.requestFocus();
                                i72Var.d.v(textView);
                                i72Var.z0 = -1;
                            }
                            if (!z) {
                                in8Var2.e.a(sm8Var.b(i3), false);
                            }
                            i72Var.w0(b2, view);
                            break;
                        }
                    } else {
                        in8 in8Var3 = (in8) view;
                        in8Var3.setTag(1);
                        CharSequence charSequence2 = i72Var.g0;
                        in8Var3.o(charSequence2 != null ? charSequence2 : "", rf6.M0(2131745980, null), false);
                        in8Var3.setTag(null);
                        in8Var3.e.a(sm8Var.b(-2), false);
                        i72Var.w0(rc9Var.b(), view);
                        break;
                    }
                } else {
                    in8 in8Var4 = (in8) view;
                    in8Var4.setTag(1);
                    CharSequence charSequence3 = i72Var.f0;
                    in8Var4.o(charSequence3 != null ? charSequence3 : "", rf6.M0(z ? 2131743464 : 2131745979, null), true);
                    in8Var4.setTag(null);
                    i72Var.w0(rc9Var.b(), view);
                    break;
                }
                break;
            case 5:
                if (rc9Var.f == 3) {
                    vre vreVar = (vre) rc9Var.a;
                    int b3 = rc9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.I) {
                        if (b3 != dataSettingsActivity.H) {
                            if (b3 != dataSettingsActivity.J) {
                                if (b3 != dataSettingsActivity.K) {
                                    if (b3 != dataSettingsActivity.N) {
                                        if (b3 == dataSettingsActivity.O) {
                                            boolean z2 = oia.a;
                                            vreVar.setChecked(a3i.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = oia.a;
                                        vreVar.setChecked(a3i.e(2048));
                                        break;
                                    }
                                } else {
                                    vreVar.setChecked(oia.x0);
                                    break;
                                }
                            } else {
                                vreVar.setChecked(oia.w0);
                                break;
                            }
                        } else {
                            vreVar.setChecked(oia.v0);
                            break;
                        }
                    } else {
                        vreVar.setChecked(oia.y0);
                        break;
                    }
                }
                break;
            case 12:
                rc9Var.b();
                long G1 = z77.G1(((oz5) obj).v1);
                View view2 = rc9Var.a;
                if (!(view2 instanceof tg5)) {
                    eia eiaVar = (eia) view2;
                    eiaVar.b(G1 == eiaVar.getCurrentDialog(), false);
                    break;
                } else {
                    tg5 tg5Var = (tg5) view2;
                    Object object = tg5Var.getObject();
                    tg5Var.c(G1 == (object != null ? object instanceof iqb ? -((iqb) object).id : ((s8d) object).id : 0L), false);
                    break;
                }
            case 22:
                fn8 fn8Var = (fn8) obj;
                boolean z4 = fn8Var.h0;
                int i4 = rc9Var.f;
                View view3 = rc9Var.a;
                if (i4 != 4) {
                    if (i4 != 5) {
                        if (i4 == 7) {
                            in8 in8Var5 = (in8) view3;
                            in8Var5.setTag(1);
                            CharSequence charSequence4 = fn8Var.J;
                            in8Var5.o(charSequence4 != null ? charSequence4 : "", rf6.M0(2131754467, null), false);
                            in8Var5.setTag(null);
                            fn8Var.A0(rc9Var.b(), view3);
                            break;
                        }
                    } else {
                        int b4 = rc9Var.b();
                        in8 in8Var6 = (in8) view3;
                        in8Var6.setTag(1);
                        l00 l00Var = in8Var6.d;
                        int i5 = b4 - fn8Var.r0;
                        boolean z5 = !fn8Var.M || i5 >= fn8Var.y;
                        l00Var.setEnabled(z5);
                        bwe.Y(l00Var, bwe.K(z5 ? 1.0f : 0.6f, ave.A6), fn8Var.getResourceProvider());
                        in8Var6.o(fn8Var.w[i5], rf6.M0(z4 ? 2131743466 : 2131747306, null), true);
                        in8Var6.setTag(null);
                        ImageView imageView = in8Var6.f;
                        if (imageView != null) {
                            imageView.setVisibility(z5 ? 0 : 8);
                        }
                        ImageView imageView2 = in8Var6.h;
                        if (imageView2 != null) {
                            imageView2.setAlpha(z5 ? 1.0f : 0.45f);
                        }
                        if (!fn8Var.j0 && fn8Var.k0 == b4) {
                            EditTextBoldCursor textView2 = in8Var6.getTextView();
                            textView2.requestFocus();
                            pm.J3(textView2);
                            fn8Var.j0 = false;
                            fn8Var.k0 = -1;
                        }
                        fn8Var.A0(b4, view3);
                        break;
                    }
                } else {
                    in8 in8Var7 = (in8) view3;
                    in8Var7.setTag(1);
                    l00 l00Var2 = in8Var7.d;
                    CharSequence charSequence5 = fn8Var.I;
                    in8Var7.o(charSequence5 != null ? charSequence5 : "", rf6.M0(z4 ? 2131743464 : 2131745979, null), false);
                    in8Var7.setTag(null);
                    in8Var7.setEnabled(!fn8Var.M);
                    l00Var2.setEnabled(!fn8Var.M);
                    bwe.Y(l00Var2, bwe.K(!fn8Var.M ? 1.0f : 0.6f, ave.A6), fn8Var.getResourceProvider());
                    fn8Var.A0(rc9Var.b(), view3);
                    break;
                }
                break;
            case 26:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (rc9Var.f == 3) {
                    vre vreVar2 = (vre) rc9Var.a;
                    int b5 = rc9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b5 != i) {
                        if (b5 == proxyListActivity.w) {
                            vreVar2.setChecked(oia.W0);
                            break;
                        }
                    } else {
                        vreVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // vb9
    public final void z(rc9 rc9Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                i72 i72Var = (i72) obj;
                int i = rc9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((in8) rc9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (i72Var.a0) {
                            a72 a72Var = i72Var.R;
                            if (a72Var != null) {
                                a72Var.f();
                            }
                            i72Var.n0(true);
                        }
                        i72Var.v1 = null;
                        textView.clearFocus();
                        i72Var.d.j(textView);
                        break;
                    }
                }
                break;
            case 22:
                fn8 fn8Var = (fn8) obj;
                int i2 = rc9Var.f;
                if (i2 == 4 || i2 == 5) {
                    EditTextBoldCursor textView2 = ((in8) rc9Var.a).getTextView();
                    if (textView2.isFocused()) {
                        if (fn8Var.g0) {
                            bib bibVar = fn8Var.U;
                            if (bibVar != null) {
                                bibVar.f();
                            }
                            fn8Var.t0(true);
                        }
                        fn8Var.f0 = null;
                        textView2.clearFocus();
                        pm.x1(textView2);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ st(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public st(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 26;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }

    public /* synthetic */ st(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }

    public st(SessionsActivity sessionsActivity, Context context) {
        this.c = (byte) 29;
        this.e = sessionsActivity;
        this.d = context;
        C(true);
    }
}
