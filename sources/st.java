// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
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
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class st extends z79 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final /* synthetic */ Object e;

    public st(i3a i3aVar) {
        this.c = (byte) 29;
        this.e = i3aVar;
        this.d = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void G(z89 z89Var, int i) {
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
        br3 br3Var;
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
        int i20 = z89Var.f;
        View view = z89Var.a;
        int i21 = 0;
        switch (i20) {
            case 1:
                tte tteVar = (tte) view;
                tteVar.setCanDisable(false);
                fwe.X(tteVar.getTextView(), eve.A6, null);
                i2 = dataSettingsActivity.useLessDataForCallsRow;
                if (i != i2) {
                    i3 = dataSettingsActivity.proxyRow;
                    if (i != i3) {
                        i4 = dataSettingsActivity.resetDownloadRow;
                        if (i != i4) {
                            i5 = dataSettingsActivity.clearDraftsRow;
                            if (i == i5) {
                                tteVar.setIcon(0);
                                tteVar.b(md6.M0(2131746374, null), false);
                                break;
                            }
                        } else {
                            tteVar.setIcon(0);
                            tteVar.setCanDisable(true);
                            fwe.X(tteVar.getTextView(), eve.j7, null);
                            tteVar.b(md6.M0(2131745639, null), false);
                            break;
                        }
                    } else {
                        tteVar.setIcon(0);
                        tteVar.b(md6.M0(2131746132, null), false);
                        break;
                    }
                } else {
                    tteVar.setIcon(0);
                    int i22 = rd7.g1().getInt("VoipDataSaving", efi.c());
                    tteVar.c(md6.M0(2131742575, null), i22 != 0 ? i22 != 1 ? i22 != 2 ? i22 != 3 ? null : md6.M0(2131743144, null) : md6.M0(2131743147, null) : md6.M0(2131743145, null) : md6.M0(2131743146, null), dataSettingsActivity.Y, true);
                    dataSettingsActivity.Y = false;
                    break;
                }
                break;
            case 2:
                bh5 bh5Var = (bh5) view;
                if (i != dataSettingsActivity.d) {
                    if (i != 0) {
                        if (i != dataSettingsActivity.Q) {
                            if (i != dataSettingsActivity.S) {
                                if (i != dataSettingsActivity.y) {
                                    if (i != dataSettingsActivity.M) {
                                        if (i == dataSettingsActivity.V) {
                                            bh5Var.setText(md6.M0(2131745447, null));
                                            break;
                                        }
                                    } else {
                                        bh5Var.setText(md6.M0(2131753718, null));
                                        break;
                                    }
                                } else {
                                    bh5Var.setText(md6.M0(2131743789, null));
                                    break;
                                }
                            } else {
                                bh5Var.setText(md6.M0(2131746142, null));
                                break;
                            }
                        } else {
                            bh5Var.setText(md6.M0(2131752539, null));
                            break;
                        }
                    } else {
                        bh5Var.setText(md6.M0(2131751599, null));
                        break;
                    }
                } else {
                    bh5Var.setText(md6.M0(2131753721, null));
                    break;
                }
                break;
            case 3:
                ase aseVar = (ase) view;
                if (i != dataSettingsActivity.H) {
                    if (i != dataSettingsActivity.I) {
                        if (i != dataSettingsActivity.K) {
                            if (i != dataSettingsActivity.J) {
                                if (i != dataSettingsActivity.N) {
                                    if (i == dataSettingsActivity.O) {
                                        String M03 = md6.M0(2131753717, null);
                                        boolean z4 = yda.a;
                                        aseVar.f(M03, a3i.e(1024), false);
                                        break;
                                    }
                                } else {
                                    String M04 = md6.M0(2131753719, null);
                                    boolean z5 = yda.a;
                                    aseVar.f(M04, a3i.e(2048), true);
                                    break;
                                }
                            } else {
                                aseVar.f("(beta only) Stream All Videos", yda.w0, false);
                                break;
                            }
                        } else {
                            aseVar.f("(beta only) Show MKV as Video", yda.x0, true);
                            break;
                        }
                    }
                } else {
                    aseVar.f(md6.M0(2131751067, null), yda.v0, dataSettingsActivity.J != -1);
                    break;
                }
                break;
            case 4:
                mse mseVar = (mse) view;
                if (i == dataSettingsActivity.L) {
                    mseVar.setText(md6.M0(2131751081, null));
                    break;
                }
                break;
            case 5:
                vr7 vr7Var = (vr7) view;
                i6 = dataSettingsActivity.saveToGalleryPeerRow;
                if (i == i6) {
                    M02 = md6.M0(2131745448, null);
                    bt9 bt9Var = e9i.a;
                    i18 = ((e) dataSettingsActivity).currentAccount;
                    c = bt9Var.c(i18);
                    z = e9i.a.a();
                } else {
                    i7 = dataSettingsActivity.saveToGalleryGroupsRow;
                    if (i == i7) {
                        M02 = md6.M0(2131745455, null);
                        bt9 bt9Var2 = e9i.b;
                        i17 = ((e) dataSettingsActivity).currentAccount;
                        c = bt9Var2.c(i17);
                        z = e9i.b.a();
                    } else {
                        i8 = dataSettingsActivity.saveToGalleryChannelsRow;
                        if (i == i8) {
                            CharSequence M05 = md6.M0(2131745457, null);
                            bt9 bt9Var3 = e9i.c;
                            i16 = ((e) dataSettingsActivity).currentAccount;
                            CharSequence c2 = bt9Var3.c(i16);
                            z = e9i.c.a();
                            charSequence = M05;
                            charSequence2 = c2;
                            z2 = false;
                            br3Var = null;
                            if (br3Var == null) {
                                long[] jArr = br3Var.b;
                                StringBuilder sb = new StringBuilder();
                                int i23 = 0;
                                boolean z6 = false;
                                int i24 = 0;
                                boolean z7 = false;
                                boolean z8 = false;
                                while (true) {
                                    int[] iArr = br3Var.a;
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
                                        if (!br3Var.g || i24 == 0) {
                                            sb.append(md6.M0(2131747733, null));
                                        } else {
                                            if (z6) {
                                                sb.append(md6.M0(2131753770, null));
                                            }
                                            if (z7) {
                                                if (sb.length() > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(md6.M0(2131753759, null));
                                                sb.append(String.format(" (%1$s)", pm.j0(jArr[1], true, false)));
                                            }
                                            if (z8) {
                                                if (sb.length() > 0) {
                                                    sb.append(", ");
                                                }
                                                sb.append(md6.M0(2131753791, null));
                                                sb.append(String.format(" (%1$s)", pm.j0(jArr[cr3.x(8)], true, false)));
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
                            vr7Var.setAnimationsEnabled(true);
                            vr7Var.b(charSequence, charSequence3, 0, z3, 0, true, z2, false);
                            break;
                        } else {
                            if (i == dataSettingsActivity.e) {
                                M0 = md6.M0(2131742131, null);
                                i14 = ((e) dataSettingsActivity).currentAccount;
                                z = cr3.q(i14).Q.g;
                                i15 = ((e) dataSettingsActivity).currentAccount;
                                br3Var = cr3.q(i15).n();
                            } else if (i == dataSettingsActivity.h) {
                                M0 = md6.M0(2131742133, null);
                                i12 = ((e) dataSettingsActivity).currentAccount;
                                z = cr3.q(i12).R.g;
                                i13 = ((e) dataSettingsActivity).currentAccount;
                                br3Var = cr3.q(i13).p();
                            } else {
                                CharSequence M06 = md6.M0(2131742132, null);
                                i9 = ((e) dataSettingsActivity).currentAccount;
                                z = cr3.q(i9).S.g;
                                i10 = ((e) dataSettingsActivity).currentAccount;
                                br3 o = cr3.q(i10).o();
                                i11 = dataSettingsActivity.resetDownloadRow;
                                charSequence = M06;
                                z2 = i11 >= 0;
                                br3Var = o;
                                charSequence2 = null;
                                if (br3Var == null) {
                                }
                                vr7Var.setAnimationsEnabled(true);
                                vr7Var.b(charSequence, charSequence3, 0, z3, 0, true, z2, false);
                            }
                            charSequence = M0;
                            z2 = true;
                            charSequence2 = null;
                            if (br3Var == null) {
                            }
                            vr7Var.setAnimationsEnabled(true);
                            vr7Var.b(charSequence, charSequence3, 0, z3, 0, true, z2, false);
                        }
                    }
                }
                charSequence = M02;
                charSequence2 = c;
                z2 = true;
                br3Var = null;
                if (br3Var == null) {
                }
                vr7Var.setAnimationsEnabled(true);
                vr7Var.b(charSequence, charSequence3, 0, z3, 0, true, z2, false);
                break;
            case 6:
                wre wreVar = (wre) view;
                if (i == dataSettingsActivity.s) {
                    if (dataSettingsActivity.a0) {
                        wreVar.r(md6.M0(2131744199, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                        wreVar.h(45, true, dataSettingsActivity.Z);
                    } else {
                        String M07 = md6.M0(2131744199, null);
                        long j = dataSettingsActivity.b0;
                        wreVar.r(M07, j <= 0 ? "" : pm.j0(j, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                        wreVar.h(45, false, dataSettingsActivity.Z);
                    }
                    dataSettingsActivity.Z = false;
                } else if (i == dataSettingsActivity.w) {
                    i19 = ((e) dataSettingsActivity).currentAccount;
                    vza c3 = vza.c(i19);
                    wreVar.r(md6.M0(2131747899, null), pm.j0(c3.e(2, 6) + c3.e(1, 6) + c3.e(0, 6) + c3.d(2, 6) + c3.d(1, 6) + c3.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                } else if (i == dataSettingsActivity.n) {
                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                    if (!TextUtils.isEmpty(yda.c0)) {
                        int size = dataSettingsActivity.c.size();
                        while (true) {
                            if (i21 < size) {
                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i21)).getAbsolutePath();
                                if (absolutePath2.startsWith(yda.c0)) {
                                    absolutePath = absolutePath2;
                                } else {
                                    i21++;
                                }
                            }
                        }
                    }
                    wreVar.r(md6.M0(2131744203, null), md6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748830 : 2131745369, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                }
                wreVar.setOffsetFromImage(64);
                break;
        }
    }

    private final void H(z89 z89Var, int i) {
        int i2;
        gf5 gf5Var = (gf5) this.e;
        boolean z = gf5Var.R;
        int i3 = z89Var.f;
        View view = z89Var.a;
        if (i3 == 0) {
            j1b j1bVar = (j1b) view;
            if (i == gf5Var.N) {
                j1bVar.b(false, false);
                j1bVar.d(gf5Var.r, false, false);
                j1bVar.setDeleteAction(new gz4(this, (byte) 12));
                return;
            }
            i2 = ((e) gf5Var).currentAccount;
            ArrayList u0 = ut6.e0(i2).u0(gf5Var.k0());
            int i4 = i - gf5Var.I;
            jpd jpdVar = (jpd) u0.get(i4);
            j1bVar.d((jpd) u0.get(i4), i4 != u0.size() - 1, false);
            j1bVar.setDeleteAction(null);
            jpd jpdVar2 = gf5Var.r;
            j1bVar.b(jpdVar.set.id == (jpdVar2 != null ? jpdVar2.set.id : gf5Var.j0(gf5Var.w) != null ? gf5Var.j0(gf5Var.w).id : 0L), false);
            return;
        }
        if (i3 == 1) {
            if (i != gf5Var.y) {
                if (i == gf5Var.O) {
                    ((mse) view).setText(md6.M0(2131754422, null));
                    return;
                }
                return;
            }
            String M0 = md6.M0(z ? 2131752052 : 2131752037, null);
            int indexOf = M0.indexOf("@stickers");
            if (indexOf == -1) {
                ((mse) view).setText(M0);
                return;
            }
            try {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                spannableStringBuilder.setSpan(new lj((Object) this, (byte) 3), indexOf, indexOf + 9, 18);
                ((mse) view).setText(spannableStringBuilder);
                return;
            } catch (Exception e) {
                xc4.g(e, true);
                ((mse) view).setText(M0);
                return;
            }
        }
        if (i3 == 4) {
            if (i == gf5Var.L) {
                ((bh5) view).setText(md6.M0(2131754427, null));
                return;
            } else {
                ((bh5) view).setText(md6.M0(z ? 2131752053 : 2131752038, null));
                return;
            }
        }
        if (i3 == 5) {
            ef5 ef5Var = (ef5) view;
            boolean z2 = gf5Var.N > 0;
            jpd jpdVar3 = gf5Var.r;
            ef5Var.b = z2;
            ou3 ou3Var = ef5Var.a;
            jx4 jx4Var = ef5Var.f;
            ou3Var.removeTextChangedListener(jx4Var);
            if (jpdVar3 == null) {
                ou3Var.setText("");
            } else {
                String str = jpdVar3.set.short_name;
                ou3Var.setText(str);
                ou3Var.setSelection(str.length());
            }
            ou3Var.addTextChangedListener(jx4Var);
        }
    }

    private final void I(z89 z89Var, int i) {
        TLObject O0;
        String str;
        mx5 mx5Var = (mx5) this.e;
        long G1 = n57.G1((ylc) mx5Var.r1.get(i));
        int i2 = mx5Var.a;
        if (G1 > 0) {
            O0 = rd7.w1(i2).b2(Long.valueOf(G1));
            str = md6.M0(2131742695, null);
        } else {
            O0 = rd7.w1(i2).O0(Long.valueOf(-G1));
            str = null;
        }
        int i3 = mx5Var.u1;
        View view = z89Var.a;
        if (i3 == 0) {
            ((oda) view).c(G1, G1 == n57.G1(mx5Var.v1), null);
        } else {
            ((xe5) view).e(O0, null, str, i != b() - 1);
        }
    }

    private final void J(z89 z89Var, int i) {
        sj6 sj6Var = (sj6) this.e;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 0) {
            bh5 bh5Var = (bh5) view;
            if (i == 0) {
                bh5Var.setText(md6.M0(2131754223, null));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                tte tteVar = (tte) view;
                if (i == sj6Var.r) {
                    fwe.X(tteVar.getTextView(), eve.j7, null);
                    tteVar.b(md6.M0(2131748347, null), false);
                    return;
                }
                return;
            }
            if (i2 == 4) {
                mse mseVar = (mse) view;
                if (i == sj6Var.s) {
                    mseVar.setText(md6.M0(2131748348, null));
                    return;
                }
                return;
            }
            return;
        }
        hse hseVar = (hse) view;
        if (i == sj6Var.c) {
            hseVar.b(R.drawable.msg_contact_add, md6.M0(2131754461, null), md6.M0(2131754460, null), true);
            return;
        }
        if (i == sj6Var.d) {
            hseVar.b(R.drawable.msg_permissions, md6.M0(2131745044, null), md6.M0(2131745043, null), true);
            return;
        }
        if (i == sj6Var.e) {
            hseVar.b(R.drawable.msg_clearcache, md6.M0(2131752021, null), md6.M0(2131752017, null), true);
        } else if (i == sj6Var.f) {
            hseVar.b(R.drawable.msg_newphone, md6.M0(2131752480, null), md6.M0(2131752479, null), true);
        } else if (i == sj6Var.h) {
            hseVar.b(R.drawable.msg_help, md6.M0(2131751706, null), md6.M0(2131751705, null), false);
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
    private final void K(z89 z89Var, int i) {
        cvb cvbVar;
        int i2;
        w8d w8dVar;
        Context context = (Context) this.d;
        ul6 ul6Var = (ul6) this.e;
        ArrayList arrayList = ul6Var.m0;
        long j = ul6Var.f;
        long j2 = ul6Var.n;
        int i3 = z89Var.f;
        View view = z89Var.a;
        boolean z = true;
        if (i3 == 1) {
            bh5 bh5Var = (bh5) view;
            if (i == ul6Var.s) {
                if (ul6Var.s0 && j == yhf.h(ul6Var.getAccountInstance().a).n) {
                    bh5Var.setText(md6.M0(2131746122, null));
                    return;
                } else if (j == yhf.h(ul6Var.getAccountInstance().a).n) {
                    bh5Var.setText(md6.M0(2131752334, null));
                    return;
                } else {
                    bh5Var.setText(md6.M0(2131746852, null));
                    return;
                }
            }
            if (i == ul6Var.P) {
                bh5Var.setText(md6.M0(2131745541, null));
                return;
            } else if (i == ul6Var.T) {
                bh5Var.setText(md6.M0(2131748516, null));
                return;
            } else {
                if (i == ul6Var.W) {
                    bh5Var.setText(md6.M0(2131748517, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            s66 s66Var = (s66) view;
            s66Var.setCanEdit(j == yhf.h(ul6Var.getAccountInstance().a).n);
            if (ul6Var.s0 && j == yhf.h(ul6Var.getAccountInstance().a).n) {
                if (ul6Var.d != null) {
                    s66Var.setLink("https://t.me/" + lc2.K(false, ul6Var.c));
                    s66Var.e(0, null, false);
                    s66Var.b(true);
                    return;
                }
                return;
            }
            s66Var.b(!ul6Var.t0);
            cvb cvbVar2 = ul6Var.e;
            if (cvbVar2 != null) {
                s66Var.setLink(cvbVar2.link);
                s66Var.c(cvbVar2, j2);
                return;
            } else {
                s66Var.setLink(null);
                s66Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            j13 j13Var = (j13) view;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = eve.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            fwe.x(j13Var, drawable, i4, null, mode);
            fwe.x(j13Var, drawable2, eve.e7, null, mode);
            mm2 mm2Var = new mm2(drawable, drawable2);
            String M0 = md6.M0(2131751636, null);
            boolean z2 = !arrayList.isEmpty();
            j13Var.a.l(M0, false);
            j13Var.b.setImageDrawable(mm2Var);
            j13Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = ul6Var.H;
            if (i < i5 || i >= ul6Var.I) {
                cvbVar = (cvb) ul6Var.n0.get(i - ul6Var.L);
            } else {
                cvbVar = (cvb) arrayList.get(i - i5);
            }
            tl6 tl6Var = (tl6) view;
            tl6Var.b(cvbVar, i - ul6Var.H);
            tl6Var.L = z;
            return;
        }
        switch (i3) {
            case 9:
                mse mseVar = (mse) view;
                nlb P0 = ul6Var.getMessagesController().P0(j2);
                jlb O0 = ul6Var.getMessagesController().O0(Long.valueOf(j2));
                if (P0 == null || !P0.paid_media_allowed || !lc2.V(O0)) {
                    mseVar.setText(md6.M0(2131752315, null));
                    break;
                } else {
                    mseVar.setText(md6.M0(2131752314, null));
                    break;
                }
                break;
            case 10:
                il6 il6Var = (il6) view;
                if (i != ul6Var.U) {
                    llb llbVar = (llb) ul6Var.q0.get(i - ul6Var.Y);
                    w8d w8dVar2 = (w8d) ul6Var.o0.get(Long.valueOf(llbVar.admin_id));
                    int i6 = llbVar.invites_count;
                    if (i != ul6Var.Z - 1) {
                        i2 = i6;
                        w8dVar = w8dVar2;
                        if (w8dVar == null) {
                            il6Var.c(w8dVar, wu2.m(0, w8dVar.first_name, w8dVar.last_name), md6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        w8dVar = w8dVar2;
                    }
                } else {
                    w8dVar = ul6Var.getMessagesController().b2(Long.valueOf(j));
                    i2 = ul6Var.j0;
                }
                z = false;
                if (w8dVar == null) {
                }
                break;
            case 11:
                mse mseVar2 = (mse) view;
                if (i == ul6Var.K) {
                    nlb P02 = ul6Var.getMessagesController().P0(j2);
                    jlb O02 = ul6Var.getMessagesController().O0(Long.valueOf(j2));
                    if (P02 == null || !P02.paid_media_allowed || !lc2.V(O02)) {
                        mseVar2.setText(md6.M0(2131752315, null));
                        break;
                    } else {
                        mseVar2.setText(md6.M0(2131752314, null));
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
    private final void L(z89 z89Var, int i) {
        String format;
        jlb jlbVar;
        jlb jlbVar2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        o77 o77Var = (o77) this.e;
        int i7 = z89Var.f;
        View view = z89Var.a;
        if (i7 != 0) {
            if (i7 == 1) {
                fwe.Z(view, (Context) this.d, R.drawable.greydivider_bottom, eve.V6);
                return;
            }
            if (i7 == 2) {
                bh5 bh5Var = (bh5) view;
                if (i == o77Var.S) {
                    bh5Var.setTopMargin(9);
                    bh5Var.setPadding(0, 0, 0, pm.M(8.0f));
                    bh5Var.setText(md6.a0("StatisticOverview", null, 2131744303, new Object[0]));
                    return;
                } else {
                    bh5Var.setTopMargin(11);
                    bh5Var.setPadding(0, 0, 0, 0);
                    bh5Var.setText(md6.a0("PublicShares", null, 2131746114, new Object[0]));
                    return;
                }
            }
            if (i7 == 4) {
                gza gzaVar = (gza) view;
                gzaVar.e(o77Var.r, false);
                gzaVar.setLayoutParams(new l89(-1, -2));
                return;
            }
            if (i7 != 5) {
                if (i7 == 7) {
                    gza gzaVar2 = (gza) view;
                    gzaVar2.e(o77Var.s, false);
                    gzaVar2.setLayoutParams(new l89(-1, -2));
                    return;
                }
                return;
            }
            n77 n77Var = (n77) view;
            TextView[] textViewArr = n77Var.a;
            TextView[] textViewArr2 = n77Var.b;
            o77 o77Var2 = n77Var.c;
            rza rzaVar = o77Var2.i0;
            n57 n57Var = o77Var2.n;
            if (rzaVar != null) {
                i3 = rzaVar.d();
                i4 = rzaVar.a();
                i5 = rzaVar.c();
            } else {
                boolean K4 = n57Var.K4();
                i0d i0dVar = n57Var.l;
                int i8 = K4 ? i0dVar.views.views_count : n57Var.k.views;
                int i9 = n57Var.K4() ? i0dVar.views.forwards_count : n57Var.k.forwards;
                if (n57Var.K4()) {
                    i6 = i0dVar.views.reactions_count;
                } else if (n57Var.k.reactions != null) {
                    i6 = 0;
                    for (int i10 = 0; i10 < n57Var.k.reactions.results.size(); i10++) {
                        i6 += n57Var.k.reactions.results.get(i10).count;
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
            textViewArr2[0].setText(md6.M0(2131744301, null));
            textViewArr[1].setText(pm.p0(o77Var2.Y, 0));
            textViewArr2[1].setText(md6.a0("PublicShares", null, 2131746114, new Object[0]));
            textViewArr[2].setText(pm.p0(i5, 0));
            textViewArr2[2].setText(md6.a0("Reactions", null, 2131745918, new Object[0]));
            nlb nlbVar = o77Var2.a;
            if (nlbVar != null && (nlbVar.available_reactions instanceof hob) && i5 == 0) {
                ((ViewGroup) textViewArr2[2].getParent()).setVisibility(8);
            }
            textViewArr[3].setText(pm.p0(Math.max(0, i4 - o77Var2.Y), 0));
            textViewArr2[3].setText(md6.a0("PrivateShares", null, 2131746277, new Object[0]));
            n77Var.a();
            return;
        }
        il6 il6Var = (il6) view;
        int i11 = o77Var.M;
        n57 n57Var2 = (i < i11 || i >= o77Var.N) ? null : (n57) o77Var.y.get(i - i11);
        a9c a9cVar = n57Var2.k;
        i0d i0dVar2 = n57Var2.l;
        long E0 = n57.E0(a9cVar);
        if (n57Var2.K4()) {
            TLObject b2 = pth.D(E0) ? o77Var.getMessagesController().b2(Long.valueOf(E0)) : o77Var.getMessagesController().O0(Long.valueOf(-E0));
            c1d c1dVar = i0dVar2.views;
            il6Var.c(b2, null, (c1dVar == null || (i2 = c1dVar.views_count) == 0) ? md6.M0(2131747668, null) : md6.G(i2, "Views", new Object[0]), i != o77Var.N - 1);
            iv5 iv5Var = new iv5(this, n57Var2, (byte) 13);
            il6Var.r = i0dVar2;
            il6Var.a.setOnClickListener(iv5Var);
            return;
        }
        il6Var.r = null;
        il6Var.a.setOnClickListener(null);
        if (!pth.D(E0)) {
            jlb O0 = o77Var.getMessagesController().O0(Long.valueOf(-E0));
            if (!lc2.T(O0) || O0.megagroup) {
                int i12 = O0.participants_count;
                jlbVar2 = O0;
                if (i12 != 0) {
                    format = String.format("%1$s, %2$s", md6.G(i12, "Members", new Object[0]), md6.G(n57Var2.k.views, "Views", new Object[0]));
                    jlbVar = O0;
                }
            } else {
                format = md6.G(n57Var2.k.views, "Views", new Object[0]);
                jlbVar = O0;
            }
            if (jlbVar == null) {
                il6Var.c(jlbVar, null, format, i != o77Var.N - 1);
                return;
            }
            return;
        }
        jlbVar2 = o77Var.getMessagesController().b2(Long.valueOf(E0));
        format = null;
        jlbVar = jlbVar2;
        if (jlbVar == null) {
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
    private final void M(z89 z89Var, int i) {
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
        int i31 = z89Var.f;
        if (i31 == 0) {
            bh5 bh5Var = (bh5) z89Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                bh5Var.setText(md6.M0(2131747441, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.I) {
                bh5Var.setText(md6.M0(2131748861, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.O) {
                bh5Var.setText(md6.M0(2131750808, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.Q) {
                bh5Var.setText(md6.M0(2131747423, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.W) {
                bh5Var.setText(md6.M0(2131745646, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.K) {
                bh5Var.setText(md6.M0(2131742625, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.R) {
                bh5Var.setText(md6.M0(2131753687, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    bh5Var.setText(md6.M0(2131744859, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            ase aseVar = (ase) z89Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = rd7.w1(i2).c4;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                aseVar.f(md6.M0(2131748857, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                aseVar.f(md6.M0(2131748856, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                aseVar.f(md6.M0(2131748858, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                aseVar.g(md6.M0(2131748860, null), md6.M0(2131748859, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                aseVar.f(md6.M0(2131751713, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                aseVar.f(md6.M0(2131746759, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.T) {
                aseVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                aseVar.g(md6.M0(2131747408, "NotificationsService"), md6.M0(2131747405, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.Q3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                aseVar.g(md6.M0(2131747407, "NotificationsServiceConnection"), md6.M0(2131747406, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.R3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                aseVar.f(md6.M0(2131753685, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().V, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                aseVar.f(md6.M0(2131753686, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().W, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                aseVar.f(md6.M0(2131753684, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().X, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                aseVar.f(md6.M0(2131748855, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.L) {
                aseVar.f(md6.M0(2131742965, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                aseVar.f(md6.M0(2131754255, "AllAccounts"), rd7.h1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            hse hseVar = (hse) z89Var.a;
            hseVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                hseVar.a(md6.M0(2131745640, "ResetAllNotifications"), md6.M0(2131743237, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    mse mseVar = (mse) z89Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        mseVar.setText(md6.M0(2131744858, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            tte tteVar = (tte) z89Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = rd7.w1(i30).c4;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.M) {
                String string = sharedPreferences2.getString("CallsRingtone", md6.M0(2131751522, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = md6.M0(2131747687, "NoSound");
                }
                tteVar.c(md6.M0(2131742587, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).a0, false);
                ((NotificationsSettingsActivity) this.e).a0 = false;
                return;
            }
            if (i != notificationsSettingsActivity4.L) {
                if (i == notificationsSettingsActivity4.U) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    tteVar.c(md6.M0(2131745804, "RepeatNotifications"), i32 == 0 ? md6.M0(2131745803, "RepeatNotificationsNever") : i32 < 60 ? md6.G(i32, "Minutes", new Object[0]) : md6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).b0, false);
                    ((NotificationsSettingsActivity) this.e).b0 = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                tteVar.c(md6.M0(2131742965, "Vibrate"), md6.M0(2131742964, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 1) {
                tteVar.c(md6.M0(2131742965, "Vibrate"), md6.M0(2131744889, "Short"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 2) {
                tteVar.c(md6.M0(2131742965, "Vibrate"), md6.M0(2131742963, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 3) {
                tteVar.c(md6.M0(2131742965, "Vibrate"), md6.M0(2131748329, "Long"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 4) {
                tteVar.c(md6.M0(2131742965, "Vibrate"), md6.M0(2131747353, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).Z, true);
            }
            ((NotificationsSettingsActivity) this.e).Z = false;
            return;
        }
        vr7 vr7Var = (vr7) z89Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = rd7.w1(i15).c4;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = md6.M0(2131747410, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = md6.M0(2131747464, null);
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
                        M0 = md6.M0(2131747468, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = md6.M0(2131747453, null);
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
                            sb.append(md6.M0(2131747424, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(md6.M0(2131747426, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = md6.e1(i21);
                            sb.append(md6.a0("NotificationsOffUntil", null, 2131747425, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(md6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(md6.M0(2131743612, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(md6.M0(2131747426, "NotificationsOff"));
                        } else {
                            sb.append(md6.M0(2131747424, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(md6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(md6.M0(2131747426, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(md6.M0(2131747467, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(md6.M0(2131747466, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                vr7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = md6.M0(2131747439, null);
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
        vr7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.F(r7).X() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void N(z89 z89Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = z89Var.f;
        View view = z89Var.a;
        boolean z = true;
        if (i9 == 0) {
            ase aseVar = (ase) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                aseVar.f(md6.M0(2131743224, null), yda.B, false);
                return;
            }
            if (i == passcodeActivity.R) {
                aseVar.f(md6.M0(2131745370, null), yda.y, false);
                return;
            }
            if (i != passcodeActivity.O) {
                if (i == passcodeActivity.N) {
                    String M0 = md6.M0(2131742509, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    aseVar.f(M0, c.F(i3).Y(), false);
                    return;
                }
                return;
            }
            String M02 = md6.M0(2131742510, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.F(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            aseVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            tte tteVar = (tte) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                tteVar.b(md6.M0(2131752487, null), true);
                if (yda.q.isEmpty()) {
                    int i10 = eve.y6;
                    tteVar.setTag(Integer.valueOf(i10));
                    fwe.X(tteVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = eve.A6;
                    tteVar.setTag(Integer.valueOf(i11));
                    fwe.X(tteVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = yda.w;
                tteVar.c(md6.M0(2131753754, null), i12 == 0 ? md6.a0("AutoLockDisabled", null, 2131753753, new Object[0]) : i12 < 3600 ? md6.a0("AutoLockInTime", null, 2131753752, md6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? md6.a0("AutoLockInTime", null, 2131753752, md6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : md6.a0("AutoLockInTime", null, 2131753752, md6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = eve.A6;
                tteVar.setTag(Integer.valueOf(i13));
                fwe.X(tteVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                tteVar.b(md6.M0(2131751356, null), false);
                int i14 = eve.k7;
                tteVar.setTag(Integer.valueOf(i14));
                fwe.X(tteVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    d28 d28Var = (d28) view;
                    d28Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    d28Var.a.d();
                    return;
                }
                return;
            }
            bh5 bh5Var = (bh5) view;
            bh5Var.setHeight(46);
            if (i == passcodeActivity.Q) {
                bh5Var.setText(md6.M0(2131745372, null));
                return;
            } else {
                if (i == passcodeActivity.M) {
                    bh5Var.setText(md6.M0(2131742422, null));
                    return;
                }
                return;
            }
        }
        mse mseVar = (mse) view;
        if (i == passcodeActivity.K) {
            mseVar.setText(md6.M0(2131747187, null));
            mseVar.setBackground(null);
            mseVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.L) {
            mseVar.setText(md6.M0(2131753751, null));
            mseVar.getTextView().setGravity(md6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            mseVar.setText(md6.M0(2131742421, null));
            mseVar.getTextView().setGravity(md6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.S) {
            mseVar.setText(md6.M0(2131745371, null));
            mseVar.getTextView().setGravity(md6.a0 ? 5 : 3);
        }
    }

    private final void O(z89 z89Var, int i) {
        zb8 zb8Var = (zb8) z89Var.a;
        ja8 ja8Var = (ja8) this.e;
        zb8Var.setAlbumsCount(ja8Var.n);
        int i2 = 0;
        while (true) {
            byte b = ja8Var.n;
            if (i2 >= b) {
                zb8Var.requestLayout();
                return;
            }
            int i3 = (b * i) + i2;
            if (i3 < ja8Var.d.size()) {
                zb8Var.a(i2, (mp6) ja8Var.d.get(i3));
            } else {
                zb8Var.a(i2, null);
            }
            i2++;
        }
    }

    private final void P(z89 z89Var, int i) {
        ob8 ob8Var = (ob8) this.e;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ya8 ya8Var = (ya8) view;
                ya8Var.setTag(Integer.valueOf(i));
                if (i == ob8Var.H) {
                    ya8Var.a(ob8Var.R, md6.M0(2131743463, null));
                    return;
                } else {
                    if (i == ob8Var.I) {
                        ya8Var.a(ob8Var.S, md6.M0(2131743464, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        za8 za8Var = (za8) view;
        za8Var.setTag(Integer.valueOf(i));
        if (i == ob8Var.b) {
            za8Var.a(md6.M0(2131751049, null), 0, ob8Var.K);
            return;
        }
        if (i == ob8Var.r) {
            za8Var.a(md6.M0(2131748944, null), -100, ob8Var.T);
            return;
        }
        if (i == ob8Var.d) {
            za8Var.a(md6.M0(2131751692, null), -100, ob8Var.M);
            return;
        }
        if (i == ob8Var.c) {
            za8Var.a(md6.M0(2131750780, null), -100, ob8Var.L);
            return;
        }
        if (i == ob8Var.f) {
            za8Var.a(md6.M0(2131742196, null), -100, ob8Var.N);
            return;
        }
        if (i == ob8Var.e) {
            za8Var.a(md6.M0(2131745476, null), -100, ob8Var.O);
            return;
        }
        if (i == ob8Var.w) {
            za8Var.a(md6.M0(2131742871, null), 0, ob8Var.V);
            return;
        }
        if (i == ob8Var.s) {
            za8Var.a(md6.M0(2131744988, null), -100, ob8Var.U);
            return;
        }
        if (i == ob8Var.x) {
            za8Var.a(md6.M0(2131749183, null), 0, ob8Var.W);
            return;
        }
        if (i == ob8Var.y) {
            za8Var.a(md6.M0(2131744890, null), 0, ob8Var.b0);
        } else if (i == ob8Var.h) {
            za8Var.a(md6.M0(2131750769, null), 0, ob8Var.P);
        } else if (i == ob8Var.n) {
            za8Var.a(md6.M0(2131744785, null), 0, ob8Var.Q);
        }
    }

    private final void Q(z89 z89Var, int i) {
        boolean S0;
        wb8 wb8Var = (wb8) this.e;
        mp6 mp6Var = wb8Var.N;
        ArrayList arrayList = wb8Var.n;
        ArrayList arrayList2 = wb8Var.c;
        HashMap hashMap = wb8Var.b;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 0) {
            qa8 qa8Var = (qa8) view;
            qa8Var.setItemSize(wb8Var.V);
            qa8Var.setUnderColor(eve.v0(null, wb8Var.y0, false));
            vf0 imageView = qa8Var.getImageView();
            qa8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (mp6Var != null) {
                vp6 vp6Var = (vp6) mp6Var.e.get(i);
                qa8Var.h(vp6Var, arrayList2.size() > 1, true, false, false);
                int i3 = vp6Var.C;
                qa8Var.e(wb8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                S0 = PhotoViewer.S0(vp6Var.I);
            } else {
                zp6 zp6Var = (zp6) wb8Var.f.get(i);
                qa8Var.i(zp6Var);
                qa8Var.getVideoInfoContainer().setVisibility(4);
                qa8Var.e(wb8Var.e ? arrayList2.indexOf(zp6Var.B) : -1, hashMap.containsKey(zp6Var.B), false);
                S0 = PhotoViewer.S0(zp6Var.g());
            }
            imageView.getImageReceiver().t0(!S0, true);
            qa8Var.getCheckBox().setVisibility((wb8Var.X != 0 || S0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = wb8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            vp6 vp6Var2 = (vp6) mp6Var.e.get(i);
            aea aeaVar = (aea) view;
            aeaVar.setPhotoEntry(vp6Var2);
            aeaVar.b(hashMap.containsKey(Integer.valueOf(vp6Var2.C)), false);
            aeaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            wre wreVar = (wre) view;
            if (i < arrayList.size()) {
                wreVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                wreVar.o(R.drawable.msg_clear_recent, md6.M0(2131751990, null), false);
            }
        }
    }

    private final void R(z89 z89Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        bc8 bc8Var = (bc8) z89Var.a;
        int M = pm.M(85.0f);
        int M2 = i != 0 ? pm.M(6.0f) : 0;
        bc8Var.f = M;
        cg2 cg2Var = bc8Var.c;
        vf0 vf0Var = bc8Var.a;
        ac8 ac8Var = bc8Var.e;
        bc8Var.h = M2;
        ((FrameLayout.LayoutParams) bc8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) vf0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) ac8Var.getLayoutParams()).rightMargin = M2;
        vf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof vp6)) {
            if (obj instanceof zp6) {
                zp6 zp6Var = (zp6) obj;
                bc8Var.setTag(zp6Var);
                bc8Var.setImage(zp6Var);
                ac8Var.setVisibility(4);
                cg2Var.a.f(-1, true, false);
                cg2Var.setVisibility(0);
                return;
            }
            return;
        }
        vp6 vp6Var = (vp6) obj;
        int i2 = vp6Var.C;
        bc8Var.setTag(vp6Var);
        ac8Var.setVisibility(4);
        String str = vp6Var.c;
        if (str != null) {
            vf0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (vp6Var.I != null) {
            vf0Var.s(vp6Var.J, vp6Var.K, true);
            if (!vp6Var.b || vp6Var.d()) {
                StringBuilder m = dja.m(i2, "thumb://", ":");
                m.append(vp6Var.I);
                vf0Var.p(m.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                ac8Var.setVisibility(0);
                bc8Var.d.setText(pm.h0(vp6Var.E, false, false));
                vf0Var.p("vthumb://" + i2 + ":" + vp6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            vf0Var.setImageResource(R.drawable.nophotos);
        }
        cg2Var.a.f(-1, true, false);
        cg2Var.setVisibility(0);
    }

    private final void S(z89 z89Var, int i) {
        Context context = (Context) this.d;
        gk8 gk8Var = (gk8) this.e;
        byte b = gk8Var.R;
        boolean z = gk8Var.h0;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 0) {
            bh5 bh5Var = (bh5) view;
            if (i == gk8Var.l0) {
                bh5Var.setText(md6.M0(z ? gk8Var.D0 != null ? 2131743423 : 2131743403 : 2131746696, null));
                return;
            }
            if (i != gk8Var.q0) {
                if (i == gk8Var.u0) {
                    bh5Var.setText(md6.M0(2131745018, null));
                    return;
                }
                return;
            } else if (b == 1) {
                bh5Var.setText(md6.M0(2131745978, null));
                return;
            } else {
                bh5Var.setText(md6.M0(z ? 2131743421 : 2131754199, null));
                return;
            }
        }
        if (i2 == 6) {
            ase aseVar = (ase) view;
            aseVar.setEnabled(!gk8Var.M);
            aseVar.getCheckBox().setAlpha(!gk8Var.M ? 1.0f : 0.6f);
            if (i == gk8Var.y0) {
                aseVar.f(md6.M0(2131743442, null), gk8Var.L, true);
                aseVar.e(null, true);
                return;
            }
            if (i == gk8Var.z0) {
                aseVar.f(md6.M0(2131743441, null), gk8Var.N, false);
                aseVar.e(null, true);
                return;
            }
            if (i == gk8Var.v0) {
                aseVar.f(md6.M0(2131746709, null), gk8Var.K, (gk8Var.w0 == -1 && gk8Var.x0 == -1) ? false : true);
                aseVar.e(null, true);
                return;
            } else if (i == gk8Var.w0) {
                aseVar.f(md6.M0(2131746697, null), gk8Var.O, gk8Var.x0 != -1);
                aseVar.e(null, true);
                return;
            } else {
                if (i == gk8Var.x0) {
                    aseVar.f(md6.M0(2131746695, null), gk8Var.P, false);
                    aseVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        if (i2 != 2) {
            if (i2 == 3) {
                wre wreVar = (wre) view;
                wreVar.g(-1, eve.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = eve.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                fwe.x(wreVar, drawable, i3, null, mode);
                fwe.x(wreVar, drawable2, eve.e7, null, mode);
                wreVar.p(md6.M0(z ? 2131743417 : 2131754464, null), new mm2(drawable, drawable2), false);
                return;
            }
            return;
        }
        mse mseVar = (mse) view;
        mseVar.setFixedSize(0);
        fwe.Z(mseVar, context, R.drawable.greydivider_bottom, eve.V6);
        if (i == gk8Var.o0) {
            mseVar.setText(md6.M0(2131754465, null));
            return;
        }
        if (i == gk8Var.A0) {
            mseVar.setFixedSize(12);
            mseVar.setText(null);
            return;
        }
        int i4 = gk8Var.n - gk8Var.H;
        if (i4 <= 0) {
            mseVar.setText(md6.M0(z ? 2131743457 : 2131754462, null));
        } else if (z) {
            mseVar.setText(md6.H(',', "TodoNewTaskInfo", i4));
        } else {
            mseVar.setText(md6.a0("AddAnOptionInfo", null, 2131754463, md6.G(i4, "Option", new Object[0])));
        }
    }

    private final void T(z89 z89Var, int i) {
        io8 io8Var = (io8) z89Var.a;
        PremiumPreviewFragment premiumPreviewFragment = ((yn8) this.e).n;
        io8Var.a((ao8) premiumPreviewFragment.d.get(i), i != b() - 1);
        io8Var.c(premiumPreviewFragment.e == i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void U(z89 z89Var, int i) {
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
        int i31 = z89Var.f;
        byte b = 16;
        String str7 = null;
        boolean z5 = false;
        if (i31 == 0) {
            boolean z6 = z89Var.a.getTag() != null && ((Integer) z89Var.a.getTag()).intValue() == i;
            z89Var.a.setTag(Integer.valueOf(i));
            tte tteVar = (tte) z89Var.a;
            tteVar.setBetterLayout(true);
            i2 = ((PrivacySettingsActivity) this.e).webSessionsRow;
            if (i == i2) {
                tteVar.b(md6.M0(2131742158, "WebSessionsTitle"), false);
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
                    tteVar.c(md6.M0(2131746323, "PrivacyPhone"), str7, false, true);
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
                        tteVar.c(md6.M0(2131746348, "PrivacyLastSeen"), str7, false, true);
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
                            tteVar.c(md6.M0(2131746350, null), I04, false, false);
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
                                tteVar.c(md6.M0(2131752539, "Calls"), str7, false, true);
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
                                    tteVar.c(md6.M0(2131746310, "PrivacyProfilePhoto"), str7, false, true);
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
                                        tteVar.c(md6.M0(2131746400, "PrivacyBio"), str7, false, true);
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
                                            tteVar.c(md6.M0(2131746337, null), I03, false, true);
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
                                                tteVar.c(md6.M0(2131746393, null), I02, false, true);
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
                                                    tteVar.c(md6.M0(2131746362, null), I0, false, true);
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
                                                        tteVar.c(md6.M0(2131746370, "PrivacyForwards"), str7, false, true);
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
                                                                M0 = !((PrivacySettingsActivity) this.e).getUserConfig().p() ? md6.M0(2131747285, null) : PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 8);
                                                                z2 = false;
                                                            }
                                                            SpannableStringBuilder H0 = ((PrivacySettingsActivity) this.e).H0(md6.M0(2131746291, null));
                                                            i19 = ((PrivacySettingsActivity) this.e).noncontactsRow;
                                                            tteVar.c(H0, M0, false, i19 != -1);
                                                            fwe.s(tteVar.getValueImageView(), eve.g6, null, PorterDuff.Mode.MULTIPLY);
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
                                                                String M02 = md6.M0(i32, null);
                                                                CharSequence H02 = (!((PrivacySettingsActivity) this.e).getMessagesController().r4.F2.f || ((PrivacySettingsActivity) this.e).getMessagesController().r4.c2.f) ? ((PrivacySettingsActivity) this.e).H0(md6.M0(2131746343, null)) : md6.M0(2131746343, null);
                                                                i18 = ((PrivacySettingsActivity) this.e).musicRow;
                                                                tteVar.c(H02, M02, false, i18 != -1);
                                                            } else if (i == privacySettingsActivity11.K) {
                                                                tteVar.b(md6.M0(2131743588, "TelegramPassport"), true);
                                                            } else {
                                                                i14 = privacySettingsActivity11.deleteAccountRow;
                                                                PrivacySettingsActivity privacySettingsActivity12 = (PrivacySettingsActivity) this.e;
                                                                if (i == i14) {
                                                                    if (privacySettingsActivity12.getContactsController().K != 2) {
                                                                        z = true;
                                                                    } else {
                                                                        int i33 = ((PrivacySettingsActivity) this.e).getContactsController().L;
                                                                        str7 = i33 <= 182 ? md6.G(i33 / 30, "Months", new Object[0]) : i33 == 365 ? md6.G(12, "Months", new Object[0]) : i33 == 548 ? md6.G(18, "Months", new Object[0]) : i33 == 730 ? md6.G(24, "Months", new Object[0]) : i33 > 30 ? md6.G((int) Math.round(i33 / 30.0d), "Months", new Object[0]) : md6.G(i33, "Days", new Object[0]);
                                                                        z = false;
                                                                    }
                                                                    tteVar.c(md6.M0(2131751518, "DeleteAccountIfAwayFor3"), str7, ((PrivacySettingsActivity) this.e).U, false);
                                                                    ((PrivacySettingsActivity) this.e).U = false;
                                                                } else {
                                                                    i15 = privacySettingsActivity12.paymentsClearRow;
                                                                    if (i == i15) {
                                                                        tteVar.b(md6.M0(2131746330, "PrivacyPaymentsClear"), true);
                                                                    } else {
                                                                        PrivacySettingsActivity privacySettingsActivity13 = (PrivacySettingsActivity) this.e;
                                                                        if (i == privacySettingsActivity13.L) {
                                                                            tteVar.b(md6.M0(2131746395, null), true);
                                                                        } else {
                                                                            i16 = privacySettingsActivity13.secretMapRow;
                                                                            if (i == i16) {
                                                                                int i34 = yda.j0;
                                                                                tteVar.c(md6.M0(2131748295, "MapPreviewProvider"), i34 != 0 ? i34 != 1 ? i34 != 2 ? md6.M0(2131748290, "MapPreviewProviderYandex") : md6.M0(2131748293, "MapPreviewProviderNobody") : md6.M0(2131748294, "MapPreviewProviderGoogle") : md6.M0(2131748292, "MapPreviewProviderTelegram"), ((PrivacySettingsActivity) this.e).V, true);
                                                                                ((PrivacySettingsActivity) this.e).V = false;
                                                                            } else {
                                                                                i17 = ((PrivacySettingsActivity) this.e).contactsDeleteRow;
                                                                                if (i == i17) {
                                                                                    tteVar.b(md6.M0(2131743647, "SyncContactsDelete"), true);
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
            tteVar.r = z5;
            tteVar.H = b;
            if (z6) {
                tteVar.I = true;
            } else {
                tteVar.y = z5 ? 1.0f : 0.0f;
            }
            tteVar.invalidate();
            return;
        }
        if (i31 == 1) {
            mse mseVar = (mse) z89Var.a;
            PrivacySettingsActivity privacySettingsActivity14 = (PrivacySettingsActivity) this.e;
            if (i == privacySettingsActivity14.I) {
                mseVar.setText(md6.M0(2131751520, "DeleteAccountHelp"));
                return;
            }
            if (i == privacySettingsActivity14.r) {
                mseVar.setText(md6.M0(2131749023, "GroupsAndChannelsHelp"));
                return;
            }
            if (i == privacySettingsActivity14.w) {
                mseVar.setText(md6.M0(2131745075, "SessionsSettingsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.R) {
                mseVar.setText(md6.M0(2131745212, "SecretWebPageInfo"));
                return;
            }
            if (i == privacySettingsActivity14.M) {
                mseVar.setText(md6.M0(2131746382, "PrivacyBotsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.h) {
                mseVar.setText(md6.M0(2131746349, null));
                return;
            } else if (i == privacySettingsActivity14.P) {
                mseVar.setText(md6.M0(2131743761, "SuggestContactsInfo"));
                return;
            } else {
                if (i == privacySettingsActivity14.y) {
                    mseVar.setText(md6.M0(2131754123, "ArchiveAndMuteInfo"));
                    return;
                }
                return;
            }
        }
        if (i31 == 2) {
            bh5 bh5Var = (bh5) z89Var.a;
            PrivacySettingsActivity privacySettingsActivity15 = (PrivacySettingsActivity) this.e;
            if (i == privacySettingsActivity15.f) {
                bh5Var.setText(md6.M0(2131746302, "PrivacyTitle"));
                return;
            }
            if (i == 0) {
                bh5Var.setText(md6.M0(2131745205, "SecurityTitle"));
                return;
            }
            if (i == privacySettingsActivity15.H) {
                bh5Var.setText(md6.M0(2131751441, "DeleteMyAccount"));
                return;
            }
            if (i == privacySettingsActivity15.Q) {
                bh5Var.setText(md6.M0(2131745224, "SecretChat"));
                return;
            }
            if (i == privacySettingsActivity15.J) {
                bh5Var.setText(md6.M0(2131746383, "PrivacyBots"));
                return;
            } else if (i == privacySettingsActivity15.O) {
                bh5Var.setText(md6.M0(2131751703, "Contacts"));
                return;
            } else {
                if (i == privacySettingsActivity15.x) {
                    bh5Var.setText(md6.M0(2131747886, "NewChatsFromNonContacts"));
                    return;
                }
                return;
            }
        }
        if (i31 == 3) {
            ase aseVar = (ase) z89Var.a;
            i20 = ((PrivacySettingsActivity) this.e).secretWebpageRow;
            if (i == i20) {
                aseVar.f(md6.M0(2131745213, "SecretWebPage"), ((PrivacySettingsActivity) this.e).getMessagesController().E2 == 1, false);
                return;
            }
            i21 = ((PrivacySettingsActivity) this.e).contactsSyncRow;
            if (i == i21) {
                aseVar.f(md6.M0(2131743649, "SyncContacts"), ((PrivacySettingsActivity) this.e).X, true);
                return;
            }
            i22 = ((PrivacySettingsActivity) this.e).contactsSuggestRow;
            if (i == i22) {
                aseVar.f(md6.M0(2131743763, "SuggestContacts"), ((PrivacySettingsActivity) this.e).Z, false);
                return;
            }
            i23 = ((PrivacySettingsActivity) this.e).newChatsRow;
            if (i == i23) {
                aseVar.f(md6.M0(2131754124, "ArchiveAndMute"), ((PrivacySettingsActivity) this.e).a0, false);
                return;
            }
            return;
        }
        if (i31 == 5) {
            View view = z89Var.a;
            wre wreVar = (wre) view;
            boolean z7 = view.getTag() != null && ((Integer) z89Var.a.getTag()).intValue() == i;
            z89Var.a.setTag(Integer.valueOf(i));
            wreVar.setPrioritizeTitleOverValue(false);
            i24 = ((PrivacySettingsActivity) this.e).autoDeleteMesages;
            PrivacySettingsActivity privacySettingsActivity16 = (PrivacySettingsActivity) this.e;
            if (i == i24) {
                int i35 = privacySettingsActivity16.getUserConfig().t0;
                if (i35 == -1) {
                    c0 = null;
                    z5 = true;
                } else {
                    c0 = i35 > 0 ? md6.c0(i35 * 60) : md6.M0(2131746971, "PasswordOff");
                }
                wreVar.u(md6.M0(2131753804, "AutoDeleteMessages"), c0, true, R.drawable.msg2_autodelete, true);
            } else {
                String str8 = "";
                if (i == privacySettingsActivity16.s) {
                    if (privacySettingsActivity16.e0.p0() != 0) {
                        str6 = String.format(md6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).e0.p0()));
                    } else if (((PrivacySettingsActivity) this.e).getMessagesController().a == 0) {
                        z5 = true;
                        str6 = str8;
                    } else {
                        str6 = String.format(md6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).getMessagesController().a));
                    }
                    ((PrivacySettingsActivity) this.e).getMessagesController().a = ((PrivacySettingsActivity) this.e).e0.p0();
                    wreVar.u(md6.M0(2131745074, null), str6, true, R.drawable.msg2_devices, false);
                } else {
                    i25 = privacySettingsActivity16.emailLoginRow;
                    PrivacySettingsActivity privacySettingsActivity17 = (PrivacySettingsActivity) this.e;
                    if (i == i25) {
                        oed oedVar = privacySettingsActivity17.d;
                        if (oedVar == null) {
                            z4 = true;
                            str5 = str8;
                        } else {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(oedVar.login_email_pattern);
                            int indexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.indexOf(42);
                            int lastIndexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.lastIndexOf(42);
                            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                ute uteVar = new ute();
                                uteVar.a |= 256;
                                uteVar.b = indexOf;
                                int i36 = lastIndexOf + 1;
                                uteVar.c = i36;
                                valueOf.setSpan(new vte(uteVar, 0), indexOf, i36, 0);
                            }
                            z4 = false;
                            str5 = valueOf;
                        }
                        wreVar.setPrioritizeTitleOverValue(true);
                        String M03 = md6.M0(2131751125, null);
                        wreVar.y = wreVar.getDefaultImageLeft();
                        wreVar.s = wreVar.c(false);
                        nka nkaVar = wreVar.a;
                        nkaVar.l(M03, false);
                        nkaVar.i(null);
                        nka nkaVar2 = wreVar.d;
                        nkaVar2.setVisibility(0);
                        nkaVar2.l(str5, false);
                        wreVar.c.setVisibility(8);
                        wreVar.h.setVisibility(8);
                        p39 p39Var = wreVar.e;
                        p39Var.setVisibility(0);
                        p39Var.setTranslationX(0.0f);
                        p39Var.setTranslationY(0.0f);
                        p39Var.setPadding(0, pm.M(7.0f), 0, 0);
                        p39Var.setImageResource(R.drawable.msg2_email);
                        wreVar.r = true;
                        wreVar.setWillNotDraw(false);
                        Switch r1 = wreVar.f;
                        if (r1 != null) {
                            r1.setVisibility(8);
                        }
                        cn cnVar = wreVar.P;
                        if (cnVar != null) {
                            cnVar.i(null, false);
                        }
                        z5 = z4;
                    } else {
                        i26 = privacySettingsActivity17.passwordRow;
                        PrivacySettingsActivity privacySettingsActivity18 = (PrivacySettingsActivity) this.e;
                        if (i == i26) {
                            oed oedVar2 = privacySettingsActivity18.d;
                            int i37 = R.drawable.menu_2sv;
                            if (oedVar2 == null) {
                                i30 = R.drawable.menu_2sv;
                                z5 = true;
                                str4 = str8;
                            } else {
                                if (oedVar2.has_password) {
                                    String M04 = md6.M0(2131746970, null);
                                    i37 = R.drawable.menu_2sv_on;
                                    str3 = M04;
                                } else {
                                    str3 = md6.M0(2131746971, null);
                                }
                                i30 = i37;
                                str4 = str3;
                            }
                            wreVar.u(md6.M0(2131743289, null), str4, true, i30, true);
                        } else {
                            i27 = privacySettingsActivity18.passkeysRow;
                            PrivacySettingsActivity privacySettingsActivity19 = (PrivacySettingsActivity) this.e;
                            if (i == i27) {
                                ArrayList arrayList = privacySettingsActivity19.e;
                                if (arrayList == null) {
                                    z5 = true;
                                    str2 = str8;
                                } else if (arrayList.size() == 1 && wreVar.c.getPaint().measureText(((qlc) ((PrivacySettingsActivity) this.e).e.get(0)).name) < pm.q.x / 3.0f) {
                                    str2 = ((qlc) ((PrivacySettingsActivity) this.e).e.get(0)).name;
                                } else if (((PrivacySettingsActivity) this.e).e.size() > 0) {
                                    str2 = ((PrivacySettingsActivity) this.e).e.size() + "";
                                } else {
                                    str2 = md6.M0(2131746971, null);
                                }
                                wreVar.u(md6.M0(2131747183, null), str2, true, R.drawable.msg2_permissions, true);
                            } else {
                                i28 = privacySettingsActivity19.passcodeRow;
                                if (i == i28) {
                                    wreVar.u(md6.M0(2131747189, null), yda.q.length() != 0 ? md6.M0(2131746970, null) : md6.M0(2131746971, null), true, R.drawable.msg2_secret, true);
                                } else {
                                    i29 = ((PrivacySettingsActivity) this.e).blockedRow;
                                    if (i == i29) {
                                        int i38 = ((PrivacySettingsActivity) this.e).getMessagesController().D0;
                                        if (i38 == 0) {
                                            str = md6.M0(2131753636, "BlockedEmpty");
                                        } else if (i38 > 0) {
                                            str = String.format(md6.D0().y, "%d", Integer.valueOf(i38));
                                        } else {
                                            z5 = true;
                                            str = str8;
                                        }
                                        wreVar.u(md6.M0(2131753635, "BlockedUsers"), str, true, R.drawable.msg2_block2, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            wreVar.h(16, z5, z7);
        }
    }

    private final void V(z89 z89Var, int i) {
        String M0;
        up8 up8Var = (up8) this.e;
        boolean z = up8Var.H;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 0) {
            il6 il6Var = (il6) view;
            if (!z) {
                throw null;
            }
            long keyAt = up8Var.getMessagesController().C0.keyAt(i - up8Var.r);
            il6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                jlb O0 = up8Var.getMessagesController().O0(Long.valueOf(-keyAt));
                if (O0 != null) {
                    int i3 = O0.participants_count;
                    il6Var.c(O0, null, i3 != 0 ? md6.G(i3, "Members", new Object[0]) : O0.has_geo ? md6.M0(2131748248, null) : !lc2.t0(O0) ? md6.M0(2131748247, null) : md6.M0(2131748244, null), i != up8Var.s - 1);
                    return;
                }
                return;
            }
            w8d b2 = up8Var.getMessagesController().b2(Long.valueOf(keyAt));
            if (b2 != null) {
                if (b2.bot) {
                    M0 = md6.M0(2131753111, null).substring(0, 1).toUpperCase() + md6.M0(2131753111, null).substring(1);
                } else {
                    String str = b2.phone;
                    M0 = (str == null || str.length() == 0) ? md6.M0(2131747364, null) : dja.l(new StringBuilder("+"), b2.phone, x98.g());
                }
                il6Var.c(b2, null, M0, i != up8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            mse mseVar = (mse) view;
            if (i != up8Var.h) {
                if (i == up8Var.w) {
                    mseVar.setFixedSize(12);
                    mseVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                mseVar.setFixedSize(0);
                mseVar.setText(md6.M0(2131753631, null));
                return;
            } else {
                mseVar.setFixedSize(8);
                mseVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            fl6 fl6Var = (fl6) view;
            fl6Var.a(eve.p6, eve.o6);
            if (z) {
                fl6Var.b(R.drawable.msg_contact_add, 5, md6.M0(2131753646, null), false);
                return;
            } else {
                md6.M0(2131746401, null);
                throw null;
            }
        }
        if (i2 == 3) {
            bh5 bh5Var = (bh5) view;
            if (i == up8Var.n) {
                if (z) {
                    bh5Var.setText(md6.G(up8Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                } else {
                    bh5Var.setText(md6.M0(2131746373, null));
                }
            }
        }
    }

    private final void W(z89 z89Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        TLObject O0;
        int i6;
        int i7;
        uw8 uw8Var = (uw8) this.e;
        ave aveVar = uw8Var.e;
        long j = uw8Var.h;
        long j2 = uw8Var.f;
        int i8 = z89Var.f;
        View view = z89Var.a;
        switch (i8) {
            case 0:
                bh5 bh5Var = (bh5) view;
                if (i != uw8Var.x) {
                    if (i != uw8Var.P) {
                        if (i != uw8Var.Y) {
                            if (i == uw8Var.U) {
                                bh5Var.setText(md6.M0(2131742625, null));
                                break;
                            }
                        } else {
                            bh5Var.setText(md6.M0(2131747436, null));
                            break;
                        }
                    } else {
                        bh5Var.setText(md6.M0(2131746170, null));
                        break;
                    }
                } else {
                    bh5Var.setText(md6.M0(2131750354, null));
                    break;
                }
                break;
            case 1:
                tte tteVar = (tte) view;
                String r = is7.r(j2, j, false);
                i2 = ((e) uw8Var).currentAccount;
                SharedPreferences sharedPreferences = rd7.w1(i2).c4;
                if (i != uw8Var.b0) {
                    fwe.X(tteVar.getTextView(), eve.A6, aveVar);
                    if (i != uw8Var.K) {
                        if (i != uw8Var.V) {
                            if (i != uw8Var.L) {
                                if (i != uw8Var.N) {
                                    if (i != uw8Var.M) {
                                        if (i == uw8Var.W) {
                                            int j3 = tm6.j("calls_vibrate_", r, sharedPreferences, 0);
                                            if (j3 != 0 && j3 != 4) {
                                                if (j3 != 1) {
                                                    if (j3 != 2) {
                                                        if (j3 == 3) {
                                                            tteVar.c(md6.M0(2131742965, null), md6.M0(2131748329, null), false, true);
                                                            break;
                                                        }
                                                    } else {
                                                        tteVar.c(md6.M0(2131742965, null), md6.M0(2131742963, null), false, true);
                                                        break;
                                                    }
                                                } else {
                                                    tteVar.c(md6.M0(2131742965, null), md6.M0(2131744889, null), false, true);
                                                    break;
                                                }
                                            } else {
                                                tteVar.c(md6.M0(2131742965, null), md6.M0(2131742964, null), false, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        int j4 = tm6.j("smart_max_count_", r, sharedPreferences, 2);
                                        int j5 = tm6.j("smart_delay_", r, sharedPreferences, jq7.J2);
                                        if (j4 != 0) {
                                            tteVar.c(md6.M0(2131744792, null), md6.a0("SmartNotificationsInfo", null, 2131744790, Integer.valueOf(j4), md6.G(j5 / 60, "Minutes", new Object[0])), false, uw8Var.N != -1);
                                            break;
                                        } else {
                                            tteVar.c(md6.M0(2131744792, null), md6.M0(2131744791, null), false, uw8Var.N != -1);
                                            break;
                                        }
                                    }
                                } else {
                                    int j6 = tm6.j("priority_", r, sharedPreferences, 3);
                                    if (j6 != 0) {
                                        if (j6 != 1 && j6 != 2) {
                                            if (j6 != 3) {
                                                if (j6 != 4) {
                                                    if (j6 == 5) {
                                                        tteVar.c(md6.M0(2131747438, null), md6.M0(2131747413, null), false, false);
                                                        break;
                                                    }
                                                } else {
                                                    tteVar.c(md6.M0(2131747438, null), md6.M0(2131747414, null), false, false);
                                                    break;
                                                }
                                            } else {
                                                tteVar.c(md6.M0(2131747438, null), md6.M0(2131747412, null), false, false);
                                                break;
                                            }
                                        } else {
                                            tteVar.c(md6.M0(2131747438, null), md6.M0(2131747411, null), false, false);
                                            break;
                                        }
                                    } else {
                                        tteVar.c(md6.M0(2131747438, null), md6.M0(2131747415, null), false, false);
                                        break;
                                    }
                                }
                            } else {
                                int j7 = tm6.j("vibrate_", r, sharedPreferences, 0);
                                if (j7 != 0 && j7 != 4) {
                                    if (j7 != 1) {
                                        if (j7 != 2) {
                                            if (j7 == 3) {
                                                String M0 = md6.M0(2131742965, null);
                                                String M02 = md6.M0(2131748329, null);
                                                if (uw8Var.M == -1 && uw8Var.N == -1) {
                                                    r11 = false;
                                                }
                                                tteVar.c(M0, M02, false, r11);
                                                break;
                                            }
                                        } else {
                                            String M03 = md6.M0(2131742965, null);
                                            String M04 = md6.M0(2131742963, null);
                                            if (uw8Var.M == -1 && uw8Var.N == -1) {
                                                r11 = false;
                                            }
                                            tteVar.c(M03, M04, false, r11);
                                            break;
                                        }
                                    } else {
                                        String M05 = md6.M0(2131742965, null);
                                        String M06 = md6.M0(2131744889, null);
                                        if (uw8Var.M == -1 && uw8Var.N == -1) {
                                            r11 = false;
                                        }
                                        tteVar.c(M05, M06, false, r11);
                                        break;
                                    }
                                } else {
                                    String M07 = md6.M0(2131742965, null);
                                    String M08 = md6.M0(2131742964, null);
                                    if (uw8Var.M == -1 && uw8Var.N == -1) {
                                        r11 = false;
                                    }
                                    tteVar.c(M07, M08, false, r11);
                                    break;
                                }
                            }
                        } else {
                            String string = sharedPreferences.getString(b50.i("ringtone_", r), md6.M0(2131751522, null));
                            if (string.equals("NoSound")) {
                                string = md6.M0(2131747687, null);
                            }
                            tteVar.c(md6.M0(2131742587, null), string, false, false);
                            break;
                        }
                    } else {
                        String string2 = sharedPreferences.getString(b50.i("sound_", r), md6.M0(2131744771, null));
                        long j8 = sharedPreferences.getLong("sound_document_id_" + r, 0L);
                        if (j8 != 0) {
                            dsb c = uw8Var.getMediaDataController().D0.c(j8);
                            string2 = c == null ? md6.M0(2131751602, null) : zs7.m0(c, c.file_name_fixed);
                        } else if (string2.equals("NoSound")) {
                            string2 = md6.M0(2131747687, null);
                        } else if (string2.equals("Default")) {
                            string2 = md6.M0(2131744771, null);
                        }
                        tteVar.c(md6.M0(2131744774, null), string2, false, true);
                        break;
                    }
                } else {
                    tteVar.b(md6.M0(2131745632, null), false);
                    fwe.X(tteVar.getTextView(), eve.k7, aveVar);
                    break;
                }
                break;
            case 2:
                mse mseVar = (mse) view;
                mseVar.setFixedSize(0);
                if (i != uw8Var.S) {
                    if (i != uw8Var.a0) {
                        if (i != uw8Var.O) {
                            if (i == uw8Var.X) {
                                mseVar.setText(md6.M0(2131742590, null));
                                break;
                            }
                        } else if (uw8Var.N != -1) {
                            mseVar.setText(md6.M0(2131746402, null));
                            break;
                        } else {
                            mseVar.setText("");
                            break;
                        }
                    } else {
                        mseVar.setText(md6.M0(2131747434, null));
                        break;
                    }
                } else {
                    mseVar.setText(md6.M0(2131746169, null));
                    break;
                }
                break;
            case 3:
                cse cseVar = (cse) view;
                String r2 = is7.r(j2, j, false);
                i3 = ((e) uw8Var).currentAccount;
                SharedPreferences sharedPreferences2 = rd7.w1(i3).c4;
                StringBuilder sb = new StringBuilder("color_");
                sb.append(r2);
                int j9 = sharedPreferences2.contains(sb.toString()) ? tm6.j("color_", r2, sharedPreferences2, -16776961) : pth.y(j2) ? sharedPreferences2.getInt("GroupLed", -16776961) : sharedPreferences2.getInt("MessagesLed", -16776961);
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        if (cse.f[i9] == j9) {
                            j9 = cse.e[i9];
                        } else {
                            i9++;
                        }
                    }
                }
                cseVar.b(j9, md6.M0(2131747435, null), false);
                break;
            case 4:
                t39 t39Var = (t39) view;
                i4 = ((e) uw8Var).currentAccount;
                SharedPreferences sharedPreferences3 = rd7.w1(i4).c4;
                int j10 = tm6.j("popup_", is7.r(j2, j, false), sharedPreferences3, 0);
                if (j10 == 0) {
                    j10 = sharedPreferences3.getInt(pth.y(j2) ? "popupGroup" : "popupAll", 0) != 0 ? 1 : 2;
                }
                if (i != uw8Var.Q) {
                    if (i == uw8Var.R) {
                        t39Var.c(md6.M0(2131746631, null), j10 == 2, false);
                        t39Var.setTag(2);
                        break;
                    }
                } else {
                    t39Var.c(md6.M0(2131746630, null), j10 == 1, true);
                    t39Var.setTag(1);
                    break;
                }
                break;
            case 5:
                uhf uhfVar = (uhf) view;
                if (pth.D(j2)) {
                    i6 = ((e) uw8Var).currentAccount;
                    O0 = rd7.w1(i6).b2(Long.valueOf(j2));
                } else {
                    i5 = ((e) uw8Var).currentAccount;
                    O0 = rd7.w1(i5).O0(Long.valueOf(-j2));
                }
                uhfVar.a(null, O0);
                break;
            case 6:
                uba ubaVar = (uba) view;
                boolean z = i > 0;
                r11 = i < uw8Var.d0 - 1;
                if (ubaVar.c != z || ubaVar.d != r11) {
                    ubaVar.c = z;
                    ubaVar.d = r11;
                    int i10 = ubaVar.b;
                    if (i10 != 0) {
                        ubaVar.setBackgroundColor(i10);
                        break;
                    } else {
                        ubaVar.setBackground(null);
                        break;
                    }
                }
                break;
            case 7:
                ase aseVar = (ase) view;
                i7 = ((e) uw8Var).currentAccount;
                SharedPreferences sharedPreferences4 = rd7.w1(i7).c4;
                if (i != uw8Var.I) {
                    if (i != uw8Var.J) {
                        if (i == uw8Var.T) {
                            String i11 = b50.i("stories_", is7.r(j2, j, false));
                            if (uw8Var.e0 || (sharedPreferences4.contains("EnableAllStories") && sharedPreferences4.getBoolean("EnableAllStories", true))) {
                                r12 = true;
                            }
                            aseVar.f(md6.M0(2131744127, null), sharedPreferences4.getBoolean(i11, r12), true);
                            break;
                        }
                    } else {
                        String r3 = is7.r(j2, j, false);
                        aseVar.f(md6.M0(2131748143, null), sharedPreferences4.getBoolean("content_preview_" + r3, true), true);
                        break;
                    }
                } else {
                    aseVar.f(md6.M0(2131747456, null), uw8Var.r, true);
                    break;
                }
                break;
        }
    }

    private final void X(z89 z89Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i4 = z89Var.f;
        View view = z89Var.a;
        switch (i4) {
            case 1:
                tte tteVar = (tte) view;
                fwe.X(tteVar.getTextView(), eve.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    tteVar.b(md6.M0(2131754384, null), proxyListActivity.H != -1);
                    break;
                } else if (i == proxyListActivity.H) {
                    fwe.X(tteVar.getTextView(), eve.j7, null);
                    tteVar.b(md6.M0(2131751503, null), false);
                    break;
                }
                break;
            case 2:
                bh5 bh5Var = (bh5) view;
                if (i == proxyListActivity.h) {
                    bh5Var.setText(md6.M0(2131746136, null));
                    break;
                }
                break;
            case 3:
                ase aseVar = (ase) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    aseVar.f(md6.M0(2131743134, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    aseVar.f(md6.M0(2131743136, null), yda.W0, true);
                    break;
                }
                break;
            case 4:
                mse mseVar = (mse) view;
                if (i == proxyListActivity.y) {
                    mseVar.setText(md6.M0(2131746134, null));
                    break;
                }
                break;
            case 5:
                xy8 xy8Var = (xy8) view;
                xda xdaVar = (xda) arrayList2.get(i - proxyListActivity.n);
                xy8Var.setProxy(xdaVar);
                xy8Var.setChecked(yda.x1 == xdaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                xy8Var.h = contains;
                xy8Var.f.a(contains, false);
                xy8Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    jla jlaVar = (jla) view;
                    ArrayList arrayList3 = new ArrayList(yy8.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = md6.a0(null, null, 2131746133, arrayList3.get(i5));
                    }
                    jlaVar.setCallback(new r28((byte) 18));
                    jlaVar.b(yda.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void Y(z89 z89Var, int i) {
        int i2;
        int i3;
        r59 r59Var = (r59) this.e;
        if (d(i) != 1) {
            return;
        }
        tc0 tc0Var = (tc0) z89Var.a;
        tfb tfbVar = (tfb) r59Var.getMediaDataController().h.get(i - r59Var.d);
        String str = tfbVar.reaction;
        i2 = ((e) r59Var).currentAccount;
        boolean contains = str.contains(ut6.e0(i2).T());
        i3 = ((e) r59Var).currentAccount;
        tc0Var.a(tfbVar, contains, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final z89 Z(ViewGroup viewGroup, int i) {
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        wb8 wb8Var = (wb8) this.e;
        boolean z = wb8Var.v0;
        Context context = (Context) this.d;
        if (i != 0) {
            if (i == 1) {
                ViewGroup frameLayout = new FrameLayout(context);
                frameLayout.setLayoutParams(new l89(-1, -2));
                RadialProgressView radialProgressView = new RadialProgressView(context, null);
                radialProgressView.setProgressColor(-11371101);
                frameLayout.addView(radialProgressView, f2i.c(-1.0f, -1));
                viewGroup3 = frameLayout;
            } else if (i == 2) {
                viewGroup3 = new aea(1, null, context);
            } else if (i != 3) {
                yp3 yp3Var = new yp3(context, null);
                yp3Var.setForceDarkTheme(z);
                viewGroup3 = yp3Var;
            } else {
                wre wreVar = new wre(23, context, true);
                wreVar.setLayoutParams(new l89(-1, -2));
                viewGroup2 = wreVar;
                if (z) {
                    fwe.W(wreVar.a, wb8Var.z0, null);
                    fwe.s(wreVar.e, eve.ah, null, PorterDuff.Mode.MULTIPLY);
                    viewGroup2 = wreVar;
                }
            }
            return new k79(viewGroup3);
        }
        qa8 qa8Var = new qa8(context, null);
        qa8Var.setDelegate(new kg4(this));
        qa8Var.getCheckFrame().setVisibility(wb8Var.X != 0 ? 8 : 0);
        viewGroup2 = qa8Var;
        viewGroup3 = viewGroup2;
        return new k79(viewGroup3);
    }

    private final z89 a0(ViewGroup viewGroup, int i) {
        Context context = (Context) this.d;
        bc8 bc8Var = new bc8(context);
        bc8Var.setWillNotDraw(false);
        vf0 vf0Var = new vf0(context);
        bc8Var.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(4.0f));
        bc8Var.addView(vf0Var, f2i.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        bc8Var.b = frameLayout;
        bc8Var.addView(frameLayout, f2i.e(42, 42, 53));
        ac8 ac8Var = new ac8(context);
        bc8Var.e = ac8Var;
        ac8Var.setWillNotDraw(false);
        ac8Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        bc8Var.addView(ac8Var, f2i.e(-1, 16, 83));
        ac8Var.addView(vd4.m(context, R.drawable.ic_video), f2i.e(-2, -2, 19));
        TextView textView = new TextView(context);
        bc8Var.d = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        ac8Var.addView(textView, f2i.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
        cg2 cg2Var = new cg2(24, null, context);
        bc8Var.c = cg2Var;
        cg2Var.setDrawBackgroundAsArc(11);
        cg2Var.b(eve.Q9, eve.R9, eve.P9);
        bc8Var.addView(cg2Var, f2i.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
        cg2Var.setVisibility(0);
        bc8Var.setFocusable(true);
        frameLayout.setOnClickListener(new gl6(this, (byte) 23));
        return new k79(bc8Var);
    }

    private final z89 b0(ViewGroup viewGroup, int i) {
        View view;
        gk8 gk8Var = (gk8) this.e;
        boolean z = gk8Var.g0;
        Object obj = this.d;
        Context context = (Context) obj;
        if (i != 0) {
            byte b = 1;
            if (i == 1) {
                view = new uba(context, (s98) null);
            } else if (i != 2) {
                byte b2 = 3;
                if (i == 3) {
                    View wreVar = new wre(context);
                    fwe.h(eve.X5, null, wreVar);
                    view = wreVar;
                } else if (i == 4) {
                    ek8 ek8Var = new ek8(this, context, z ? 1 : 0, (byte) 0);
                    ek8Var.e();
                    fwe.h(eve.X5, null, ek8Var);
                    ek8Var.d(new l00(this, ek8Var, (byte) 8));
                    view = ek8Var;
                } else if (i == 6) {
                    View aseVar = new ase(context);
                    fwe.h(eve.X5, null, aseVar);
                    view = aseVar;
                } else if (i != 7) {
                    ek8 ek8Var2 = new ek8(this, context, z ? 1 : 0, new gl6(gk8Var, (byte) 27));
                    fwe.h(eve.X5, null, ek8Var2);
                    ek8Var2.d(new l00(this, ek8Var2, (byte) 10));
                    ek8Var2.setShowNextButton(true);
                    EditTextBoldCursor textView = ek8Var2.getTextView();
                    textView.setImeOptions(textView.getImeOptions() | 5);
                    textView.setOnEditorActionListener(new dh(this, ek8Var2, b2));
                    textView.setOnKeyListener(new z6(ek8Var2, (byte) 5));
                    view = ek8Var2;
                } else {
                    ek8 ek8Var3 = new ek8(this, context, z ? 1 : 0, b);
                    ek8Var3.e();
                    fwe.h(eve.X5, null, ek8Var3);
                    ek8Var3.d(new l00(this, ek8Var3, (byte) 9));
                    view = ek8Var3;
                }
            } else {
                view = new mse(context);
            }
        } else {
            View bh5Var = new bh5((Context) obj, eve.F6, 21, 15, false, null);
            fwe.h(eve.X5, null, bh5Var);
            view = bh5Var;
        }
        return tm6.k(view, view, -1, -2);
    }

    private final z89 c0(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        Object obj = this.d;
        Context context = (Context) obj;
        if (i == 0) {
            il6 il6Var = new il6(7, 6, null, (Context) obj, true);
            il6Var.setDelegate(new ws7(this, (byte) 26));
            frameLayout = il6Var;
        } else if (i == 1) {
            frameLayout = new mse(context);
        } else if (i == 2) {
            frameLayout = new fl6(context, null);
        } else if (i != 4) {
            bh5 bh5Var = new bh5((Context) obj, eve.F6, 21, 11, false, null);
            bh5Var.setHeight(43);
            frameLayout = bh5Var;
        } else {
            wre wreVar = new wre(viewGroup.getContext());
            wreVar.k(md6.M0(2131747447, null), false);
            wreVar.g(-1, eve.j7);
            frameLayout = wreVar;
        }
        return new k79(frameLayout);
    }

    private final z89 d0(ViewGroup viewGroup, int i) {
        View bh5Var;
        Context context = (Context) this.d;
        ave aveVar = ((uw8) this.e).e;
        switch (i) {
            case 0:
                bh5Var = new bh5(context, aveVar);
                fwe.h(eve.X5, aveVar, bh5Var);
                break;
            case 1:
                bh5Var = new tte(0, aveVar, context);
                fwe.h(eve.X5, aveVar, bh5Var);
                break;
            case 2:
                bh5Var = new mse(context, aveVar);
                break;
            case 3:
                bh5Var = new cse(context, aveVar);
                fwe.h(eve.X5, aveVar, bh5Var);
                break;
            case 4:
                bh5Var = new t39(context, aveVar);
                fwe.h(eve.X5, aveVar, bh5Var);
                break;
            case 5:
                bh5Var = new uhf(context, aveVar);
                fwe.h(eve.X5, aveVar, bh5Var);
                break;
            case 6:
                bh5Var = new uba(context, (s98) null);
                break;
            default:
                bh5Var = new ase(context, aveVar);
                fwe.h(eve.X5, aveVar, bh5Var);
                break;
        }
        return tm6.k(bh5Var, bh5Var, -1, -2);
    }

    private final z89 e0(ViewGroup viewGroup, int i) {
        View ubaVar;
        Context context = (Context) this.d;
        if (i == 0) {
            ubaVar = new uba(context, (s98) null);
        } else if (i == 1) {
            ubaVar = new tte(context);
            fwe.h(eve.X5, null, ubaVar);
        } else if (i == 2) {
            ubaVar = new bh5(context);
            fwe.h(eve.X5, null, ubaVar);
        } else if (i == 3) {
            ubaVar = new ase(context);
            fwe.h(eve.X5, null, ubaVar);
        } else if (i == 4) {
            ubaVar = new mse(context);
        } else if (i != 6) {
            ubaVar = new xy8((ProxyListActivity) this.e, context);
            fwe.h(eve.X5, null, ubaVar);
        } else {
            ubaVar = new jla(context, null);
            fwe.h(eve.X5, null, ubaVar);
        }
        return tm6.k(ubaVar, ubaVar, -1, -2);
    }

    private final z89 f0(ViewGroup viewGroup, int i) {
        hm5 hm5Var;
        View view;
        View view2;
        r59 r59Var = (r59) this.e;
        Context context = (Context) this.d;
        if (i != 0) {
            if (i == 2) {
                mse mseVar = new mse(context);
                mseVar.setText(md6.M0(2131751275, null));
                view2 = mseVar;
            } else if (i == 3) {
                q59 q59Var = new q59(r59Var, context);
                q59Var.a(false);
                view = q59Var;
            } else if (i != 4) {
                view2 = new tc0(context, true, true);
            } else {
                View m62Var = new m62(context, (byte) 23);
                m62Var.setTag(-33024);
                view2 = m62Var;
            }
            return new k79(view2);
        }
        hm5Var = ((e) r59Var).parentLayout;
        txe txeVar = new txe(context, hm5Var, 2);
        txeVar.setImportantForAccessibility(4);
        txeVar.y = r59Var;
        view = txeVar;
        view2 = view;
        return new k79(view2);
    }

    @Override // d89
    public final void A(z89 z89Var) {
        switch (this.c) {
            case 2:
                View view = z89Var.a;
                if (view instanceof il6) {
                    ((il6) view).a();
                    break;
                }
                break;
            case 14:
                View view2 = z89Var.a;
                if (view2 instanceof il6) {
                    ((il6) view2).a();
                    break;
                }
                break;
            case 15:
                View view3 = z89Var.a;
                if (view3 instanceof il6) {
                    ((il6) view3).a();
                    break;
                }
                break;
        }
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
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (z89Var.f == 0) {
                    break;
                }
                break;
            case 1:
                int b2 = z89Var.b();
                s62 s62Var = (s62) obj;
                if (b2 == s62Var.J0 || b2 == s62Var.V0 || b2 == s62Var.Q0 || b2 == s62Var.U0 || b2 == s62Var.R0 || b2 == s62Var.W0 || b2 == s62Var.S0 || b2 == s62Var.T0 || b2 == s62Var.X0 || b2 == s62Var.Y0 || b2 == s62Var.c1.b || b2 == s62Var.b1.b || b2 == s62Var.a1) {
                    break;
                }
                break;
            case 2:
                int i45 = z89Var.f;
                if (i45 == 0 || i45 == 2) {
                    break;
                }
            case 3:
                break;
            case 4:
                int b3 = z89Var.b();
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
                int b4 = z89Var.b();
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
                if (qm8.G(3)[z89Var.f] == 1) {
                    break;
                }
                break;
            case 10:
                int b5 = z89Var.b();
                ye5 ye5Var = (ye5) obj;
                if (b5 == ye5Var.r || b5 == ye5Var.n || b5 == ye5Var.s || b5 == 0) {
                    break;
                }
                break;
            case 11:
                if (z89Var.f == 0) {
                    break;
                }
                break;
            case 12:
                break;
            case 13:
                int b6 = z89Var.b();
                sj6 sj6Var = (sj6) obj;
                if (b6 == sj6Var.c || b6 == sj6Var.d || b6 == sj6Var.e || b6 == sj6Var.f || b6 == sj6Var.h || b6 == sj6Var.r) {
                    break;
                }
                break;
            case 14:
                int b7 = z89Var.b();
                ul6 ul6Var = (ul6) obj;
                if (ul6Var.U == b7 || ul6Var.y == b7 || ((b7 >= ul6Var.H && b7 < ul6Var.I) || ((b7 >= ul6Var.L && b7 < ul6Var.M) || b7 == ul6Var.R || (b7 >= ul6Var.Y && b7 < ul6Var.Z)))) {
                    break;
                }
                break;
            case 15:
                if (z89Var.f == 0) {
                    break;
                }
                break;
            case 16:
                int b8 = z89Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b8 != notificationsSettingsActivity.y && b8 != notificationsSettingsActivity.H && b8 != notificationsSettingsActivity.I && b8 != notificationsSettingsActivity.O && b8 != notificationsSettingsActivity.Q && b8 != notificationsSettingsActivity.W && b8 != notificationsSettingsActivity.R && b8 != notificationsSettingsActivity.P && b8 != notificationsSettingsActivity.V && b8 != notificationsSettingsActivity.J && b8 != notificationsSettingsActivity.K && b8 != notificationsSettingsActivity.S && b8 != notificationsSettingsActivity.r && b8 != notificationsSettingsActivity.s && b8 != notificationsSettingsActivity.X && b8 != notificationsSettingsActivity.N) {
                    break;
                }
                break;
            case 17:
                int b9 = z89Var.b();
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
                wb8 wb8Var = (wb8) obj;
                if (wb8Var.N == null) {
                    if (TextUtils.isEmpty(wb8Var.w)) {
                        if (z89Var.f != 3) {
                        }
                    } else if (z89Var.b() >= wb8Var.f.size()) {
                    }
                }
                break;
            case 21:
                break;
            case 22:
                int b10 = z89Var.b();
                gk8 gk8Var = (gk8) obj;
                if (b10 != gk8Var.m0 && b10 != gk8Var.y0 && b10 != gk8Var.z0) {
                    if (!gk8Var.M || b10 < (i16 = gk8Var.r0) || b10 >= gk8Var.H + i16) {
                        if (b10 != gk8Var.s0 && b10 != gk8Var.v0 && b10 != gk8Var.w0 && (gk8Var.R != 0 || b10 != gk8Var.x0)) {
                        }
                    } else if (b10 - i16 < gk8Var.y) {
                    }
                    break;
                } else {
                    break;
                }
                break;
            case 23:
                break;
            case 24:
                int b11 = z89Var.b();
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
                int i46 = z89Var.f;
                if (i46 == 0 || i46 == 2 || i46 == 4) {
                    break;
                }
            case 26:
                uw8 uw8Var = (uw8) obj;
                if (z89Var.b() != uw8Var.J) {
                    if (z89Var.b() != uw8Var.b0) {
                        switch (z89Var.f) {
                        }
                    }
                    break;
                } else {
                    break;
                }
                break;
            case 27:
                int b12 = z89Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i43 = proxyListActivity.useProxyRow;
                if (b12 != i43 && b12 != proxyListActivity.w) {
                    i44 = proxyListActivity.proxyAddRow;
                    if (b12 != i44 && b12 != proxyListActivity.H && (b12 < proxyListActivity.n || b12 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 28:
                int i47 = z89Var.f;
                if (i47 == 3 || i47 == 2) {
                    break;
                }
            default:
                if (z89Var.f == 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        sja sjaVar;
        sja sjaVar2;
        sja sjaVar3;
        sja sjaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        sjaVar = ((e) proxyListActivity).simpleActionBar;
        boolean N = sjaVar.N();
        if (size <= 0) {
            if (N) {
                sjaVar2 = ((e) proxyListActivity).simpleActionBar;
                sjaVar2.M();
                int i = proxyListActivity.n;
                o(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        sjaVar3 = ((e) proxyListActivity).simpleActionBar;
        sjaVar3.Z(size, N);
        if (N) {
            return;
        }
        sjaVar4 = ((e) proxyListActivity).simpleActionBar;
        sjaVar4.h0();
        int i2 = proxyListActivity.n;
        o(i2, proxyListActivity.r - i2, 2);
    }

    public final void F() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        proxyListActivity.I.clear();
        int i = proxyListActivity.n;
        o(i, proxyListActivity.r - i, 1);
        E();
    }

    @Override // d89
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                return ((tt) obj2).K;
            case 1:
                return ((s62) obj2).f1;
            case 2:
                ba2 ba2Var = (ba2) obj2;
                if (!ba2Var.x || ba2Var.y) {
                    return ba2Var.Q;
                }
                return 0;
            case 3:
                return ((ArrayList) obj).size();
            case 4:
                return ((DataAutoDownloadActivity) obj2).y;
            case 5:
                return ((DataSettingsActivity) obj2).X;
            case 6:
                return ((yg4) obj2).h.size();
            case 7:
                oh4 oh4Var = (oh4) obj2;
                if (oh4Var.f.isEmpty()) {
                    return 0;
                }
                return ((int) Math.ceil(r0.size() / oh4Var.s)) + (!oh4Var.R ? 1 : 0);
            case 8:
                int size = ((qh4) obj2).t1.size();
                return size < 10 ? size + 1 : size;
            case 9:
                return ((xl4) obj2).I.size();
            case 10:
                ye5 ye5Var = (ye5) obj2;
                if (ye5Var.e) {
                    return 0;
                }
                return ye5Var.x;
            case 11:
                return ((gf5) obj2).K;
            case 12:
                return ((mx5) obj2).r1.size();
            case 13:
                return ((sj6) obj2).w;
            case 14:
                return ((ul6) obj2).b0;
            case 15:
                return ((o77) obj2).U;
            case 16:
                return ((NotificationsSettingsActivity) obj2).Y;
            case 17:
                return ((PasscodeActivity) obj2).T;
            case 18:
                if (((ja8) obj2).d != null) {
                    return (int) Math.ceil(r0.size() / r4.n);
                }
                return 0;
            case 19:
                return ((ob8) obj2).J;
            case 20:
                wb8 wb8Var = (wb8) obj2;
                ArrayList arrayList = wb8Var.n;
                ArrayList arrayList2 = wb8Var.f;
                mp6 mp6Var = wb8Var.N;
                if (mp6Var != null) {
                    return mp6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!wb8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(wb8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                qf8 qf8Var = photoViewer.d;
                if (qf8Var == null || qf8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 22:
                return ((gk8) obj2).B0;
            case 23:
                return ((yn8) obj2).n.d.size();
            case 24:
                return ((PrivacySettingsActivity) obj2).S;
            case 25:
                return ((up8) obj2).e;
            case 26:
                return ((uw8) obj2).d0;
            case 27:
                return ((ProxyListActivity) obj2).e;
            case 28:
                r59 r59Var = (r59) obj2;
                return r59Var.f + (r59Var.e < 0 ? r59Var.getMediaDataController().h.size() : 0) + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override // d89
    public final long c(int i) {
        int i2;
        int i3;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 6:
                return ((yg4) obj).p0.get(i);
            case 19:
            case 20:
                return i;
            case 27:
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
                return ((xda) proxyListActivity.J.get(i - r2)).hashCode();
            default:
                return super.c(i);
        }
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
                s62 s62Var = (s62) obj;
                if (i == s62Var.Q0 || i == s62Var.U0 || i == s62Var.V0 || i == s62Var.R0 || i == s62Var.S0 || i == s62Var.T0 || i == s62Var.W0 || i == s62Var.b1.b || i == s62Var.c1.b) {
                    return 10;
                }
                if (i == s62Var.A0 || i == s62Var.H0 || i == s62Var.L0 || i == s62Var.D0) {
                    return 0;
                }
                if (i == s62Var.G0) {
                    return 1;
                }
                if (i == s62Var.K0 || i == s62Var.M0 || i == s62Var.F0 || i == s62Var.Z0) {
                    return 2;
                }
                if (i == s62Var.J0 || i == s62Var.X0 || i == s62Var.a1) {
                    return 3;
                }
                if (i == s62Var.B0) {
                    return 4;
                }
                if (i == s62Var.C0) {
                    return 11;
                }
                if (i == s62Var.E0) {
                    return 7;
                }
                if (i == s62Var.N0 || i == s62Var.O0 || i == s62Var.Y0) {
                    return 6;
                }
                if (i == s62Var.P0) {
                    return 8;
                }
                return i == 0 ? 9 : 5;
            case 2:
                ba2 ba2Var = (ba2) obj;
                if (i == 0) {
                    return 3;
                }
                if (i == ba2Var.J || i == ba2Var.M) {
                    return 2;
                }
                if (i < ba2Var.K || i >= ba2Var.L) {
                    return i == ba2Var.O ? 4 : 1;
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
                oh4 oh4Var = (oh4) obj;
                return i < ((int) Math.ceil((double) (((float) oh4Var.f.size()) / ((float) oh4Var.s)))) ? 0 : 1;
            case 8:
                return 0;
            case 9:
                return qm8.F(((pl4) ((xl4) obj).I.get(i)).b);
            case 10:
                ye5 ye5Var = (ye5) obj;
                if (i != ye5Var.n && i != ye5Var.s && i != ye5Var.r) {
                    if (i == ye5Var.w || i == ye5Var.h) {
                        return 1;
                    }
                    if (i == 0) {
                        return 2;
                    }
                }
                return 0;
            case 11:
                gf5 gf5Var = (gf5) obj;
                if ((i < gf5Var.I || i >= gf5Var.J) && i != gf5Var.N) {
                    if (i == gf5Var.H || i == gf5Var.L) {
                        return 4;
                    }
                    if (i == gf5Var.y || i == gf5Var.O) {
                        return 1;
                    }
                    if (i == gf5Var.M) {
                        return 5;
                    }
                }
                return 0;
            case 12:
                return 0;
            case 13:
                sj6 sj6Var = (sj6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == sj6Var.c || i == sj6Var.d || i == sj6Var.e || i == sj6Var.f || i == sj6Var.h) {
                    return 1;
                }
                if (i == sj6Var.n) {
                    return 2;
                }
                return i != sj6Var.r ? 4 : 3;
            case 14:
                ul6 ul6Var = (ul6) obj;
                if (i == ul6Var.r) {
                    return 0;
                }
                if (i != ul6Var.s && i != ul6Var.P && i != ul6Var.W && i != ul6Var.T) {
                    if (i == ul6Var.w) {
                        return 2;
                    }
                    if (i == ul6Var.y) {
                        return 3;
                    }
                    if (i == ul6Var.x || i == ul6Var.N || i == ul6Var.Q || i == ul6Var.V || i == ul6Var.X) {
                        return 4;
                    }
                    if ((i >= ul6Var.H && i < ul6Var.I) || (i >= ul6Var.L && i < ul6Var.M)) {
                        return 5;
                    }
                    if (i == ul6Var.J) {
                        return 6;
                    }
                    if (i == ul6Var.O) {
                        return 7;
                    }
                    if (i == ul6Var.R) {
                        return 8;
                    }
                    if (i == ul6Var.S) {
                        return 9;
                    }
                    if (i == ul6Var.U) {
                        return 10;
                    }
                    if (i >= ul6Var.Y && i < ul6Var.Z) {
                        return 10;
                    }
                    if (i == ul6Var.K) {
                        return 11;
                    }
                }
                return 1;
            case 15:
                o77 o77Var = (o77) obj;
                if (o77Var.V.contains(Integer.valueOf(i))) {
                    return 1;
                }
                if (i == o77Var.L || i == o77Var.S) {
                    return 2;
                }
                if (i == o77Var.O) {
                    return 3;
                }
                if (i == o77Var.P) {
                    return 4;
                }
                if (i == o77Var.R) {
                    return 5;
                }
                if (i == o77Var.T) {
                    return 6;
                }
                return i != o77Var.Q ? 0 : 7;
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
                ob8 ob8Var = (ob8) obj;
                return (i == ob8Var.H || i == ob8Var.I) ? 1 : 0;
            case 20:
                wb8 wb8Var = (wb8) obj;
                ArrayList arrayList = wb8Var.f;
                if (wb8Var.c0) {
                    return 2;
                }
                if (wb8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        return i == wb8Var.n.size() ? 4 : 3;
                    }
                    if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 21:
                return 0;
            case 22:
                gk8 gk8Var = (gk8) obj;
                if (i == gk8Var.l0 || i == gk8Var.q0 || i == gk8Var.u0) {
                    return 0;
                }
                if (i == gk8Var.p0) {
                    return 1;
                }
                if (i == gk8Var.t0 || i == gk8Var.A0 || i == gk8Var.o0) {
                    return 2;
                }
                if (i == gk8Var.s0) {
                    return 3;
                }
                if (i == gk8Var.m0) {
                    return 4;
                }
                if (i != gk8Var.n0) {
                    return (i == gk8Var.v0 || i == gk8Var.w0 || i == gk8Var.x0 || i == gk8Var.y0 || i == gk8Var.z0) ? 6 : 5;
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
                up8 up8Var = (up8) obj;
                if (i == up8Var.x) {
                    return 4;
                }
                if (i == up8Var.n) {
                    return 3;
                }
                if (i == up8Var.f) {
                    return 2;
                }
                return (i == up8Var.h || i == up8Var.w) ? 1 : 0;
            case 26:
                uw8 uw8Var = (uw8) obj;
                if (i != uw8Var.x && i != uw8Var.P && i != uw8Var.Y && i != uw8Var.U) {
                    if (i == uw8Var.K || i == uw8Var.L || i == uw8Var.N || i == uw8Var.M || i == uw8Var.V || i == uw8Var.W || i == uw8Var.b0) {
                        return 1;
                    }
                    if (i == uw8Var.S || i == uw8Var.a0 || i == uw8Var.O || i == uw8Var.X) {
                        return 2;
                    }
                    if (i == uw8Var.Z) {
                        return 3;
                    }
                    if (i == uw8Var.Q || i == uw8Var.R) {
                        return 4;
                    }
                    if (i == uw8Var.y) {
                        return 5;
                    }
                    if (i == uw8Var.H || i == uw8Var.c0) {
                        return 6;
                    }
                    if (i == uw8Var.I || i == uw8Var.J || i == uw8Var.T) {
                        return 7;
                    }
                }
                return 0;
            case 27:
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
            case 28:
                r59 r59Var = (r59) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == r59Var.c) {
                    return 2;
                }
                if (i != r59Var.e) {
                    return i == b() - 1 ? 4 : 1;
                }
                return 3;
            case 29:
                return ((c3a) ((ArrayList) this.d).get(i)).a;
        }
    }

    public final void g0(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        xda xdaVar = (xda) proxyListActivity.J.get(i - i2);
        if (arrayList.contains(xdaVar)) {
            arrayList.remove(xdaVar);
        } else {
            arrayList.add(xdaVar);
        }
        h(i, 1);
        E();
    }

    public final void h0() {
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        i3a i3aVar = (i3a) this.e;
        h3a h3aVar = i3aVar.I;
        int i = 0;
        if (i3aVar.U) {
            arrayList.add(new c3a(0));
            arrayList.add(new c3a(6));
        } else {
            arrayList.add(new c3a(0));
            if (h3aVar != null) {
                x2a x2aVar = h3aVar.s;
                boolean z = h3aVar.j;
                if (h3aVar.b() <= 0 && (z || (!h3aVar.e && !h3aVar.m))) {
                    if (!TextUtils.isEmpty(x2aVar.c)) {
                        arrayList.add(new c3a(7));
                    } else if (z) {
                        arrayList.add(new c3a(5));
                    } else if (h3aVar.a <= 0) {
                        arrayList.add(new c3a(5));
                    } else if (x2aVar.b) {
                        arrayList.add(new c3a(8));
                    } else {
                        arrayList.add(new c3a(10));
                    }
                }
            }
            if (h3aVar != null) {
                ArrayList arrayList2 = h3aVar.g;
                ArrayList arrayList3 = h3aVar.i;
                if (h3aVar.f) {
                    while (i < arrayList3.size()) {
                        arrayList.add(new c3a((t0d) arrayList3.get(i)));
                        i++;
                    }
                } else {
                    while (i < arrayList2.size()) {
                        arrayList.add(new c3a((x0d) arrayList2.get(i)));
                        i++;
                    }
                }
            }
            if (h3aVar != null) {
                if (h3aVar.e || h3aVar.m) {
                    if (h3aVar.b() <= 0) {
                        arrayList.add(new c3a(6));
                    } else {
                        arrayList.add(new c3a(4));
                    }
                } else if (h3aVar.k) {
                    arrayList.add(new c3a(11));
                } else {
                    x2a x2aVar2 = h3aVar.s;
                    if (h3aVar.b() < h3aVar.a && TextUtils.isEmpty(x2aVar2.c) && !x2aVar2.b) {
                        arrayList.add(new c3a(12));
                    }
                }
            }
        }
        arrayList.add(new c3a(9));
        f();
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        String str;
        int i2;
        int i3;
        boolean z;
        String G;
        int i4;
        int i5;
        int i6;
        int i7;
        String M0;
        int i8;
        br3 o;
        int i9;
        int i10;
        int i11;
        int i12;
        StringBuilder sb;
        int i13;
        int i14;
        int i15;
        ylc ylcVar;
        a9c a9cVar;
        jlb O0;
        w8d w8dVar;
        String str2;
        String str3;
        a9c a9cVar2;
        byte b = this.c;
        int i16 = 8;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                View view = z89Var.a;
                tt ttVar = (tt) obj2;
                ArrayList arrayList = ttVar.h;
                if (d(i) == 0) {
                    int i17 = i - ttVar.y;
                    rt rtVar = (rt) view;
                    vzc vzcVar = (vzc) arrayList.get(i17);
                    rtVar.b(vzcVar, i17 != arrayList.size() - 1);
                    nx8 nx8Var = rtVar.f;
                    i3 = ((e) ttVar).currentAccount;
                    boolean E0 = ut6.e0(i3).E0(vzcVar.set.id, true);
                    rtVar.a(E0, false, false);
                    xj6 xj6Var = ttVar.a;
                    if (E0) {
                        xj6Var.l(vzcVar.set.id);
                        if (nx8Var != null) {
                            nx8Var.a(false, false);
                        }
                    } else {
                        r5 = xj6Var.h(vzcVar.set.id) >= 0;
                        if (nx8Var != null) {
                            nx8Var.a(r5, false);
                        }
                    }
                    rtVar.setOnCheckedChangeListener(new n(this, vzcVar, (byte) 13));
                    break;
                } else if (d(i) == 2) {
                    mse mseVar = (mse) view;
                    if (i == ttVar.x) {
                        mseVar.setTopPadding(17);
                        mseVar.setBottomPadding(10);
                        if (ttVar.L == 5) {
                            i2 = 2131754088;
                            str = null;
                        } else {
                            str = null;
                            i2 = 2131754077;
                        }
                        mseVar.setText(md6.M0(i2, str));
                        break;
                    } else {
                        mseVar.setTopPadding(10);
                        mseVar.setBottomPadding(17);
                        mseVar.setText(null);
                        break;
                    }
                }
                break;
            case 1:
                Context context = (Context) obj;
                s62 s62Var = (s62) obj2;
                boolean z2 = s62Var.t0;
                kkf kkfVar = s62Var.b1;
                kkf kkfVar2 = s62Var.c1;
                ave aveVar = s62Var.c;
                boolean z3 = s62Var.M;
                int i18 = z89Var.f;
                View view2 = z89Var.a;
                if (i18 != 0) {
                    if (i18 != 6) {
                        if (i18 != 2) {
                            if (i18 != 3) {
                                if (i18 != 9) {
                                    if (i18 == 10) {
                                        hk8 hk8Var = (hk8) view2;
                                        hk8Var.setDivider(false);
                                        if (i == s62Var.Q0) {
                                            hk8Var.a(md6.M0(2131746655, null), md6.M0(2131746654, null), zm5.c, R.drawable.filled_poll_view_24, !s62Var.p0);
                                        } else {
                                            if (i == s62Var.U0) {
                                                hk8Var.a(md6.M0(2131746680, null), md6.M0(2131746679, null), zm5.f, R.drawable.filled_poll_multiple_24, s62Var.q0);
                                            } else if (i == s62Var.S0) {
                                                hk8Var.a(md6.M0(2131746678, null), md6.M0(2131746677, null), zm5.w, R.drawable.filled_poll_revote_24, s62Var.j0);
                                            } else if (i == s62Var.R0) {
                                                hk8Var.a(md6.M0(2131746682, null), md6.M0(2131746681, null), zm5.s, R.drawable.filled_poll_add_24, s62Var.l0);
                                            } else if (i == s62Var.T0) {
                                                hk8Var.a(md6.M0(2131746653, null), md6.M0(2131746652, null), zm5.h, R.drawable.filled_poll_shuffle_24, s62Var.k0);
                                            } else if (i == s62Var.V0) {
                                                hk8Var.a(md6.M0(2131746657, null), md6.M0(2131746656, null), zm5.n, R.drawable.filled_poll_correct_24, s62Var.r0);
                                            } else if (i == kkfVar2.b) {
                                                hk8Var.a(md6.M0(2131746668, null), md6.M0(2131746667, null), zm5.e, R.drawable.filled_location, kkfVar2.a);
                                            } else if (i == kkfVar.b) {
                                                hk8Var.a(md6.M0(2131746660, null), md6.M0(2131746659, null), zm5.d, R.drawable.msg_folders_groups, kkfVar.a);
                                            } else if (i == s62Var.W0) {
                                                hk8Var.a(md6.M0(2131746666, null), md6.M0(2131746665, null), zm5.r, R.drawable.filled_poll_deadline_24, (s62Var.m0 == 0 && s62Var.n0 == 0) ? false : true);
                                                hk8Var = hk8Var;
                                                hk8Var.setDivider((s62Var.m0 == 0 && s62Var.n0 == 0) ? false : true);
                                            }
                                            hk8Var = hk8Var;
                                        }
                                        if (i == s62Var.V0) {
                                            hk8Var.getCheckBox().a.a(z2, false);
                                            break;
                                        } else if (i == s62Var.R0) {
                                            Switch checkBox = hk8Var.getCheckBox();
                                            if (!s62Var.r0 && !s62Var.p0) {
                                                r5 = false;
                                            }
                                            checkBox.a.a(r5, false);
                                            break;
                                        } else {
                                            hk8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view2.requestLayout();
                                    break;
                                }
                            } else {
                                wre wreVar = (wre) view2;
                                if (i == s62Var.a1) {
                                    String M02 = md6.M0(2131746676, null);
                                    ArrayList arrayList2 = s62Var.e1;
                                    if (arrayList2.isEmpty()) {
                                        G = md6.M0(2131745340, null);
                                        z = false;
                                    } else if (arrayList2.size() == 1) {
                                        z = false;
                                        G = md6.i0(2131750439, (String) arrayList2.get(0));
                                    } else {
                                        z = false;
                                        G = md6.G(arrayList2.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    wreVar.q(M02, G, z, true);
                                    break;
                                } else if (i == s62Var.X0) {
                                    s62Var.j0(wreVar, false);
                                    break;
                                } else {
                                    wreVar.g(-1, eve.Rl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int u0 = eve.u0(eve.H6, aveVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.e7, aveVar), mode));
                                    s62Var.D1 = drawable;
                                    s62Var.E1 = drawable2;
                                    wreVar.p(md6.M0(z3 ? 2131743417 : 2131754464, null), new mm2(drawable, drawable2), false);
                                    wreVar.y = 20;
                                    wreVar.s = 58;
                                    break;
                                }
                            }
                        } else {
                            mse mseVar2 = (mse) view2;
                            mseVar2.setFixedSize(0);
                            new mm2(new ColorDrawable(eve.u0(eve.U6, aveVar)), eve.Y0(context, R.drawable.greydivider_bottom, eve.V6)).x = true;
                            if (i == s62Var.F0) {
                                mseVar2.setText(md6.M0(2131754465, null));
                                break;
                            } else if (i == s62Var.M0) {
                                mseVar2.setFixedSize(12);
                                mseVar2.setText(null);
                                break;
                            } else {
                                int i19 = s62Var.b0 - s62Var.e0;
                                if (i19 <= 0) {
                                    mseVar2.setText(md6.M0(z3 ? 2131743457 : 2131754462, null));
                                    break;
                                } else if (z3) {
                                    mseVar2.setText(md6.H(',', "TodoNewTaskInfo", i19));
                                    break;
                                } else if (i == s62Var.Z0) {
                                    mseVar2.setText(md6.M0(2131746669, null));
                                    break;
                                } else {
                                    mseVar2.setText(md6.a0(null, null, 2131754463, md6.G(i19, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        ase aseVar = (ase) view2;
                        if (i == s62Var.N0) {
                            aseVar.f(md6.M0(2131743442, null), s62Var.u0, s62Var.O0 != -1);
                            aseVar.e(null, true);
                            break;
                        } else if (i == s62Var.O0) {
                            aseVar.f(md6.M0(2131743441, null), s62Var.v0, false);
                            aseVar.e(null, true);
                            break;
                        } else if (i == s62Var.Y0) {
                            aseVar.f(md6.M0(2131746670, null), s62Var.o0, false);
                            aseVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    bh5 bh5Var = (bh5) view2;
                    if (i == s62Var.A0) {
                        bh5Var.getTextView().setGravity(19);
                        bh5Var.setText(md6.M0(z3 ? 2131743403 : 2131746696, null));
                        break;
                    } else if (i == s62Var.D0) {
                        bh5Var.getTextView().setGravity(19);
                        bh5Var.setText(md6.M0(2131754466, null));
                        break;
                    } else {
                        bh5Var.getTextView().setGravity((md6.a0 ? 5 : 3) | 16);
                        if (i == s62Var.H0) {
                            if (z2) {
                                bh5Var.setText(md6.M0(2131745978, null));
                                break;
                            } else {
                                bh5Var.setText(md6.M0(z3 ? 2131743421 : 2131754199, null));
                                break;
                            }
                        } else if (i == s62Var.L0) {
                            bh5Var.setText(md6.M0(2131745018, null));
                            break;
                        }
                    }
                }
                break;
            case 2:
                ba2 ba2Var = (ba2) obj2;
                boolean z4 = ba2Var.s;
                int i20 = z89Var.f;
                View view3 = z89Var.a;
                if (i20 != 0) {
                    if (i20 != 1) {
                        if (i20 == 2) {
                            fl6 fl6Var = (fl6) view3;
                            if (z4) {
                                if (ba2Var.h.linked_chat_id != 0) {
                                    int i21 = eve.j7;
                                    fl6Var.a(i21, i21);
                                    fl6Var.b(R.drawable.msg_remove, 5, md6.M0(2131751294, null), false);
                                    break;
                                } else {
                                    fl6Var.a(eve.p6, eve.o6);
                                    fl6Var.b(R.drawable.msg_groups, 5, md6.M0(2131751308, null), true);
                                    break;
                                }
                            } else {
                                int i22 = eve.j7;
                                fl6Var.a(i22, i22);
                                fl6Var.b(R.drawable.msg_remove, 5, md6.M0(2131751296, null), false);
                                break;
                            }
                        }
                    } else {
                        mse mseVar3 = (mse) view3;
                        if (i == ba2Var.P) {
                            mseVar3.setText(md6.M0(2131752228, null));
                            break;
                        } else if (i == ba2Var.N) {
                            if (z4) {
                                mseVar3.setText(md6.M0(2131751310, null));
                                break;
                            } else {
                                mseVar3.setText(md6.M0(2131751306, null));
                                break;
                            }
                        }
                    }
                } else {
                    il6 il6Var = (il6) view3;
                    il6Var.setTag(Integer.valueOf(i));
                    jlb jlbVar = (jlb) ba2Var.w.get(i - ba2Var.K);
                    String K = lc2.K(false, jlbVar);
                    CharSequence i23 = TextUtils.isEmpty(K) ? null : b50.i("@", K);
                    if (i == ba2Var.L - 1 && ba2Var.h.linked_chat_id == 0) {
                        r5 = false;
                    }
                    il6Var.c(jlbVar, null, i23, r5);
                    break;
                }
                break;
            case 3:
                zv2 zv2Var = (zv2) z89Var.a;
                vzc vzcVar2 = (vzc) ((ArrayList) obj).get(i);
                vf0 vf0Var = zv2Var.a;
                zv2Var.d = vzcVar2;
                boolean z5 = vzcVar2 instanceof a0d;
                nka nkaVar = zv2Var.b;
                if (z5) {
                    nkaVar.l(md6.M0(2131747863, null), false);
                    vf0Var.setImageResource(R.drawable.msg_addbot);
                    break;
                } else {
                    nkaVar.l(vzcVar2.set.title, false);
                    dsb dsbVar = vzcVar2.cover;
                    if (dsbVar != null) {
                        qnc y = sc4.y(dsbVar.thumbs, 90, false, null, false);
                        aeb e = iuh.e(vzcVar2.cover, eve.U6, 1.0f, zv2Var.c);
                        dsb dsbVar2 = vzcVar2.cover;
                        if (e != null) {
                            if (y != null) {
                                vf0Var.n(vo5.c(y, dsbVar2), null, "webp", e, vzcVar2);
                                break;
                            } else {
                                vf0Var.n(vo5.b(dsbVar2), null, "webp", e, vzcVar2);
                                break;
                            }
                        } else {
                            vf0Var.n(vo5.c(y, dsbVar2), null, "webp", null, vzcVar2);
                            break;
                        }
                    } else {
                        vf0Var.k(null, null, null, null, null, 0);
                        break;
                    }
                }
            case 4:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i24 = dataAutoDownloadActivity.f;
                br3 br3Var = dataAutoDownloadActivity.K;
                int i25 = z89Var.f;
                View view4 = z89Var.a;
                if (i25 != 0) {
                    if (i25 != 2) {
                        if (i25 != 3) {
                            if (i25 != 4) {
                                if (i25 == 5) {
                                    mse mseVar4 = (mse) view4;
                                    if (i == dataAutoDownloadActivity.x) {
                                        mseVar4.setText(md6.M0(2131753797, null));
                                        mseVar4.setFixedSize(0);
                                        mseVar4.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i24 == 0) {
                                                mseVar4.setText(md6.M0(2131753777, null));
                                            } else if (i24 == 1) {
                                                mseVar4.setText(md6.M0(2131753772, null));
                                            } else if (i24 == 2) {
                                                mseVar4.setText(md6.M0(2131753775, null));
                                            }
                                            mseVar4.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            mseVar4.setText(null);
                                            mseVar4.setFixedSize(12);
                                            mseVar4.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                vr7 vr7Var = (vr7) view4;
                                vr7Var.setDrawLine(true);
                                i5 = dataAutoDownloadActivity.photosRow;
                                if (i == i5) {
                                    M0 = md6.M0(2131753771, null);
                                    i16 = 1;
                                } else {
                                    i6 = dataAutoDownloadActivity.videosRow;
                                    if (i == i6) {
                                        M0 = md6.M0(2131753760, null);
                                        i16 = 4;
                                    } else {
                                        i7 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i7) {
                                            String M03 = md6.M0(2131753763, null);
                                            vr7Var.setDrawLine(false);
                                            M0 = M03;
                                            i16 = -1;
                                        } else {
                                            M0 = md6.M0(2131753792, null);
                                        }
                                    }
                                }
                                if (i24 == 0) {
                                    i15 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = cr3.q(i15).n();
                                } else if (i24 == 1) {
                                    i9 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = cr3.q(i9).p();
                                } else {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = cr3.q(i8).o();
                                }
                                long j = o.b[cr3.x(i16)];
                                StringBuilder sb2 = new StringBuilder();
                                i10 = dataAutoDownloadActivity.storiesRow;
                                if (i != i10) {
                                    i11 = 0;
                                    int i26 = 0;
                                    while (true) {
                                        int[] iArr = o.a;
                                        if (i26 < iArr.length) {
                                            if ((iArr[i26] & i16) != 0) {
                                                if (sb2.length() != 0) {
                                                    sb2.append(", ");
                                                }
                                                if (i26 == 0) {
                                                    sb2.append(md6.M0(2131753795, null));
                                                } else if (i26 == 1) {
                                                    sb2.append(md6.M0(2131753768, null));
                                                } else if (i26 == 2) {
                                                    sb2.append(md6.M0(2131753789, null));
                                                } else if (i26 == 3) {
                                                    sb2.append(md6.M0(2131753796, null));
                                                }
                                                i11++;
                                            }
                                            i26++;
                                        } else {
                                            if (i11 == 4) {
                                                sb2.setLength(0);
                                                i13 = dataAutoDownloadActivity.photosRow;
                                                if (i == i13) {
                                                    sb2.append(md6.M0(2131753780, null));
                                                } else {
                                                    sb2.append(md6.a0("AutoDownloadUpToOnAllChats", null, 2131753761, pm.j0(j, false, false)));
                                                }
                                            } else if (i11 == 0) {
                                                sb2.append(md6.M0(2131753782, null));
                                            } else {
                                                i12 = dataAutoDownloadActivity.photosRow;
                                                sb = i == i12 ? new StringBuilder(md6.a0("AutoDownloadOnFor", null, 2131753779, sb2.toString())) : new StringBuilder(md6.a0("AutoDownloadOnUpToFor", null, 2131753774, pm.j0(j, false, false), sb2.toString()));
                                            }
                                            sb = sb2;
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(md6.a0("AutoDownloadOn", null, 2131753781, sb2.toString()));
                                    i11 = 1;
                                } else {
                                    sb = new StringBuilder(md6.a0("AutoDownloadOff", null, 2131753782, sb2.toString()));
                                    i11 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    vr7Var.setChecked(i11 != 0);
                                }
                                boolean z6 = i11 != 0;
                                i14 = dataAutoDownloadActivity.storiesRow;
                                vr7Var.b(M0, sb, 0, z6, 0, true, i != i14, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.z0((jla) view4);
                            break;
                        }
                    } else {
                        bh5 bh5Var2 = (bh5) view4;
                        if (i == dataAutoDownloadActivity.r) {
                            bh5Var2.setText(md6.M0(2131753793, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            bh5Var2.setText(md6.M0(2131753762, null));
                            break;
                        }
                    }
                } else {
                    ase aseVar2 = (ase) view4;
                    i4 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i4) {
                        aseVar2.setDrawCheckRipple(true);
                        aseVar2.f(md6.M0(2131753784, null), br3Var.g, false);
                        aseVar2.setTag(Integer.valueOf(br3Var.g ? eve.Z5 : eve.Y5));
                        fwe.h(br3Var.g ? eve.Z5 : eve.Y5, null, aseVar2);
                        break;
                    }
                }
                break;
            case 5:
                G(z89Var, i);
                break;
            case 6:
                wg4 wg4Var = (wg4) z89Var.a;
                int id = wg4Var.b != null ? wg4Var.getId() : -1;
                ug4 ug4Var = (ug4) ((yg4) obj2).h.get(i);
                wg4Var.b = ug4Var;
                wg4Var.e = i;
                wg4Var.setContentDescription(ug4Var.b);
                wg4Var.requestLayout();
                boolean z7 = wg4Var.n;
                ug4 ug4Var2 = wg4Var.b;
                if (z7 != (ug4Var2 != null && ug4Var2.g)) {
                    pn.release(wg4Var, wg4Var.r);
                    pn.release(wg4Var, wg4Var.S);
                    pn.release(wg4Var, wg4Var.U);
                    pn.release(wg4Var, wg4Var.W);
                    if (wg4Var.p0) {
                        wg4Var.r = pn.update(wg4Var.b.g ? 26 : 0, wg4Var, wg4Var.r, wg4Var.s);
                        wg4Var.S = pn.update(wg4Var.b.g ? 26 : 0, wg4Var, wg4Var.S, wg4Var.T);
                        wg4Var.U = pn.update(wg4Var.b.g ? 26 : 0, wg4Var, wg4Var.U, wg4Var.V);
                        wg4Var.W = pn.update(wg4Var.b.g ? 26 : 0, wg4Var, wg4Var.W, wg4Var.a0);
                    }
                    wg4Var.n = wg4Var.b.g;
                }
                if (id != wg4Var.getId()) {
                    wg4Var.o0 = wg4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 7:
                oh4 oh4Var = (oh4) obj2;
                jh4 jh4Var = oh4Var.W;
                ArrayList arrayList3 = oh4Var.f;
                int i27 = z89Var.f;
                View view5 = z89Var.a;
                if (i27 == 0) {
                    cha chaVar = (cha) view5;
                    chaVar.setItemsCount(oh4Var.s);
                    chaVar.setIsFirst(i == 0);
                    int i28 = 0;
                    while (true) {
                        int i29 = oh4Var.s;
                        if (i28 >= i29) {
                            chaVar.requestLayout();
                            break;
                        } else {
                            int i30 = (i29 * i) + i28;
                            if (i30 < arrayList3.size()) {
                                n57 n57Var = (n57) arrayList3.get(i30);
                                chaVar.c(i28, arrayList3.indexOf(n57Var), n57Var);
                                if (oh4Var.s0.r()) {
                                    int j1 = n57Var.j1();
                                    jh4Var.a = n57.E0(n57Var.k);
                                    jh4Var.b = j1;
                                    chaVar.b(i28, oh4Var.s0.a(jh4Var), true);
                                } else {
                                    chaVar.b(i28, false, true);
                                }
                            } else {
                                chaVar.c(i28, i30, null);
                            }
                            i28++;
                        }
                    }
                } else if (i27 == 3) {
                    fg3 fg3Var = (fg3) view5;
                    fg3Var.w2 = i != b() - 1;
                    n57 n57Var2 = (n57) arrayList3.get(i);
                    r5 = fg3Var.getMessage() != null && fg3Var.getMessage().j1() == n57Var2.j1();
                    fg3Var.R = oh4Var.t0;
                    fg3Var.Z(n57.E0(n57Var2.k), n57Var2, n57Var2.k.date, false, false);
                    if (oh4Var.s0.r()) {
                        int j12 = n57Var2.j1();
                        jh4Var.a = n57.E0(n57Var2.k);
                        jh4Var.b = j12;
                        fg3Var.Y(oh4Var.s0.a(jh4Var), r5);
                        break;
                    } else {
                        fg3Var.Y(false, r5);
                        break;
                    }
                } else if (i27 == 1) {
                    int ceil = (int) Math.ceil(arrayList3.size() / oh4Var.s);
                    int i31 = oh4Var.s;
                    ((fl4) view5).w = i31 - ((ceil * i31) - arrayList3.size());
                    break;
                }
                break;
            case 8:
                Activity activity = (Activity) obj;
                hy0 hy0Var = (hy0) z89Var.a;
                qh4 qh4Var = (qh4) obj2;
                ArrayList arrayList4 = qh4Var.u1;
                ArrayList arrayList5 = qh4Var.t1;
                if (i < arrayList5.size()) {
                    fwe.s(hy0Var.getImageView(), eve.D5, null, PorterDuff.Mode.MULTIPLY);
                    xc7 xc7Var = (xc7) arrayList5.get(i);
                    fwe.X(hy0Var.getTextView(), eve.d5, null);
                    int i32 = xc7Var.g;
                    int i33 = rd7.B5;
                    int i34 = i32 & 31;
                    hy0Var.a(n57.Q5(lw3.m(xc7Var.b, hy0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), xc7Var.c, hy0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new co4(qh4Var.getContext(), i34 == 3 ? R.drawable.msg_openprofile : ((i32 & 64) == 0 || i34 != 31) ? i34 == 8 ? R.drawable.msg_channel : i34 == 4 ? R.drawable.msg_groups : i34 == 1 ? R.drawable.msg_contacts : i34 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, xc7Var.m), false);
                    hy0Var.getTextView().setEmojiColor(eve.u0(eve.xi, qh4Var.K0));
                    for (int i35 = 0; i35 < arrayList4.size(); i35++) {
                        if (!xc7Var.a(l5.a(qh4Var.a), ((Long) arrayList4.get(i35)).longValue())) {
                            r5 = false;
                        }
                    }
                    hy0Var.setChecked(r5);
                    break;
                } else {
                    hy0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = hy0Var.getImageView();
                    int i36 = eve.H6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    fwe.x(imageView, drawable3, i36, null, mode2);
                    fwe.x(hy0Var.getImageView(), drawable4, eve.e7, null, mode2);
                    mm2 mm2Var = new mm2(drawable3, drawable4);
                    fwe.X(hy0Var.getTextView(), eve.k6, null);
                    hy0Var.a(md6.M0(2131751639, null), 0, mm2Var, false);
                    break;
                }
                break;
            case 9:
                View view6 = z89Var.a;
                pl4 pl4Var = (pl4) ((xl4) obj2).I.get(i);
                int i37 = pl4Var.b;
                gp gpVar = pl4Var.f;
                String str4 = pl4Var.a;
                int F = qm8.F(i37);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            wl4 wl4Var = (wl4) view6;
                            wl4Var.f = str4.toString();
                            wl4Var.d = ((Float) gpVar.get(null)).floatValue();
                            wl4Var.b = pl4Var.d;
                            wl4Var.c = pl4Var.e;
                            wl4Var.e = gpVar;
                            wl4Var.invalidate();
                            break;
                        }
                    } else {
                        bh5 bh5Var3 = (bh5) view6;
                        bh5Var3.setTextColor(eve.v0(null, eve.F6, false));
                        bh5Var3.setText(str4);
                        break;
                    }
                } else {
                    me meVar = (me) view6;
                    meVar.setTextColor(eve.v0(null, eve.d5, false));
                    meVar.a(0, str4);
                    break;
                }
                break;
            case 10:
                ye5 ye5Var = (ye5) obj2;
                int i38 = z89Var.f;
                View view7 = z89Var.a;
                if (i38 != 0) {
                    if (i38 != 1) {
                        if (i38 == 2) {
                            vre vreVar = (vre) view7;
                            cvb cvbVar = ye5Var.f;
                            vreVar.a.setText(cvbVar != null ? cvbVar.link : "error");
                            vreVar.setWillNotDraw(true);
                            break;
                        }
                    } else {
                        mse mseVar5 = (mse) view7;
                        if (i == ye5Var.w) {
                            mseVar5.setText("");
                            break;
                        } else if (i == ye5Var.h) {
                            jlb O02 = ye5Var.getMessagesController().O0(Long.valueOf(ye5Var.d));
                            if (!lc2.T(O02) || O02.megagroup) {
                                mseVar5.setText(md6.M0(2131748547, null));
                                break;
                            } else {
                                mseVar5.setText(md6.M0(2131752317, null));
                                break;
                            }
                        }
                    }
                } else {
                    tte tteVar = (tte) view7;
                    if (i == ye5Var.n) {
                        tteVar.b(md6.M0(2131751685, null), true);
                        break;
                    } else if (i == ye5Var.s) {
                        tteVar.b(md6.M0(2131744981, null), false);
                        break;
                    } else if (i == ye5Var.r) {
                        tteVar.b(md6.M0(2131745551, null), true);
                        break;
                    }
                }
                break;
            case 11:
                H(z89Var, i);
                break;
            case 12:
                I(z89Var, i);
                break;
            case 13:
                J(z89Var, i);
                break;
            case 14:
                K(z89Var, i);
                break;
            case 15:
                L(z89Var, i);
                break;
            case 16:
                M(z89Var, i);
                break;
            case 17:
                N(z89Var, i);
                break;
            case 18:
                O(z89Var, i);
                break;
            case 19:
                P(z89Var, i);
                break;
            case 20:
                Q(z89Var, i);
                break;
            case 21:
                R(z89Var, i);
                break;
            case 22:
                S(z89Var, i);
                break;
            case 23:
                T(z89Var, i);
                break;
            case 24:
                U(z89Var, i);
                break;
            case 25:
                V(z89Var, i);
                break;
            case 26:
                W(z89Var, i);
                break;
            case 27:
                X(z89Var, i);
                break;
            case 28:
                Y(z89Var, i);
                break;
            default:
                i3a i3aVar = (i3a) obj2;
                ArrayList arrayList6 = (ArrayList) obj;
                if (z89Var.f == 1 && i >= 0 && i < arrayList6.size()) {
                    c3a c3aVar = (c3a) arrayList6.get(i);
                    p49 p49Var = (p49) z89Var.a;
                    x0d x0dVar = c3aVar.b;
                    t0d t0dVar = c3aVar.c;
                    if (x0dVar != null) {
                        if (x0dVar instanceof a1d) {
                            ylcVar = ((a1d) x0dVar).peer_id;
                        } else if (!(x0dVar instanceof z0d) || (a9cVar2 = x0dVar.message) == null) {
                            ylcVar = new umc();
                            ylcVar.user_id = x0dVar.user_id;
                        } else {
                            ylcVar = a9cVar2.peer_id;
                        }
                    } else if (t0dVar != null) {
                        ylcVar = t0dVar.peer_id;
                        if ((t0dVar instanceof v0d) && (a9cVar = t0dVar.message) != null) {
                            ylcVar = a9cVar.peer_id;
                        }
                    } else {
                        ylcVar = null;
                    }
                    long n = pth.n(ylcVar);
                    int i39 = i3aVar.w;
                    if (n >= 0) {
                        w8dVar = rd7.w1(i39).b2(Long.valueOf(n));
                        O0 = null;
                    } else {
                        O0 = rd7.w1(i39).O0(Long.valueOf(-n));
                        w8dVar = null;
                    }
                    boolean remove = i3aVar.J.p.remove(Long.valueOf(n));
                    if (x0dVar != null) {
                        zpc zpcVar = x0dVar.reaction;
                        boolean z8 = (zpcVar == null || (str3 = a69.e(zpcVar).f) == null || !str3.equals("❤")) ? false : true;
                        if (x0dVar instanceof a1d) {
                            p49Var.c(w8dVar, null, null, z8, 0L, ((a1d) x0dVar).story, false, true, remove);
                        } else if (x0dVar instanceof z0d) {
                            long j2 = x0dVar.message != null ? r0.date : 0L;
                            o3a o3aVar = i3aVar.H;
                            p49Var.c(w8dVar, null, null, z8, j2, o3aVar != null ? o3aVar.a : null, true, true, remove);
                        } else {
                            p49Var.c(w8dVar, null, z8 ? null : x0dVar.reaction, z8, x0dVar.date, null, false, true, remove);
                        }
                        byte b2 = i < arrayList6.size() - 1 ? ((c3a) arrayList6.get(i + 1)).a : (byte) -1;
                        if (b2 != 1 && b2 != 11 && b2 != 12) {
                            r5 = false;
                        }
                        p49Var.a = r5;
                        p49Var.a(false, i3aVar.b(x0dVar) ? 1.0f : 0.5f);
                        break;
                    } else {
                        p49 p49Var2 = p49Var;
                        if (t0dVar != null) {
                            if (t0dVar instanceof u0d) {
                                u0d u0dVar = (u0d) t0dVar;
                                zpc zpcVar2 = u0dVar.reaction;
                                boolean z9 = (zpcVar2 == null || (str2 = a69.e(zpcVar2).f) == null || !str2.equals("❤")) ? false : true;
                                p49Var2.c(w8dVar, O0, z9 ? null : u0dVar.reaction, z9, u0dVar.date, null, false, true, remove);
                            } else {
                                if (t0dVar instanceof w0d) {
                                    p49Var2.c(w8dVar, O0, null, false, 0L, ((w0d) t0dVar).story, false, true, remove);
                                } else if (t0dVar instanceof v0d) {
                                    long j3 = t0dVar.message != null ? r0.date : 0L;
                                    o3a o3aVar2 = i3aVar.H;
                                    p49Var2.c(w8dVar, O0, null, false, j3, o3aVar2 != null ? o3aVar2.a : null, true, true, remove);
                                }
                                p49Var2 = p49Var2;
                            }
                            byte b3 = i < arrayList6.size() - 1 ? ((c3a) arrayList6.get(i + 1)).a : (byte) -1;
                            if (b3 != 1 && b3 != 11 && b3 != 12) {
                                r5 = false;
                            }
                            p49Var2.a = r5;
                            p49Var2.a(false, 1.0f);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // d89
    public final void w(z89 z89Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 27:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i3 = z89Var.f;
                View view = z89Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    xy8 xy8Var = (xy8) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != xy8Var.h) {
                        xy8Var.h = contains;
                        xy8Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        xy8Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (z89Var.f != 3 || !list.contains(0)) {
                    t(z89Var, i);
                    break;
                } else {
                    ase aseVar = (ase) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            aseVar.setChecked(yda.W0);
                            break;
                        }
                    } else {
                        aseVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(z89Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v139, types: [android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object, za8] */
    /* JADX WARN: Type inference failed for: r0v24, types: [k92] */
    /* JADX WARN: Type inference failed for: r0v77, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object, wl4] */
    /* JADX WARN: Type inference failed for: r0v87, types: [ef5] */
    /* JADX WARN: Type inference failed for: r0v96, types: [android.view.View, hse] */
    /* JADX WARN: Type inference failed for: r17v6, types: [java.lang.Object, s66] */
    /* JADX WARN: Type inference failed for: r1v12, types: [android.view.View, android.view.ViewGroup, c6] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v29, types: [fh4, fl4] */
    /* JADX WARN: Type inference failed for: r4v14, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, y92] */
    /* JADX WARN: Type inference failed for: r4v6, types: [n62] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        int i2;
        View bh5Var;
        int i3;
        View view;
        FrameLayout il6Var;
        View view2;
        FrameLayout frameLayout;
        ?? r3;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        View xe5Var;
        View view3;
        View view4;
        ave aveVar;
        ave aveVar2;
        View view5;
        View bh5Var2;
        ave aveVar3;
        ave aveVar4;
        ave aveVar5;
        ave aveVar6;
        ave aveVar7;
        View aseVar;
        ya8 ya8Var;
        View e3aVar;
        byte b = this.c;
        byte b2 = 10;
        byte b3 = 11;
        byte b4 = 7;
        byte b5 = 17;
        byte b6 = 3;
        Object obj = this.e;
        int i4 = 0;
        View view6 = null;
        final byte b7 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                if (i == 0) {
                    rt rtVar = new rt(context, true);
                    fwe.h(eve.X5, null, rtVar);
                    view6 = rtVar;
                } else if (i == 1) {
                    view6 = new dc6(context);
                } else if (i == 2) {
                    view6 = new mse(context);
                }
                view6.setLayoutParams(new l89(-1, -2));
                return new k79(view6);
            case 1:
                Context context2 = (Context) obj2;
                s62 s62Var = (s62) obj;
                boolean z = s62Var.M;
                ave aveVar8 = s62Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        bh5Var = new bh5((Context) obj2, eve.F6, 21, 15, false, s62Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        View ubaVar = new uba(context2, (s98) null);
                        new mm2(new ColorDrawable(eve.u0(eve.U6, aveVar8)), eve.Y0(context2, R.drawable.greydivider, eve.V6)).x = true;
                        bh5Var = ubaVar;
                        break;
                    case 2:
                        i2 = -2;
                        bh5Var = new mse(context2, aveVar8);
                        break;
                    case 3:
                        i2 = -2;
                        bh5Var = new wre(context2, aveVar8);
                        break;
                    case 4:
                    case 11:
                        i2 = -2;
                        o62 o62Var = new o62(this, (Context) obj2, s62Var.a0 ? 1 : 0, s62Var.c, i);
                        if (i == 11 && !z) {
                            o62Var.setTextRight(98);
                            oj8 b8 = o62Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b8.setOnClickListener(new View.OnClickListener(this) { // from class: n62
                                public final /* synthetic */ st b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view7) {
                                    byte b9 = z2;
                                    st stVar = this.b;
                                    switch (b9) {
                                        case 0:
                                            ((s62) stVar.e).t0(-2);
                                            break;
                                        case 1:
                                            ((s62) stVar.e).t0(-3);
                                            break;
                                        default:
                                            ((s62) stVar.e).m0(view7, (jk8) view7.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        o62Var.e();
                        o62Var.setIconsColor(eve.i7);
                        o62Var.d(new p62(this, o62Var, i));
                        bh5Var = o62Var;
                        break;
                    case 5:
                    default:
                        final byte b9 = 2;
                        i3 = -2;
                        q62 q62Var = new q62(this, (Context) obj2, s62Var.a0 ? 1 : 0, new View.OnClickListener(this) { // from class: n62
                            public final /* synthetic */ st b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view7) {
                                byte b92 = b9;
                                st stVar = this.b;
                                switch (b92) {
                                    case 0:
                                        ((s62) stVar.e).t0(-2);
                                        break;
                                    case 1:
                                        ((s62) stVar.e).t0(-3);
                                        break;
                                    default:
                                        ((s62) stVar.e).m0(view7, (jk8) view7.getParent(), true);
                                        break;
                                }
                            }
                        }, s62Var.c);
                        if (!z) {
                            q62Var.setTextRight(jq7.V1);
                            q62Var.b().setOnClickListener(new mc1(this, q62Var, b3));
                        }
                        int i5 = eve.i7;
                        q62Var.setIconsColor(i5);
                        cg2 cg2Var = q62Var.r;
                        if (cg2Var != null) {
                            cg2Var.getCheckBoxBase().i(pm.M(6.0f));
                            CheckBoxBase checkBoxBase = cg2Var.getCheckBoxBase();
                            float f = q62Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        q62Var.getCheckBox().b(-1, i5, eve.e7);
                        q62Var.d(new l00(this, q62Var, b9));
                        q62Var.setShowNextButton(true);
                        EditTextBoldCursor textView = q62Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new dh(this, q62Var, b9));
                        textView.setOnKeyListener(new z6(q62Var, b9));
                        view = q62Var;
                        i2 = i3;
                        bh5Var = view;
                        break;
                    case 6:
                        i3 = -2;
                        view = new ase(context2, aveVar8);
                        i2 = i3;
                        bh5Var = view;
                        break;
                    case 7:
                        i3 = -2;
                        q62 q62Var2 = new q62(this, context2, s62Var.a0 ? 1 : 0);
                        q62Var2.e();
                        if (!z) {
                            q62Var2.setTextRight(98);
                            q62Var2.b().setOnClickListener(new View.OnClickListener(this) { // from class: n62
                                public final /* synthetic */ st b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view7) {
                                    byte b92 = b7;
                                    st stVar = this.b;
                                    switch (b92) {
                                        case 0:
                                            ((s62) stVar.e).t0(-2);
                                            break;
                                        case 1:
                                            ((s62) stVar.e).t0(-3);
                                            break;
                                        default:
                                            ((s62) stVar.e).m0(view7, (jk8) view7.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        q62Var2.setIconsColor(eve.i7);
                        q62Var2.d(new l00(this, q62Var2, b7));
                        view = q62Var2;
                        i2 = i3;
                        bh5Var = view;
                        break;
                    case 8:
                        i3 = -2;
                        View m62Var = new m62(context2, false ? 1 : 0);
                        m62Var.setTag(-33024);
                        view = m62Var;
                        i2 = i3;
                        bh5Var = view;
                        break;
                    case 9:
                        i3 = -2;
                        View wbVar = new wb(b4, context2, this);
                        wbVar.setTag(-33024);
                        view = wbVar;
                        i2 = i3;
                        bh5Var = view;
                        break;
                    case 10:
                        i3 = -2;
                        hk8 hk8Var = new hk8(context2, aveVar8);
                        hk8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = hk8Var;
                        i2 = i3;
                        bh5Var = view;
                        break;
                }
                return tm6.k(bh5Var, bh5Var, -1, i2);
            case 2:
                ba2 ba2Var = (ba2) obj;
                boolean z3 = ba2Var.s;
                Context context3 = (Context) obj2;
                if (i == 0) {
                    il6Var = new il6(6, 2, null, (Context) obj2, false);
                } else if (i == 1) {
                    il6Var = new mse(context3);
                } else if (i == 2) {
                    il6Var = new fl6(context3, null);
                } else if (i != 4) {
                    ?? c6Var = new c6(context3, b4);
                    ?? y92Var = new y92(context3);
                    y92Var.c = yhf.w0;
                    y92Var.setPadding(0, pm.M(12.0f), 0, pm.M(12.0f));
                    y92Var.setOrientation(1);
                    vf0 vf0Var = new vf0(context3);
                    y92Var.a = vf0Var;
                    ic6 ic6Var = new ic6(vf0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", pm.M(104.0f), pm.M(104.0f));
                    y92Var.b = ic6Var;
                    vf0Var.setImageDrawable(ic6Var);
                    y92Var.addView(vf0Var, f2i.t(jq7.o1, jq7.o1, 49, 0, 2, 0, 0));
                    c6Var.addView(y92Var, f2i.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                    TextView textView2 = new TextView(context3);
                    fwe.X(textView2, eve.a9, null);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    if (z3) {
                        nlb nlbVar = ba2Var.h;
                        if (nlbVar == null || nlbVar.linked_chat_id == 0) {
                            textView2.setText(md6.M0(2131751309, null));
                        } else {
                            jlb O0 = ba2Var.getMessagesController().O0(Long.valueOf(ba2Var.h.linked_chat_id));
                            if (O0 != null) {
                                s98.p("DiscussionChannelGroupSetHelp2", null, 2131751311, new Object[]{O0.title}, textView2);
                            }
                        }
                    } else {
                        jlb O02 = ba2Var.getMessagesController().O0(Long.valueOf(ba2Var.h.linked_chat_id));
                        if (O02 != null) {
                            s98.p("DiscussionGroupHelp", null, 2131751307, new Object[]{O02.title}, textView2);
                        }
                    }
                    c6Var.addView(textView2, f2i.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                    c6Var.setTag(-33024);
                    il6Var = c6Var;
                } else {
                    jlb jlbVar = z3 ? (jlb) ba2Var.w.get(0) : ba2Var.f;
                    ?? k92Var = new k92(this, context3, jlbVar, jlbVar, (byte) 1);
                    ba2Var.H = k92Var;
                    il6Var = k92Var;
                }
                return new k79(il6Var);
            case 3:
                zv2 zv2Var = new zv2(viewGroup.getContext(), ((aw2) obj).c0);
                zv2Var.setLayoutParams(new l89(-2, pm.M(48.0f)));
                return new k79(zv2Var);
            case 4:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    ase aseVar2 = new ase(context4);
                    aseVar2.d(eve.a6, eve.I6, eve.J6, eve.K6, eve.L6);
                    aseVar2.setTypeface(pm.o());
                    aseVar2.setHeight(56);
                    view2 = aseVar2;
                } else if (i == 1) {
                    view2 = new uba(context4, (s98) null);
                } else if (i == 2) {
                    view2 = new bh5(context4);
                } else if (i != 3) {
                    view2 = i != 4 ? new mse(context4) : new vr7(context4);
                } else {
                    jla jlaVar = new jla(context4, null);
                    jlaVar.setCallback(new ql2(this, (byte) 15));
                    view2 = jlaVar;
                }
                return tm6.k(view2, view2, -1, -2);
            case 5:
                Context context5 = (Context) obj2;
                View wreVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new wre(context5) : new vr7(context5) : new mse(context5) : new ase(context5) : new bh5(context5, 22) : new tte(context5) : new uba(context5, (s98) null);
                return tm6.k(wreVar, wreVar, -1, -2);
            case 6:
                return new k79(new wg4((yg4) obj, (Context) obj2));
            case 7:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    cha chaVar = new cha(context6);
                    Paint paint = new Paint();
                    chaVar.n = paint;
                    chaVar.s = yhf.w0;
                    chaVar.r = true;
                    paint.setColor(eve.v0(null, eve.ui, false));
                    chaVar.b = new n57[6];
                    chaVar.a = new zga[6];
                    chaVar.c = new int[6];
                    for (int i6 = 0; i6 < 6; i6++) {
                        chaVar.a[i6] = new zga(chaVar, context6);
                        chaVar.addView(chaVar.a[i6]);
                        chaVar.a[i6].setVisibility(4);
                        chaVar.a[i6].setTag(Integer.valueOf(i6));
                        chaVar.a[i6].setOnClickListener(new baa(chaVar, (byte) 4));
                        chaVar.a[i6].setOnLongClickListener(new lu(chaVar, (byte) 18));
                    }
                    chaVar.setDelegate(new kg4(this));
                    frameLayout = chaVar;
                } else {
                    if (i != 2) {
                        r3 = new fh4(b7, context6, this);
                        r3.setIsSingleCell(true);
                        r3.setViewType(2);
                        return tm6.k(r3, r3, -1, -2);
                    }
                    FrameLayout u85Var = new u85(context6, null);
                    u85Var.setBackgroundColor(eve.v0(null, eve.Y6, false) & (-218103809));
                    frameLayout = u85Var;
                }
                r3 = frameLayout;
                return tm6.k(r3, r3, -1, -2);
            case 8:
                hy0 hy0Var = new hy0(0, null, (Activity) obj2);
                hy0Var.setBackground(null);
                hy0Var.setLayoutParams(new l89(-1, -2));
                return new k79(hy0Var);
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = qm8.F(qm8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new bh5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new me(launchActivity, null);
                } else {
                    ?? wl4Var = new wl4(launchActivity);
                    wl4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    wl4Var.h = textPaint;
                    textPaint.setTextSize(pm.M(16.0f));
                    ly9 ly9Var = new ly9(launchActivity);
                    wl4Var.a = ly9Var;
                    ly9Var.setReportChanges(true);
                    ly9Var.setDelegate(new o53((Object) wl4Var, b2));
                    ly9Var.setImportantForAccessibility(2);
                    wl4Var.addView(ly9Var, f2i.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = wl4Var;
                }
                frameLayout2.setLayoutParams(new l89(-1, -2));
                return new k79(frameLayout2);
            case 10:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    FrameLayout tteVar = new tte(context7);
                    fwe.h(eve.X5, null, tteVar);
                    frameLayout3 = tteVar;
                } else if (i != 1) {
                    vre vreVar = new vre(context7);
                    TextView textView3 = new TextView(context7);
                    vreVar.a = textView3;
                    fwe.X(textView3, eve.A6, null);
                    textView3.setTextSize(1, 16.0f);
                    textView3.setGravity((md6.a0 ? 5 : 3) | 16);
                    vreVar.addView(textView3, f2i.d(-1, -2.0f, (md6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                    fwe.h(eve.X5, null, vreVar);
                    frameLayout3 = vreVar;
                } else {
                    frameLayout3 = new mse(context7);
                }
                return new k79(frameLayout3);
            case 11:
                gf5 gf5Var = (gf5) obj;
                Context context8 = (Context) obj2;
                if (i == 0) {
                    FrameLayout j1bVar = new j1b(context8, 3);
                    fwe.h(eve.X5, null, j1bVar);
                    frameLayout4 = j1bVar;
                } else if (i == 1) {
                    frameLayout4 = new mse(context8);
                } else if (i != 5) {
                    FrameLayout bh5Var3 = new bh5(context8);
                    fwe.h(eve.X5, null, bh5Var3);
                    frameLayout4 = bh5Var3;
                } else {
                    ?? ef5Var = new ef5(gf5Var, context8);
                    gf5Var.S = ef5Var;
                    frameLayout4 = ef5Var;
                }
                frameLayout4.setLayoutParams(new l89(-1, -2));
                return new k79(frameLayout4);
            case 12:
                int i7 = ((mx5) obj).u1;
                if (i7 == 0) {
                    xe5Var = new oda(2, null, (Context) obj2);
                    xe5Var.setLayoutParams(new l89(pm.M(80.0f), pm.M(100.0f)));
                } else {
                    xe5Var = new xe5(2, 0, null, (Context) obj2, false, i7 == 2);
                }
                return new k79(xe5Var);
            case 13:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    View bh5Var4 = new bh5(context9);
                    fwe.h(eve.X5, null, bh5Var4);
                    view3 = bh5Var4;
                } else if (i == 1) {
                    ?? hseVar = new hse(context9);
                    hseVar.setMultilineDetail(true);
                    fwe.h(eve.X5, null, hseVar);
                    view3 = hseVar;
                } else if (i == 2) {
                    view3 = new uba(context9, (s98) null);
                } else if (i != 3) {
                    view3 = new mse(context9);
                } else {
                    View tteVar2 = new tte(context9);
                    fwe.h(eve.X5, null, tteVar2);
                    view3 = tteVar2;
                }
                return tm6.k(view3, view3, -1, -2);
            case 14:
                ul6 ul6Var = (ul6) obj;
                Context context10 = (Context) obj2;
                switch (i) {
                    case 1:
                        view4 = new bh5(context10, 23);
                        break;
                    case 2:
                        ?? s66Var = new s66((Context) obj2, ul6Var, null, true, ul6Var.h);
                        s66Var.setPermanent(true);
                        s66Var.setDelegate(new cu3(this, s66Var, b5));
                        view4 = s66Var;
                        break;
                    case 3:
                        aveVar = ((e) ul6Var).resourceProvider;
                        view4 = new j13(64, aveVar, context10);
                        break;
                    case 4:
                        view4 = new uba(context10, (s98) null);
                        break;
                    case 5:
                        view4 = new tl6(ul6Var, context10);
                        break;
                    case 6:
                        fl4 fl4Var = new fl4(context10, null);
                        fl4Var.setIsSingleCell(true);
                        fl4Var.setViewType(9);
                        fl4Var.x = false;
                        view4 = fl4Var;
                        break;
                    case 7:
                        view4 = new uba(context10, (s98) null);
                        break;
                    case 8:
                        tte tteVar3 = new tte(context10);
                        tteVar3.b(md6.M0(2131751498, null), false);
                        fwe.X(tteVar3.getTextView(), eve.j7, null);
                        view4 = tteVar3;
                        break;
                    case 9:
                        view4 = new mse(context10);
                        break;
                    case 10:
                        view4 = new il6(8, 6, null, (Context) obj2, false);
                        break;
                    case 11:
                        aveVar2 = ((e) ul6Var).resourceProvider;
                        view4 = new mse(context10, aveVar2);
                        break;
                    default:
                        FrameLayout c6Var2 = new c6(context10, (byte) 24);
                        c6Var2.addView(new ql6(context10), f2i.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView4 = new TextView(context10);
                        fwe.X(textView4, eve.a9, null);
                        textView4.setTextSize(1, 14.0f);
                        textView4.setGravity(17);
                        textView4.setText(md6.M0(ul6Var.h ? 2131746403 : 2131746404, null));
                        c6Var2.addView(textView4, f2i.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        c6Var2.setTag(-33024);
                        view4 = c6Var2;
                        break;
                }
                return tm6.k(view4, view4, -1, -2);
            case 15:
                Context context11 = (Context) obj2;
                o77 o77Var = (o77) obj;
                if (i == 0) {
                    il6 il6Var2 = new il6(6, 2, o77Var.getResourceProvider(), (Context) obj2, false);
                    il6Var2.setDividerColor(eve.X6);
                    view5 = il6Var2;
                } else if (i == 1) {
                    o77Var.getResourceProvider();
                    view5 = new uba(context11, (s98) null);
                } else if (i != 2) {
                    if (i != 4) {
                        if (i == 5) {
                            View n77Var = new n77(o77Var, context11);
                            n77Var.setLayoutParams(new l89(-1, -2));
                            view5 = n77Var;
                        } else if (i == 6) {
                            View i24Var = new i24(context11, 16);
                            i24Var.setLayoutParams(new l89(-1, 16));
                            view5 = i24Var;
                        } else if (i != 7) {
                            view5 = new dc6(context11, pm.M(40.0f), pm.M(120.0f));
                        }
                    }
                    Context context12 = (Context) obj2;
                    int i8 = i == 4 ? 1 : 2;
                    fh0 fh0Var = new fh0(o77Var.getResourceProvider());
                    o77Var.g0 = fh0Var;
                    view5 = new m77(this, context12, i8, fh0Var, o77Var.getResourceProvider());
                } else {
                    bh5 bh5Var5 = new bh5((Context) obj2, eve.A6, 16, 11, false, o77Var.getResourceProvider());
                    bh5Var5.setHeight(43);
                    view5 = bh5Var5;
                }
                return new k79(view5);
            case 16:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context13 = (Context) obj2;
                if (i == 0) {
                    aveVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    bh5Var2 = new bh5(context13, aveVar3);
                } else if (i == 1) {
                    aveVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    bh5Var2 = new ase(context13, aveVar4);
                } else if (i == 2) {
                    bh5Var2 = new hse(context13);
                } else if (i == 3) {
                    aveVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    bh5Var2 = new vr7(21, 64, aveVar5, (Context) obj2, true);
                } else if (i == 4) {
                    bh5Var2 = new uba(context13, (s98) null);
                } else if (i != 5) {
                    aveVar7 = ((e) notificationsSettingsActivity).resourceProvider;
                    bh5Var2 = new mse(context13, aveVar7);
                } else {
                    aveVar6 = ((e) notificationsSettingsActivity).resourceProvider;
                    bh5Var2 = new tte(0, aveVar6, context13);
                }
                return new k79(bh5Var2);
            case 17:
                Context context14 = (Context) obj2;
                if (i == 0) {
                    aseVar = new ase(context14);
                } else if (i == 1) {
                    aseVar = new tte(context14);
                } else if (i == 3) {
                    aseVar = new bh5(context14);
                } else if (i != 4) {
                    aseVar = new mse(context14);
                } else {
                    aseVar = new d28(context14);
                    aseVar.setTag(-33024);
                }
                return new k79(aseVar);
            case 18:
                Context context15 = (Context) obj2;
                zb8 zb8Var = new zb8(context15);
                zb8Var.e = new Paint();
                zb8Var.b = new mp6[4];
                zb8Var.a = new xb8[4];
                for (int i9 = 4; i4 < i9; i9 = 4) {
                    zb8Var.a[i4] = new xb8(zb8Var, context15);
                    zb8Var.addView(zb8Var.a[i4]);
                    zb8Var.a[i4].setVisibility(i9);
                    zb8Var.a[i4].setTag(Integer.valueOf(i4));
                    zb8Var.a[i4].setOnClickListener(new gl6(zb8Var, (byte) 21));
                    i4++;
                }
                zb8Var.setDelegate(new ws7(this, (byte) 13));
                return new k79(zb8Var);
            case 19:
                Context context16 = (Context) obj2;
                if (i == 0) {
                    ave aveVar9 = ((ob8) obj).M0;
                    ?? za8Var = new za8(context16);
                    za8Var.e = new ci6(za8Var, (byte) 15);
                    TextView textView5 = new TextView(context16);
                    za8Var.a = textView5;
                    textView5.setGravity(5);
                    textView5.setTextColor(-1);
                    textView5.setTextSize(1, 12.0f);
                    textView5.setMaxLines(1);
                    textView5.setSingleLine(true);
                    textView5.setEllipsize(TextUtils.TruncateAt.END);
                    za8Var.addView(textView5, f2i.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView6 = new TextView(context16);
                    za8Var.b = textView6;
                    fwe.X(textView6, eve.ig, aveVar9);
                    textView6.setTextSize(1, 12.0f);
                    textView6.setGravity(5);
                    textView6.setSingleLine(true);
                    za8Var.addView(textView6, f2i.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    bb8 bb8Var = new bb8(context16);
                    Paint paint2 = new Paint();
                    bb8Var.a = paint2;
                    Paint paint3 = new Paint(1);
                    bb8Var.b = paint3;
                    bb8Var.c = pm.M(16.0f);
                    bb8Var.d = 0;
                    bb8Var.e = 0.0f;
                    bb8Var.f = false;
                    paint2.setColor(-11711155);
                    paint3.setColor(-1);
                    za8Var.c = bb8Var;
                    za8Var.addView(bb8Var, f2i.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    za8Var.setSeekBarDelegate(new ws7(this, (byte) 14));
                    ya8Var = za8Var;
                } else {
                    ya8 ya8Var2 = new ya8(context16);
                    ya8Var2.setOnClickListener(new gl6(this, (byte) 19));
                    ya8Var = ya8Var2;
                }
                return new k79(ya8Var);
            case 20:
                return Z(viewGroup, i);
            case 21:
                return a0(viewGroup, i);
            case 22:
                return b0(viewGroup, i);
            case 23:
                xn8 xn8Var = new xn8(this, (Context) obj2);
                xn8Var.setCirclePaintProvider(new n78((Object) this, (Object) xn8Var, (byte) 13));
                return new k79(xn8Var);
            case 24:
                Context context17 = (Context) obj2;
                return new k79(i != 0 ? i != 1 ? i != 2 ? i != 4 ? i != 5 ? new ase(context17) : new wre(context17) : new uba(context17, (s98) null) : new bh5(context17) : new mse(context17) : new tte(context17));
            case 25:
                return c0(viewGroup, i);
            case 26:
                return d0(viewGroup, i);
            case 27:
                return e0(viewGroup, i);
            case 28:
                return f0(viewGroup, i);
            default:
                i3a i3aVar = (i3a) obj;
                int i10 = i3aVar.w;
                e53 e53Var = i3aVar.s;
                switch (i) {
                    case 0:
                        e3aVar = new d3a(this, i3aVar.getContext(), false ? 1 : 0);
                        break;
                    case 1:
                        o67 o67Var = p49.L;
                        e3aVar = new e3a(i10, this, e53Var, i3aVar.getContext());
                        break;
                    case 2:
                    case 9:
                    default:
                        e3aVar = new d3a(this, i3aVar.getContext(), b7);
                        break;
                    case 3:
                        e3aVar = new nk4(i3aVar.getContext(), 70, (byte) 0);
                        break;
                    case 4:
                        fl4 fl4Var2 = new fl4(i3aVar.getContext(), e53Var);
                        fl4Var2.setIsSingleCell(true);
                        fl4Var2.setViewType(28);
                        fl4Var2.x = false;
                        e3aVar = fl4Var2;
                        break;
                    case 5:
                    case 7:
                    case 8:
                    case 10:
                        y22 y22Var = new y22(i3aVar.J.j ? 12 : (i == 10 || i == 7 || i == 8 || i == 5) ? 1 : 0, this, e53Var, i3aVar.getContext());
                        coa coaVar = y22Var.d;
                        if (i == 7) {
                            coaVar.setVisibility(8);
                            y22Var.setSubtitle(md6.M0(2131747703, null));
                        } else if (i == 8) {
                            coaVar.setVisibility(8);
                            y22Var.setSubtitle(md6.M0(2131747758, null));
                        } else if (i == 10) {
                            coaVar.setVisibility(0);
                            coaVar.setText(md6.M0(2131745085, null));
                            y22Var.setSubtitle(md6.M0(2131745087, null));
                        } else if (i3aVar.J.j) {
                            coaVar.setVisibility(8);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) pm.X2(md6.M0(2131750794, null)));
                            boolean R3 = rd7.w1(i10).R3();
                            x76 x76Var = y22Var.e;
                            if (!R3) {
                                spannableStringBuilder.append((CharSequence) "\n\n");
                                byte b10 = 4;
                                spannableStringBuilder.append((CharSequence) pm.S2(md6.M0(2131750793, null), -1, 0, new j1a(i3aVar, b10), null));
                                String M0 = md6.M0(2131748646, null);
                                j1a j1aVar = new j1a(i3aVar, b10);
                                ((LinearLayout.LayoutParams) x76Var.getLayoutParams()).topMargin = pm.M(12.0f);
                                TextView textView7 = new TextView(y22Var.getContext());
                                textView7.setText(M0);
                                int i11 = eve.Bi;
                                ave aveVar10 = y22Var.n;
                                fwe.X(textView7, i11, aveVar10);
                                textView7.setPadding(pm.M(45.0f), pm.M(12.0f), pm.M(45.0f), pm.M(12.0f));
                                textView7.setGravity(17);
                                textView7.setTypeface(pm.o());
                                textView7.setTextSize(1, 15.0f);
                                eg8 eg8Var = new eg8(y22Var.getContext(), (byte) 18);
                                eg8Var.setOnClickListener(new baa(j1aVar, b5));
                                int M = pm.M(8.0f);
                                int i12 = eve.xi;
                                int u0 = eve.u0(i12, aveVar10);
                                int p = im2.p(eve.u0(i11, aveVar10), 30);
                                km9 h0 = eve.h0(M, M, M, M, u0, p, p);
                                bwe M2 = fwe.M(i12);
                                bwe g = fwe.g(i11, 30);
                                eg8Var.setBackground(h0);
                                fwe.j(eg8Var, h0, M2, g, aveVar10);
                                bai.b(eg8Var, 0.05f, 1.5f);
                                eg8Var.addView(textView7);
                                rve rveVar = y22Var.a;
                                rveVar.setClipChildren(false);
                                rveVar.addView(eg8Var, f2i.t(-2, -2, 1, 0, 28, 0, 4));
                            }
                            x76Var.setText(spannableStringBuilder);
                        } else {
                            coaVar.setVisibility(0);
                            if (i3aVar.J.f) {
                                coaVar.setText(md6.M0(2131747711, null));
                                y22Var.setSubtitle(md6.M0(2131747709, null));
                            } else {
                                coaVar.setText(md6.M0(2131747668, null));
                                y22Var.setSubtitle(md6.M0(2131747667, null));
                            }
                        }
                        y22Var.e(false, false);
                        e3aVar = y22Var;
                        break;
                    case 6:
                        fl4 fl4Var3 = new fl4(i3aVar.getContext(), e53Var);
                        fl4Var3.setIsSingleCell(true);
                        fl4Var3.setIgnoreHeightCheck(true);
                        fl4Var3.setItemsCount(20);
                        fl4Var3.setViewType(28);
                        fl4Var3.x = false;
                        e3aVar = fl4Var3;
                        break;
                    case 11:
                    case 12:
                        x76 x76Var2 = new x76(i3aVar.getContext(), null);
                        x76Var2.setTextSize(1, 13.0f);
                        fwe.X(x76Var2, eve.s6, e53Var);
                        fwe.G(x76Var2, eve.D6, e53Var);
                        int M3 = pm.M(16.0f);
                        int M4 = pm.M(21.0f);
                        x76Var2.setPadding(M4, M3, M4, M3);
                        x76Var2.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        x76Var2.setGravity(17);
                        x76Var2.setDisablePaddingsOffsetY(true);
                        if (i == 11) {
                            x76Var2.setText(pm.S2(md6.M0(2131743798, null), -1, 0, new j1a(this, b6), null));
                        } else {
                            x76Var2.setText(md6.M0(2131745086, null));
                        }
                        x76Var2.setLayoutParams(new l89(-1, -2));
                        e3aVar = x76Var2;
                        break;
                }
                return new k79(e3aVar);
        }
    }

    @Override // d89
    public final void y(z89 z89Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                s62 s62Var = (s62) obj;
                i88 i88Var = s62Var.C1;
                boolean z = s62Var.M;
                int i2 = z89Var.f;
                View view = z89Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                jk8 jk8Var = (jk8) view;
                                jk8Var.setTag(1);
                                CharSequence charSequence = s62Var.h0;
                                jk8Var.o(charSequence != null ? charSequence : "", md6.M0(2131754467, null), false);
                                jk8Var.setTag(null);
                                if (!z) {
                                    jk8Var.e.a(i88Var.X(-3), false);
                                }
                                s62Var.x0(z89Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = z89Var.b();
                            jk8 jk8Var2 = (jk8) view;
                            jk8Var2.setTag(1);
                            jk8Var2.a.a(s62Var.q0, false);
                            int i3 = b2 - s62Var.I0;
                            jk8Var2.o(s62Var.c0[i3], md6.M0(z ? 2131743404 : 2131747306, null), true);
                            jk8Var2.setTag(null);
                            if (s62Var.z0 == b2) {
                                EditTextBoldCursor textView = jk8Var2.getTextView();
                                textView.requestFocus();
                                s62Var.d.v(textView);
                                s62Var.z0 = -1;
                            }
                            if (!z) {
                                jk8Var2.e.a(i88Var.X(i3), false);
                            }
                            s62Var.x0(b2, view);
                            break;
                        }
                    } else {
                        jk8 jk8Var3 = (jk8) view;
                        jk8Var3.setTag(1);
                        CharSequence charSequence2 = s62Var.g0;
                        jk8Var3.o(charSequence2 != null ? charSequence2 : "", md6.M0(2131745980, null), false);
                        jk8Var3.setTag(null);
                        jk8Var3.e.a(i88Var.X(-2), false);
                        s62Var.x0(z89Var.b(), view);
                        break;
                    }
                } else {
                    jk8 jk8Var4 = (jk8) view;
                    jk8Var4.setTag(1);
                    CharSequence charSequence3 = s62Var.f0;
                    jk8Var4.o(charSequence3 != null ? charSequence3 : "", md6.M0(z ? 2131743402 : 2131745979, null), true);
                    jk8Var4.setTag(null);
                    s62Var.x0(z89Var.b(), view);
                    break;
                }
                break;
            case 5:
                if (z89Var.f == 3) {
                    ase aseVar = (ase) z89Var.a;
                    int b3 = z89Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.I) {
                        if (b3 != dataSettingsActivity.H) {
                            if (b3 != dataSettingsActivity.J) {
                                if (b3 != dataSettingsActivity.K) {
                                    if (b3 != dataSettingsActivity.N) {
                                        if (b3 == dataSettingsActivity.O) {
                                            boolean z2 = yda.a;
                                            aseVar.setChecked(a3i.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = yda.a;
                                        aseVar.setChecked(a3i.e(2048));
                                        break;
                                    }
                                } else {
                                    aseVar.setChecked(yda.x0);
                                    break;
                                }
                            } else {
                                aseVar.setChecked(yda.w0);
                                break;
                            }
                        } else {
                            aseVar.setChecked(yda.v0);
                            break;
                        }
                    } else {
                        aseVar.setChecked(yda.y0);
                        break;
                    }
                }
                break;
            case 12:
                z89Var.b();
                long G1 = n57.G1(((mx5) obj).v1);
                View view2 = z89Var.a;
                if (!(view2 instanceof xe5)) {
                    oda odaVar = (oda) view2;
                    odaVar.b(G1 == odaVar.getCurrentDialog(), false);
                    break;
                } else {
                    xe5 xe5Var = (xe5) view2;
                    Object object = xe5Var.getObject();
                    xe5Var.c(G1 == (object != null ? object instanceof jlb ? -((jlb) object).id : ((w8d) object).id : 0L), false);
                    break;
                }
            case 22:
                gk8 gk8Var = (gk8) obj;
                boolean z4 = gk8Var.h0;
                int i4 = z89Var.f;
                View view3 = z89Var.a;
                if (i4 != 4) {
                    if (i4 != 5) {
                        if (i4 == 7) {
                            jk8 jk8Var5 = (jk8) view3;
                            jk8Var5.setTag(1);
                            CharSequence charSequence4 = gk8Var.J;
                            jk8Var5.o(charSequence4 != null ? charSequence4 : "", md6.M0(2131754467, null), false);
                            jk8Var5.setTag(null);
                            gk8Var.B0(z89Var.b(), view3);
                            break;
                        }
                    } else {
                        int b4 = z89Var.b();
                        jk8 jk8Var6 = (jk8) view3;
                        jk8Var6.setTag(1);
                        k00 k00Var = jk8Var6.d;
                        int i5 = b4 - gk8Var.r0;
                        boolean z5 = !gk8Var.M || i5 >= gk8Var.y;
                        k00Var.setEnabled(z5);
                        fwe.Y(k00Var, fwe.K(z5 ? 1.0f : 0.6f, eve.A6), gk8Var.getResourceProvider());
                        jk8Var6.o(gk8Var.w[i5], md6.M0(z4 ? 2131743404 : 2131747306, null), true);
                        jk8Var6.setTag(null);
                        ImageView imageView = jk8Var6.f;
                        if (imageView != null) {
                            imageView.setVisibility(z5 ? 0 : 8);
                        }
                        ImageView imageView2 = jk8Var6.h;
                        if (imageView2 != null) {
                            imageView2.setAlpha(z5 ? 1.0f : 0.45f);
                        }
                        if (!gk8Var.j0 && gk8Var.k0 == b4) {
                            EditTextBoldCursor textView2 = jk8Var6.getTextView();
                            textView2.requestFocus();
                            pm.J3(textView2);
                            gk8Var.j0 = false;
                            gk8Var.k0 = -1;
                        }
                        gk8Var.B0(b4, view3);
                        break;
                    }
                } else {
                    jk8 jk8Var7 = (jk8) view3;
                    jk8Var7.setTag(1);
                    k00 k00Var2 = jk8Var7.d;
                    CharSequence charSequence5 = gk8Var.I;
                    jk8Var7.o(charSequence5 != null ? charSequence5 : "", md6.M0(z4 ? 2131743402 : 2131745979, null), false);
                    jk8Var7.setTag(null);
                    jk8Var7.setEnabled(!gk8Var.M);
                    k00Var2.setEnabled(!gk8Var.M);
                    fwe.Y(k00Var2, fwe.K(!gk8Var.M ? 1.0f : 0.6f, eve.A6), gk8Var.getResourceProvider());
                    gk8Var.B0(z89Var.b(), view3);
                    break;
                }
                break;
            case 26:
                uw8 uw8Var = (uw8) obj;
                int i6 = z89Var.f;
                View view4 = z89Var.a;
                if (i6 == 0) {
                    ((bh5) view4).a(null, uw8Var.r);
                    break;
                } else if (i6 == 1) {
                    tte tteVar = (tte) view4;
                    if (z89Var.b() != uw8Var.b0) {
                        tteVar.a(null, uw8Var.r);
                        break;
                    } else {
                        tteVar.a(null, true);
                        break;
                    }
                } else if (i6 == 2) {
                    ((mse) view4).c(null, uw8Var.r);
                    break;
                } else if (i6 == 3) {
                    ((cse) view4).a(null, uw8Var.r);
                    break;
                } else if (i6 == 4) {
                    ((t39) view4).b(null, uw8Var.r);
                    break;
                } else if (i6 == 7) {
                    ase aseVar2 = (ase) view4;
                    if (z89Var.b() != uw8Var.J) {
                        if (z89Var.b() != uw8Var.T) {
                            aseVar2.e(null, true);
                            break;
                        } else {
                            aseVar2.e(null, uw8Var.r);
                            break;
                        }
                    } else {
                        aseVar2.e(null, uw8Var.r);
                        break;
                    }
                }
                break;
            case 27:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (z89Var.f == 3) {
                    ase aseVar3 = (ase) z89Var.a;
                    int b5 = z89Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b5 != i) {
                        if (b5 == proxyListActivity.w) {
                            aseVar3.setChecked(yda.W0);
                            break;
                        }
                    } else {
                        aseVar3.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // d89
    public final void z(z89 z89Var) {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                s62 s62Var = (s62) obj;
                int i = z89Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((jk8) z89Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (s62Var.a0) {
                            l62 l62Var = s62Var.R;
                            if (l62Var != null) {
                                l62Var.f();
                            }
                            s62Var.o0(true);
                        }
                        s62Var.v1 = null;
                        textView.clearFocus();
                        s62Var.d.j(textView);
                        break;
                    }
                }
                break;
            case 22:
                gk8 gk8Var = (gk8) obj;
                int i2 = z89Var.f;
                if (i2 == 4 || i2 == 5) {
                    EditTextBoldCursor textView2 = ((jk8) z89Var.a).getTextView();
                    if (textView2.isFocused()) {
                        if (gk8Var.g0) {
                            tcb tcbVar = gk8Var.U;
                            if (tcbVar != null) {
                                tcbVar.f();
                            }
                            gk8Var.u0(true);
                        }
                        gk8Var.f0 = null;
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
        this.c = (byte) 27;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }

    public /* synthetic */ st(byte b, Context context, Object obj) {
        this.c = b;
        this.e = obj;
        this.d = context;
    }
}
