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
import java.util.Locale;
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
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class n82 extends bh9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public n82(Context context) {
        this.c = (byte) 27;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ti3 ti3Var = new ti3();
        ti3Var.a = fj6.M0(2131743586, null);
        ti3Var.b = fj6.M0(2131743578, null);
        ti3Var.c = (byte) 0;
        ti3Var.d = (byte) 0;
        ti3Var.e = true;
        ti3Var.f = false;
        ti3Var.g = (byte) 0;
        ti3Var.h = currentTimeMillis;
        ti3Var.i = false;
        ti3Var.j = false;
        ti3Var.k = 2;
        arrayList.add(ti3Var);
        ti3 ti3Var2 = new ti3();
        ti3Var2.a = fj6.M0(2131743585, null);
        ti3Var2.b = fj6.M0(2131743577, null);
        ti3Var2.c = (byte) 1;
        ti3Var2.d = (byte) 2;
        ti3Var2.e = false;
        ti3Var2.f = false;
        ti3Var2.g = (byte) 0;
        ti3Var2.h = currentTimeMillis - 3600;
        ti3Var2.i = false;
        ti3Var2.j = false;
        ti3Var2.k = -1;
        arrayList.add(ti3Var2);
        ti3 ti3Var3 = new ti3();
        ti3Var3.a = fj6.M0(2131743584, null);
        ti3Var3.b = fj6.M0(2131743576, null);
        ti3Var3.c = (byte) 2;
        ti3Var3.d = (byte) 3;
        ti3Var3.e = false;
        ti3Var3.f = true;
        ti3Var3.g = (byte) 0;
        ti3Var3.h = currentTimeMillis - 7200;
        ti3Var3.i = false;
        ti3Var3.j = true;
        ti3Var3.k = -1;
        arrayList.add(ti3Var3);
        ti3 ti3Var4 = new ti3();
        ti3Var4.a = fj6.M0(2131743583, null);
        ti3Var4.b = fj6.M0(2131743575, null);
        ti3Var4.c = (byte) 3;
        ti3Var4.d = (byte) 0;
        ti3Var4.e = false;
        ti3Var4.f = false;
        ti3Var4.g = (byte) 2;
        ti3Var4.h = currentTimeMillis - 10800;
        ti3Var4.i = false;
        ti3Var4.j = false;
        ti3Var4.k = -1;
        arrayList.add(ti3Var4);
        ti3 ti3Var5 = new ti3();
        ti3Var5.a = fj6.M0(2131743582, null);
        ti3Var5.b = fj6.M0(2131743574, null);
        ti3Var5.c = (byte) 4;
        ti3Var5.d = (byte) 0;
        ti3Var5.e = false;
        ti3Var5.f = false;
        ti3Var5.g = (byte) 1;
        ti3Var5.h = currentTimeMillis - 14400;
        ti3Var5.i = false;
        ti3Var5.j = false;
        ti3Var5.k = 2;
        arrayList.add(ti3Var5);
        ti3 ti3Var6 = new ti3();
        ti3Var6.a = fj6.M0(2131743581, null);
        ti3Var6.b = fj6.M0(2131743573, null);
        ti3Var6.c = (byte) 5;
        ti3Var6.d = (byte) 0;
        ti3Var6.e = false;
        ti3Var6.f = false;
        ti3Var6.g = (byte) 0;
        ti3Var6.h = currentTimeMillis - 18000;
        ti3Var6.i = false;
        ti3Var6.j = false;
        ti3Var6.k = -1;
        arrayList.add(ti3Var6);
        ti3 ti3Var7 = new ti3();
        ti3Var7.a = fj6.M0(2131743580, null);
        ti3Var7.b = fj6.M0(2131743572, null);
        ti3Var7.c = (byte) 6;
        ti3Var7.d = (byte) 0;
        ti3Var7.e = false;
        ti3Var7.f = false;
        ti3Var7.g = (byte) 0;
        ti3Var7.h = currentTimeMillis - 21600;
        ti3Var7.i = true;
        ti3Var7.j = false;
        ti3Var7.k = -1;
        arrayList.add(ti3Var7);
        ti3 ti3Var8 = new ti3();
        ti3Var8.a = fj6.M0(2131743579, null);
        ti3Var8.b = fj6.M0(2131743571, null);
        ti3Var8.c = (byte) 0;
        ti3Var8.d = (byte) 0;
        ti3Var8.e = false;
        ti3Var8.f = false;
        ti3Var8.g = (byte) 0;
        ti3Var8.h = currentTimeMillis - 25200;
        ti3Var8.i = true;
        ti3Var8.j = false;
        ti3Var8.k = -1;
        arrayList.add(ti3Var8);
    }

    private final void G(ci9 ci9Var, int i) {
        Activity activity = (Activity) this.d;
        xy0 xy0Var = (xy0) ci9Var.a;
        xl4 xl4Var = (xl4) this.e;
        ArrayList arrayList = xl4Var.u1;
        ArrayList arrayList2 = xl4Var.t1;
        if (i >= arrayList2.size()) {
            xy0Var.getImageView().setColorFilter((ColorFilter) null);
            Drawable drawable = activity.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
            ImageView imageView = xy0Var.getImageView();
            int i2 = yle.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ane.x(imageView, drawable, i2, null, mode);
            ane.x(xy0Var.getImageView(), drawable2, yle.e7, null, mode);
            wo2 wo2Var = new wo2(drawable, drawable2);
            ane.X(xy0Var.getTextView(), yle.k6, null);
            xy0Var.a(fj6.M0(2131751639, null), 0, wo2Var, false);
            return;
        }
        ane.s(xy0Var.getImageView(), yle.D5, null, PorterDuff.Mode.MULTIPLY);
        sj7 sj7Var = (sj7) arrayList2.get(i);
        ane.X(xy0Var.getTextView(), yle.d5, null);
        int i3 = sj7Var.g;
        int i4 = mk7.B5;
        int i5 = i3 & i4;
        boolean z = true;
        xy0Var.a(dc7.Q5(oz3.m(sj7Var.b, xy0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), sj7Var.c, xy0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new ks4(xl4Var.getContext(), i5 == 3 ? R.drawable.msg_openprofile : ((i3 & 64) == 0 || i5 != i4) ? i5 == 8 ? R.drawable.msg_channel : i5 == 4 ? R.drawable.msg_groups : i5 == 1 ? R.drawable.msg_contacts : i5 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, sj7Var.m), false);
        xy0Var.getTextView().setEmojiColor(yle.u0(yle.xi, xl4Var.K0));
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            if (!sj7Var.a(j5.a(xl4Var.a), ((Long) arrayList.get(i6)).longValue())) {
                z = false;
            }
        }
        xy0Var.setChecked(z);
    }

    private final void H(ci9 ci9Var, int i) {
        tj5 tj5Var = (tj5) this.e;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            nke nkeVar = (nke) view;
            if (i == tj5Var.n) {
                nkeVar.b(fj6.M0(2131751685, null), true);
                return;
            } else if (i == tj5Var.s) {
                nkeVar.b(fj6.M0(2131744981, null), false);
                return;
            } else {
                if (i == tj5Var.r) {
                    nkeVar.b(fj6.M0(2131745551, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                oie oieVar = (oie) view;
                o2c o2cVar = tj5Var.f;
                oieVar.a.setText(o2cVar != null ? o2cVar.link : "error");
                oieVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        fje fjeVar = (fje) view;
        if (i == tj5Var.w) {
            fjeVar.setText("");
            return;
        }
        if (i == tj5Var.h) {
            bxb O0 = tj5Var.getMessagesController().O0(Long.valueOf(tj5Var.d));
            if (!qe2.T(O0) || O0.megagroup) {
                fjeVar.setText(fj6.M0(2131748547, null));
            } else {
                fjeVar.setText(fj6.M0(2131752317, null));
            }
        }
    }

    private final void I(ci9 ci9Var, int i) {
        TLObject O0;
        String str;
        z26 z26Var = (z26) this.e;
        long G1 = dc7.G1((ukc) z26Var.r1.get(i));
        int i2 = z26Var.a;
        if (G1 > 0) {
            O0 = mk7.w1(i2).b2(Long.valueOf(G1));
            str = fj6.M0(2131742759, null);
        } else {
            O0 = mk7.w1(i2).O0(Long.valueOf(-G1));
            str = null;
        }
        int i3 = z26Var.u1;
        View view = ci9Var.a;
        if (i3 == 0) {
            ((qoa) view).c(G1, G1 == dc7.G1(z26Var.v1), null);
        } else {
            ((sj5) view).e(O0, null, str, i != b() - 1);
        }
    }

    private final void J(ci9 ci9Var, int i) {
        np6 np6Var = (np6) this.e;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            bm5 bm5Var = (bm5) view;
            if (i == 0) {
                bm5Var.setText(fj6.M0(2131754223, null));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                nke nkeVar = (nke) view;
                if (i == np6Var.r) {
                    ane.X(nkeVar.getTextView(), yle.j7, null);
                    nkeVar.b(fj6.M0(2131748347, null), false);
                    return;
                }
                return;
            }
            if (i2 == 4) {
                fje fjeVar = (fje) view;
                if (i == np6Var.s) {
                    fjeVar.setText(fj6.M0(2131748348, null));
                    return;
                }
                return;
            }
            return;
        }
        aje ajeVar = (aje) view;
        if (i == np6Var.c) {
            ajeVar.b(R.drawable.msg_contact_add, fj6.M0(2131754461, null), fj6.M0(2131754460, null), true);
            return;
        }
        if (i == np6Var.d) {
            ajeVar.b(R.drawable.msg_permissions, fj6.M0(2131745044, null), fj6.M0(2131745043, null), true);
            return;
        }
        if (i == np6Var.e) {
            ajeVar.b(R.drawable.msg_clearcache, fj6.M0(2131752021, null), fj6.M0(2131752017, null), true);
        } else if (i == np6Var.f) {
            ajeVar.b(R.drawable.msg_newphone, fj6.M0(2131752480, null), fj6.M0(2131752479, null), true);
        } else if (i == np6Var.h) {
            ajeVar.b(R.drawable.msg_help, fj6.M0(2131751706, null), fj6.M0(2131751705, null), false);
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
    private final void K(ci9 ci9Var, int i) {
        o2c o2cVar;
        int i2;
        k2d k2dVar;
        Context context = (Context) this.d;
        sr6 sr6Var = (sr6) this.e;
        ArrayList arrayList = sr6Var.m0;
        long j = sr6Var.f;
        long j2 = sr6Var.n;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        boolean z = true;
        if (i3 == 1) {
            bm5 bm5Var = (bm5) view;
            if (i == sr6Var.s) {
                if (sr6Var.s0 && j == t9f.h(sr6Var.getAccountInstance().a).n) {
                    bm5Var.setText(fj6.M0(2131746122, null));
                    return;
                } else if (j == t9f.h(sr6Var.getAccountInstance().a).n) {
                    bm5Var.setText(fj6.M0(2131752334, null));
                    return;
                } else {
                    bm5Var.setText(fj6.M0(2131746852, null));
                    return;
                }
            }
            if (i == sr6Var.P) {
                bm5Var.setText(fj6.M0(2131745541, null));
                return;
            } else if (i == sr6Var.T) {
                bm5Var.setText(fj6.M0(2131748516, null));
                return;
            } else {
                if (i == sr6Var.W) {
                    bm5Var.setText(fj6.M0(2131748517, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            jc6 jc6Var = (jc6) view;
            jc6Var.setCanEdit(j == t9f.h(sr6Var.getAccountInstance().a).n);
            if (sr6Var.s0 && j == t9f.h(sr6Var.getAccountInstance().a).n) {
                if (sr6Var.d != null) {
                    jc6Var.setLink("https://t.me/" + qe2.K(sr6Var.c, false));
                    jc6Var.e(0, null, false);
                    jc6Var.b(true);
                    return;
                }
                return;
            }
            jc6Var.b(!sr6Var.t0);
            o2c o2cVar2 = sr6Var.e;
            if (o2cVar2 != null) {
                jc6Var.setLink(o2cVar2.link);
                jc6Var.c(o2cVar2, j2);
                return;
            } else {
                jc6Var.setLink(null);
                jc6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            b43 b43Var = (b43) view;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = yle.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            ane.x(b43Var, drawable, i4, null, mode);
            ane.x(b43Var, drawable2, yle.e7, null, mode);
            wo2 wo2Var = new wo2(drawable, drawable2);
            String M0 = fj6.M0(2131751636, null);
            boolean z2 = !arrayList.isEmpty();
            b43Var.a.l(M0, false);
            b43Var.b.setImageDrawable(wo2Var);
            b43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = sr6Var.H;
            if (i < i5 || i >= sr6Var.I) {
                o2cVar = (o2c) sr6Var.n0.get(i - sr6Var.L);
            } else {
                o2cVar = (o2c) arrayList.get(i - i5);
            }
            rr6 rr6Var = (rr6) view;
            rr6Var.b(o2cVar, i - sr6Var.H);
            rr6Var.L = z;
            return;
        }
        switch (i3) {
            case 9:
                fje fjeVar = (fje) view;
                dxb P0 = sr6Var.getMessagesController().P0(j2);
                bxb O0 = sr6Var.getMessagesController().O0(Long.valueOf(j2));
                if (P0 == null || !P0.paid_media_allowed || !qe2.V(O0)) {
                    fjeVar.setText(fj6.M0(2131752315, null));
                    break;
                } else {
                    fjeVar.setText(fj6.M0(2131752314, null));
                    break;
                }
                break;
            case 10:
                fr6 fr6Var = (fr6) view;
                if (i != sr6Var.U) {
                    cxb cxbVar = (cxb) sr6Var.q0.get(i - sr6Var.Y);
                    k2d k2dVar2 = (k2d) sr6Var.o0.get(Long.valueOf(cxbVar.admin_id));
                    int i6 = cxbVar.invites_count;
                    if (i != sr6Var.Z - 1) {
                        i2 = i6;
                        k2dVar = k2dVar2;
                        if (k2dVar == null) {
                            fr6Var.c(k2dVar, jx2.m(0, k2dVar.first_name, k2dVar.last_name), fj6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        k2dVar = k2dVar2;
                    }
                } else {
                    k2dVar = sr6Var.getMessagesController().b2(Long.valueOf(j));
                    i2 = sr6Var.j0;
                }
                z = false;
                if (k2dVar == null) {
                }
                break;
            case 11:
                fje fjeVar2 = (fje) view;
                if (i == sr6Var.K) {
                    dxb P02 = sr6Var.getMessagesController().P0(j2);
                    bxb O02 = sr6Var.getMessagesController().O0(Long.valueOf(j2));
                    if (P02 == null || !P02.paid_media_allowed || !qe2.V(O02)) {
                        fjeVar2.setText(fj6.M0(2131752315, null));
                        break;
                    } else {
                        fjeVar2.setText(fj6.M0(2131752314, null));
                        break;
                    }
                }
                break;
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
    private final void L(ci9 ci9Var, int i) {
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
        int i31 = ci9Var.f;
        if (i31 == 0) {
            bm5 bm5Var = (bm5) ci9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                bm5Var.setText(fj6.M0(2131747441, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.I) {
                bm5Var.setText(fj6.M0(2131748861, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.O) {
                bm5Var.setText(fj6.M0(2131750808, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.Q) {
                bm5Var.setText(fj6.M0(2131747423, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.W) {
                bm5Var.setText(fj6.M0(2131745646, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.K) {
                bm5Var.setText(fj6.M0(2131742689, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.R) {
                bm5Var.setText(fj6.M0(2131753687, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    bm5Var.setText(fj6.M0(2131744859, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            tie tieVar = (tie) ci9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = mk7.w1(i2).c4;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                tieVar.f(fj6.M0(2131748857, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                tieVar.f(fj6.M0(2131748856, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                tieVar.f(fj6.M0(2131748858, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                tieVar.g(fj6.M0(2131748860, null), fj6.M0(2131748859, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                tieVar.f(fj6.M0(2131751713, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                tieVar.f(fj6.M0(2131746759, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.T) {
                tieVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                tieVar.g(fj6.M0(2131747408, "NotificationsService"), fj6.M0(2131747405, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.Q3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                tieVar.g(fj6.M0(2131747407, "NotificationsServiceConnection"), fj6.M0(2131747406, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.R3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                tieVar.f(fj6.M0(2131753685, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().V, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                tieVar.f(fj6.M0(2131753686, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().W, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                tieVar.f(fj6.M0(2131753684, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().X, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                tieVar.f(fj6.M0(2131748855, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.L) {
                tieVar.f(fj6.M0(2131743029, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                tieVar.f(fj6.M0(2131754255, "AllAccounts"), mk7.h1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            aje ajeVar = (aje) ci9Var.a;
            ajeVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                ajeVar.a(fj6.M0(2131745640, "ResetAllNotifications"), fj6.M0(2131743301, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    fje fjeVar = (fje) ci9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        fjeVar.setText(fj6.M0(2131744858, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            nke nkeVar = (nke) ci9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = mk7.w1(i30).c4;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.M) {
                String string = sharedPreferences2.getString("CallsRingtone", fj6.M0(2131751522, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = fj6.M0(2131747687, "NoSound");
                }
                nkeVar.c(fj6.M0(2131742651, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).a0, false);
                ((NotificationsSettingsActivity) this.e).a0 = false;
                return;
            }
            if (i != notificationsSettingsActivity4.L) {
                if (i == notificationsSettingsActivity4.U) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    nkeVar.c(fj6.M0(2131745804, "RepeatNotifications"), i32 == 0 ? fj6.M0(2131745803, "RepeatNotificationsNever") : i32 < 60 ? fj6.G(i32, "Minutes", new Object[0]) : fj6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).b0, false);
                    ((NotificationsSettingsActivity) this.e).b0 = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                nkeVar.c(fj6.M0(2131743029, "Vibrate"), fj6.M0(2131743028, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 1) {
                nkeVar.c(fj6.M0(2131743029, "Vibrate"), fj6.M0(2131744889, "Short"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 2) {
                nkeVar.c(fj6.M0(2131743029, "Vibrate"), fj6.M0(2131743027, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 3) {
                nkeVar.c(fj6.M0(2131743029, "Vibrate"), fj6.M0(2131748329, "Long"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 4) {
                nkeVar.c(fj6.M0(2131743029, "Vibrate"), fj6.M0(2131747353, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).Z, true);
            }
            ((NotificationsSettingsActivity) this.e).Z = false;
            return;
        }
        qy7 qy7Var = (qy7) ci9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = mk7.w1(i15).c4;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = fj6.M0(2131747410, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = fj6.M0(2131747464, null);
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
                        M0 = fj6.M0(2131747468, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = fj6.M0(2131747453, null);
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
                            sb.append(fj6.M0(2131747424, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(fj6.M0(2131747426, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = fj6.e1(i21);
                            sb.append(fj6.a0("NotificationsOffUntil", null, 2131747425, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(fj6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(fj6.M0(2131743676, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(fj6.M0(2131747426, "NotificationsOff"));
                        } else {
                            sb.append(fj6.M0(2131747424, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(fj6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(fj6.M0(2131747426, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(fj6.M0(2131747467, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(fj6.M0(2131747466, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                qy7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = fj6.M0(2131747439, null);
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
        qy7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.F(r7).X() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void M(ci9 ci9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = ci9Var.f;
        View view = ci9Var.a;
        boolean z = true;
        if (i9 == 0) {
            tie tieVar = (tie) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                tieVar.f(fj6.M0(2131743288, null), apa.B, false);
                return;
            }
            if (i == passcodeActivity.R) {
                tieVar.f(fj6.M0(2131745370, null), apa.y, false);
                return;
            }
            if (i != passcodeActivity.O) {
                if (i == passcodeActivity.N) {
                    String M0 = fj6.M0(2131742573, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    tieVar.f(M0, c.F(i3).Y(), false);
                    return;
                }
                return;
            }
            String M02 = fj6.M0(2131742574, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.F(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            tieVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            nke nkeVar = (nke) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                nkeVar.b(fj6.M0(2131752487, null), true);
                if (apa.q.isEmpty()) {
                    int i10 = yle.y6;
                    nkeVar.setTag(Integer.valueOf(i10));
                    ane.X(nkeVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = yle.A6;
                    nkeVar.setTag(Integer.valueOf(i11));
                    ane.X(nkeVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = apa.w;
                nkeVar.c(fj6.M0(2131753754, null), i12 == 0 ? fj6.a0("AutoLockDisabled", null, 2131753753, new Object[0]) : i12 < 3600 ? fj6.a0("AutoLockInTime", null, 2131753752, fj6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? fj6.a0("AutoLockInTime", null, 2131753752, fj6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : fj6.a0("AutoLockInTime", null, 2131753752, fj6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = yle.A6;
                nkeVar.setTag(Integer.valueOf(i13));
                ane.X(nkeVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                nkeVar.b(fj6.M0(2131751356, null), false);
                int i14 = yle.k7;
                nkeVar.setTag(Integer.valueOf(i14));
                ane.X(nkeVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    e98 e98Var = (e98) view;
                    e98Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    e98Var.a.d();
                    return;
                }
                return;
            }
            bm5 bm5Var = (bm5) view;
            bm5Var.setHeight(46);
            if (i == passcodeActivity.Q) {
                bm5Var.setText(fj6.M0(2131745372, null));
                return;
            } else {
                if (i == passcodeActivity.M) {
                    bm5Var.setText(fj6.M0(2131742486, null));
                    return;
                }
                return;
            }
        }
        fje fjeVar = (fje) view;
        if (i == passcodeActivity.K) {
            fjeVar.setText(fj6.M0(2131747187, null));
            fjeVar.setBackground(null);
            fjeVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.L) {
            fjeVar.setText(fj6.M0(2131753751, null));
            fjeVar.getTextView().setGravity(fj6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            fjeVar.setText(fj6.M0(2131742485, null));
            fjeVar.getTextView().setGravity(fj6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.S) {
            fjeVar.setText(fj6.M0(2131745371, null));
            fjeVar.getTextView().setGravity(fj6.a0 ? 5 : 3);
        }
    }

    private final void N(ci9 ci9Var, int i) {
        cj8 cj8Var = (cj8) this.e;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                mi8 mi8Var = (mi8) view;
                mi8Var.setTag(Integer.valueOf(i));
                if (i == cj8Var.H) {
                    mi8Var.a(cj8Var.R, fj6.M0(2131743527, null));
                    return;
                } else {
                    if (i == cj8Var.I) {
                        mi8Var.a(cj8Var.S, fj6.M0(2131743528, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ni8 ni8Var = (ni8) view;
        ni8Var.setTag(Integer.valueOf(i));
        if (i == cj8Var.b) {
            ni8Var.a(fj6.M0(2131751049, null), 0, cj8Var.K);
            return;
        }
        if (i == cj8Var.r) {
            ni8Var.a(fj6.M0(2131748944, null), -100, cj8Var.T);
            return;
        }
        if (i == cj8Var.d) {
            ni8Var.a(fj6.M0(2131751692, null), -100, cj8Var.M);
            return;
        }
        if (i == cj8Var.c) {
            ni8Var.a(fj6.M0(2131750780, null), -100, cj8Var.L);
            return;
        }
        if (i == cj8Var.f) {
            ni8Var.a(fj6.M0(2131742260, null), -100, cj8Var.N);
            return;
        }
        if (i == cj8Var.e) {
            ni8Var.a(fj6.M0(2131745476, null), -100, cj8Var.O);
            return;
        }
        if (i == cj8Var.w) {
            ni8Var.a(fj6.M0(2131742935, null), 0, cj8Var.V);
            return;
        }
        if (i == cj8Var.s) {
            ni8Var.a(fj6.M0(2131744988, null), -100, cj8Var.U);
            return;
        }
        if (i == cj8Var.x) {
            ni8Var.a(fj6.M0(2131749183, null), 0, cj8Var.W);
            return;
        }
        if (i == cj8Var.y) {
            ni8Var.a(fj6.M0(2131744890, null), 0, cj8Var.b0);
        } else if (i == cj8Var.h) {
            ni8Var.a(fj6.M0(2131750769, null), 0, cj8Var.P);
        } else if (i == cj8Var.n) {
            ni8Var.a(fj6.M0(2131744787, null), 0, cj8Var.Q);
        }
    }

    private final void O(ci9 ci9Var, int i) {
        boolean S0;
        kj8 kj8Var = (kj8) this.e;
        rv6 rv6Var = kj8Var.N;
        ArrayList arrayList = kj8Var.n;
        ArrayList arrayList2 = kj8Var.c;
        HashMap hashMap = kj8Var.b;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            ei8 ei8Var = (ei8) view;
            ei8Var.setItemSize(kj8Var.V);
            ei8Var.setUnderColor(yle.v0(null, kj8Var.y0, false));
            cg0 imageView = ei8Var.getImageView();
            ei8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (rv6Var != null) {
                bw6 bw6Var = (bw6) rv6Var.e.get(i);
                ei8Var.h(bw6Var, arrayList2.size() > 1, true, false, false);
                int i3 = bw6Var.C;
                ei8Var.e(kj8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                S0 = PhotoViewer.S0(bw6Var.I);
            } else {
                fw6 fw6Var = (fw6) kj8Var.f.get(i);
                ei8Var.i(fw6Var);
                ei8Var.getVideoInfoContainer().setVisibility(4);
                ei8Var.e(kj8Var.e ? arrayList2.indexOf(fw6Var.B) : -1, hashMap.containsKey(fw6Var.B), false);
                S0 = PhotoViewer.S0(fw6Var.g());
            }
            imageView.getImageReceiver().t0(!S0, true);
            ei8Var.getCheckBox().setVisibility((kj8Var.X != 0 || S0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = kj8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            bw6 bw6Var2 = (bw6) rv6Var.e.get(i);
            cpa cpaVar = (cpa) view;
            cpaVar.setPhotoEntry(bw6Var2);
            cpaVar.b(hashMap.containsKey(Integer.valueOf(bw6Var2.C)), false);
            cpaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            pie pieVar = (pie) view;
            if (i < arrayList.size()) {
                pieVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                pieVar.o(R.drawable.msg_clear_recent, fj6.M0(2131751990, null), false);
            }
        }
    }

    private final void P(ci9 ci9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        pj8 pj8Var = (pj8) ci9Var.a;
        int M = nm.M(85.0f);
        int M2 = i != 0 ? nm.M(6.0f) : 0;
        pj8Var.f = M;
        ki2 ki2Var = pj8Var.c;
        cg0 cg0Var = pj8Var.a;
        oj8 oj8Var = pj8Var.e;
        pj8Var.h = M2;
        ((FrameLayout.LayoutParams) pj8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) cg0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) oj8Var.getLayoutParams()).rightMargin = M2;
        cg0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof bw6)) {
            if (obj instanceof fw6) {
                fw6 fw6Var = (fw6) obj;
                pj8Var.setTag(fw6Var);
                pj8Var.setImage(fw6Var);
                oj8Var.setVisibility(4);
                ki2Var.a.f(-1, true, false);
                ki2Var.setVisibility(0);
                return;
            }
            return;
        }
        bw6 bw6Var = (bw6) obj;
        int i2 = bw6Var.C;
        pj8Var.setTag(bw6Var);
        oj8Var.setVisibility(4);
        String str = bw6Var.c;
        if (str != null) {
            cg0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (bw6Var.I != null) {
            cg0Var.s(bw6Var.J, bw6Var.K, true);
            if (!bw6Var.b || bw6Var.d()) {
                StringBuilder m = mob.m(i2, "thumb://", ":");
                m.append(bw6Var.I);
                cg0Var.p(m.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                oj8Var.setVisibility(0);
                pj8Var.d.setText(nm.h0(bw6Var.E, false, false));
                cg0Var.p("vthumb://" + i2 + ":" + bw6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            cg0Var.setImageResource(R.drawable.nophotos);
        }
        ki2Var.a.f(-1, true, false);
        ki2Var.setVisibility(0);
    }

    private final void Q(ci9 ci9Var, int i) {
        kw8 kw8Var = (kw8) ci9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = ((yv8) this.e).n;
        kw8Var.a((aw8) premiumPreviewFragment.d.get(i), i != b() - 1);
        kw8Var.c(premiumPreviewFragment.e == i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void R(ci9 ci9Var, int i) {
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
        int i31 = ci9Var.f;
        byte b = 16;
        String str7 = null;
        boolean z5 = false;
        if (i31 == 0) {
            boolean z6 = ci9Var.a.getTag() != null && ((Integer) ci9Var.a.getTag()).intValue() == i;
            ci9Var.a.setTag(Integer.valueOf(i));
            nke nkeVar = (nke) ci9Var.a;
            nkeVar.setBetterLayout(true);
            i2 = ((PrivacySettingsActivity) this.e).webSessionsRow;
            if (i == i2) {
                nkeVar.b(fj6.M0(2131742222, "WebSessionsTitle"), false);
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
                    nkeVar.c(fj6.M0(2131746323, "PrivacyPhone"), str7, false, true);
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
                        nkeVar.c(fj6.M0(2131746348, "PrivacyLastSeen"), str7, false, true);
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
                            nkeVar.c(fj6.M0(2131746350, null), I04, false, false);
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
                                nkeVar.c(fj6.M0(2131752539, "Calls"), str7, false, true);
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
                                    nkeVar.c(fj6.M0(2131746310, "PrivacyProfilePhoto"), str7, false, true);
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
                                        nkeVar.c(fj6.M0(2131746400, "PrivacyBio"), str7, false, true);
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
                                            nkeVar.c(fj6.M0(2131746337, null), I03, false, true);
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
                                                nkeVar.c(fj6.M0(2131746393, null), I02, false, true);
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
                                                    nkeVar.c(fj6.M0(2131746362, null), I0, false, true);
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
                                                        nkeVar.c(fj6.M0(2131746370, "PrivacyForwards"), str7, false, true);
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
                                                                M0 = !((PrivacySettingsActivity) this.e).getUserConfig().p() ? fj6.M0(2131747285, null) : PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 8);
                                                                z2 = false;
                                                            }
                                                            SpannableStringBuilder H0 = ((PrivacySettingsActivity) this.e).H0(fj6.M0(2131746291, null));
                                                            i19 = ((PrivacySettingsActivity) this.e).noncontactsRow;
                                                            nkeVar.c(H0, M0, false, i19 != -1);
                                                            ane.s(nkeVar.getValueImageView(), yle.g6, null, PorterDuff.Mode.MULTIPLY);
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
                                                                String M02 = fj6.M0(i32, null);
                                                                CharSequence H02 = (!((PrivacySettingsActivity) this.e).getMessagesController().r4.F2.f || ((PrivacySettingsActivity) this.e).getMessagesController().r4.c2.f) ? ((PrivacySettingsActivity) this.e).H0(fj6.M0(2131746343, null)) : fj6.M0(2131746343, null);
                                                                i18 = ((PrivacySettingsActivity) this.e).musicRow;
                                                                nkeVar.c(H02, M02, false, i18 != -1);
                                                            } else if (i == privacySettingsActivity11.K) {
                                                                nkeVar.b(fj6.M0(2131743652, "TelegramPassport"), true);
                                                            } else {
                                                                i14 = privacySettingsActivity11.deleteAccountRow;
                                                                PrivacySettingsActivity privacySettingsActivity12 = (PrivacySettingsActivity) this.e;
                                                                if (i == i14) {
                                                                    if (privacySettingsActivity12.getContactsController().K != 2) {
                                                                        z = true;
                                                                    } else {
                                                                        int i33 = ((PrivacySettingsActivity) this.e).getContactsController().L;
                                                                        str7 = i33 <= 182 ? fj6.G(i33 / 30, "Months", new Object[0]) : i33 == 365 ? fj6.G(12, "Months", new Object[0]) : i33 == 548 ? fj6.G(18, "Months", new Object[0]) : i33 == 730 ? fj6.G(24, "Months", new Object[0]) : i33 > 30 ? fj6.G((int) Math.round(i33 / 30.0d), "Months", new Object[0]) : fj6.G(i33, "Days", new Object[0]);
                                                                        z = false;
                                                                    }
                                                                    nkeVar.c(fj6.M0(2131751518, "DeleteAccountIfAwayFor3"), str7, ((PrivacySettingsActivity) this.e).U, false);
                                                                    ((PrivacySettingsActivity) this.e).U = false;
                                                                } else {
                                                                    i15 = privacySettingsActivity12.paymentsClearRow;
                                                                    if (i == i15) {
                                                                        nkeVar.b(fj6.M0(2131746330, "PrivacyPaymentsClear"), true);
                                                                    } else {
                                                                        PrivacySettingsActivity privacySettingsActivity13 = (PrivacySettingsActivity) this.e;
                                                                        if (i == privacySettingsActivity13.L) {
                                                                            nkeVar.b(fj6.M0(2131746395, null), true);
                                                                        } else {
                                                                            i16 = privacySettingsActivity13.secretMapRow;
                                                                            if (i == i16) {
                                                                                int i34 = apa.j0;
                                                                                nkeVar.c(fj6.M0(2131748295, "MapPreviewProvider"), i34 != 0 ? i34 != 1 ? i34 != 2 ? fj6.M0(2131748290, "MapPreviewProviderYandex") : fj6.M0(2131748293, "MapPreviewProviderNobody") : fj6.M0(2131748294, "MapPreviewProviderGoogle") : fj6.M0(2131748292, "MapPreviewProviderTelegram"), ((PrivacySettingsActivity) this.e).V, true);
                                                                                ((PrivacySettingsActivity) this.e).V = false;
                                                                            } else {
                                                                                i17 = ((PrivacySettingsActivity) this.e).contactsDeleteRow;
                                                                                if (i == i17) {
                                                                                    nkeVar.b(fj6.M0(2131743711, "SyncContactsDelete"), true);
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
            nkeVar.r = z5;
            nkeVar.H = b;
            if (z6) {
                nkeVar.I = true;
            } else {
                nkeVar.y = z5 ? 1.0f : 0.0f;
            }
            nkeVar.invalidate();
            return;
        }
        if (i31 == 1) {
            fje fjeVar = (fje) ci9Var.a;
            PrivacySettingsActivity privacySettingsActivity14 = (PrivacySettingsActivity) this.e;
            if (i == privacySettingsActivity14.I) {
                fjeVar.setText(fj6.M0(2131751520, "DeleteAccountHelp"));
                return;
            }
            if (i == privacySettingsActivity14.r) {
                fjeVar.setText(fj6.M0(2131749023, "GroupsAndChannelsHelp"));
                return;
            }
            if (i == privacySettingsActivity14.w) {
                fjeVar.setText(fj6.M0(2131745075, "SessionsSettingsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.R) {
                fjeVar.setText(fj6.M0(2131745212, "SecretWebPageInfo"));
                return;
            }
            if (i == privacySettingsActivity14.M) {
                fjeVar.setText(fj6.M0(2131746382, "PrivacyBotsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.h) {
                fjeVar.setText(fj6.M0(2131746349, null));
                return;
            } else if (i == privacySettingsActivity14.P) {
                fjeVar.setText(fj6.M0(2131743825, "SuggestContactsInfo"));
                return;
            } else {
                if (i == privacySettingsActivity14.y) {
                    fjeVar.setText(fj6.M0(2131754123, "ArchiveAndMuteInfo"));
                    return;
                }
                return;
            }
        }
        if (i31 == 2) {
            bm5 bm5Var = (bm5) ci9Var.a;
            PrivacySettingsActivity privacySettingsActivity15 = (PrivacySettingsActivity) this.e;
            if (i == privacySettingsActivity15.f) {
                bm5Var.setText(fj6.M0(2131746302, "PrivacyTitle"));
                return;
            }
            if (i == 0) {
                bm5Var.setText(fj6.M0(2131745205, "SecurityTitle"));
                return;
            }
            if (i == privacySettingsActivity15.H) {
                bm5Var.setText(fj6.M0(2131751441, "DeleteMyAccount"));
                return;
            }
            if (i == privacySettingsActivity15.Q) {
                bm5Var.setText(fj6.M0(2131745224, "SecretChat"));
                return;
            }
            if (i == privacySettingsActivity15.J) {
                bm5Var.setText(fj6.M0(2131746383, "PrivacyBots"));
                return;
            } else if (i == privacySettingsActivity15.O) {
                bm5Var.setText(fj6.M0(2131751703, "Contacts"));
                return;
            } else {
                if (i == privacySettingsActivity15.x) {
                    bm5Var.setText(fj6.M0(2131747886, "NewChatsFromNonContacts"));
                    return;
                }
                return;
            }
        }
        if (i31 == 3) {
            tie tieVar = (tie) ci9Var.a;
            i20 = ((PrivacySettingsActivity) this.e).secretWebpageRow;
            if (i == i20) {
                tieVar.f(fj6.M0(2131745213, "SecretWebPage"), ((PrivacySettingsActivity) this.e).getMessagesController().E2 == 1, false);
                return;
            }
            i21 = ((PrivacySettingsActivity) this.e).contactsSyncRow;
            if (i == i21) {
                tieVar.f(fj6.M0(2131743713, "SyncContacts"), ((PrivacySettingsActivity) this.e).X, true);
                return;
            }
            i22 = ((PrivacySettingsActivity) this.e).contactsSuggestRow;
            if (i == i22) {
                tieVar.f(fj6.M0(2131743827, "SuggestContacts"), ((PrivacySettingsActivity) this.e).Z, false);
                return;
            }
            i23 = ((PrivacySettingsActivity) this.e).newChatsRow;
            if (i == i23) {
                tieVar.f(fj6.M0(2131754124, "ArchiveAndMute"), ((PrivacySettingsActivity) this.e).a0, false);
                return;
            }
            return;
        }
        if (i31 == 5) {
            View view = ci9Var.a;
            pie pieVar = (pie) view;
            boolean z7 = view.getTag() != null && ((Integer) ci9Var.a.getTag()).intValue() == i;
            ci9Var.a.setTag(Integer.valueOf(i));
            pieVar.setPrioritizeTitleOverValue(false);
            i24 = ((PrivacySettingsActivity) this.e).autoDeleteMesages;
            PrivacySettingsActivity privacySettingsActivity16 = (PrivacySettingsActivity) this.e;
            if (i == i24) {
                int i35 = privacySettingsActivity16.getUserConfig().t0;
                if (i35 == -1) {
                    c0 = null;
                    z5 = true;
                } else {
                    c0 = i35 > 0 ? fj6.c0(i35 * 60) : fj6.M0(2131746971, "PasswordOff");
                }
                pieVar.u(fj6.M0(2131753804, "AutoDeleteMessages"), c0, true, R.drawable.msg2_autodelete, true);
            } else {
                String str8 = "";
                if (i == privacySettingsActivity16.s) {
                    if (privacySettingsActivity16.e0.q0() != 0) {
                        str6 = String.format(fj6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).e0.q0()));
                    } else if (((PrivacySettingsActivity) this.e).getMessagesController().a == 0) {
                        z5 = true;
                        str6 = str8;
                    } else {
                        str6 = String.format(fj6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).getMessagesController().a));
                    }
                    ((PrivacySettingsActivity) this.e).getMessagesController().a = ((PrivacySettingsActivity) this.e).e0.q0();
                    pieVar.u(fj6.M0(2131745074, null), str6, true, R.drawable.msg2_devices, false);
                } else {
                    i25 = privacySettingsActivity16.emailLoginRow;
                    PrivacySettingsActivity privacySettingsActivity17 = (PrivacySettingsActivity) this.e;
                    if (i == i25) {
                        j6d j6dVar = privacySettingsActivity17.d;
                        if (j6dVar == null) {
                            z4 = true;
                            str5 = str8;
                        } else {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(j6dVar.login_email_pattern);
                            int indexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.indexOf(42);
                            int lastIndexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.lastIndexOf(42);
                            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                oke okeVar = new oke();
                                okeVar.a |= 256;
                                okeVar.b = indexOf;
                                int i36 = lastIndexOf + 1;
                                okeVar.c = i36;
                                valueOf.setSpan(new pke(okeVar, 0), indexOf, i36, 0);
                            }
                            z4 = false;
                            str5 = valueOf;
                        }
                        pieVar.setPrioritizeTitleOverValue(true);
                        String M03 = fj6.M0(2131751125, null);
                        pieVar.y = pieVar.getDefaultImageLeft();
                        pieVar.s = pieVar.c(false);
                        bwa bwaVar = pieVar.a;
                        bwaVar.l(M03, false);
                        bwaVar.i(null);
                        bwa bwaVar2 = pieVar.d;
                        bwaVar2.setVisibility(0);
                        bwaVar2.l(str5, false);
                        pieVar.c.setVisibility(8);
                        pieVar.h.setVisibility(8);
                        lc9 lc9Var = pieVar.e;
                        lc9Var.setVisibility(0);
                        lc9Var.setTranslationX(0.0f);
                        lc9Var.setTranslationY(0.0f);
                        lc9Var.setPadding(0, nm.M(7.0f), 0, 0);
                        lc9Var.setImageResource(R.drawable.msg2_email);
                        pieVar.r = true;
                        pieVar.setWillNotDraw(false);
                        Switch r1 = pieVar.f;
                        if (r1 != null) {
                            r1.setVisibility(8);
                        }
                        an anVar = pieVar.P;
                        if (anVar != null) {
                            anVar.g(null, false);
                        }
                        z5 = z4;
                    } else {
                        i26 = privacySettingsActivity17.passwordRow;
                        PrivacySettingsActivity privacySettingsActivity18 = (PrivacySettingsActivity) this.e;
                        if (i == i26) {
                            j6d j6dVar2 = privacySettingsActivity18.d;
                            int i37 = R.drawable.menu_2sv;
                            if (j6dVar2 == null) {
                                i30 = R.drawable.menu_2sv;
                                z5 = true;
                                str4 = str8;
                            } else {
                                if (j6dVar2.has_password) {
                                    String M04 = fj6.M0(2131746970, null);
                                    i37 = R.drawable.menu_2sv_on;
                                    str3 = M04;
                                } else {
                                    str3 = fj6.M0(2131746971, null);
                                }
                                i30 = i37;
                                str4 = str3;
                            }
                            pieVar.u(fj6.M0(2131743353, null), str4, true, i30, true);
                        } else {
                            i27 = privacySettingsActivity18.passkeysRow;
                            PrivacySettingsActivity privacySettingsActivity19 = (PrivacySettingsActivity) this.e;
                            if (i == i27) {
                                ArrayList arrayList = privacySettingsActivity19.e;
                                if (arrayList == null) {
                                    z5 = true;
                                    str2 = str8;
                                } else if (arrayList.size() == 1 && pieVar.c.getPaint().measureText(((mkc) ((PrivacySettingsActivity) this.e).e.get(0)).name) < nm.q.x / 3.0f) {
                                    str2 = ((mkc) ((PrivacySettingsActivity) this.e).e.get(0)).name;
                                } else if (((PrivacySettingsActivity) this.e).e.size() > 0) {
                                    str2 = ((PrivacySettingsActivity) this.e).e.size() + "";
                                } else {
                                    str2 = fj6.M0(2131746971, null);
                                }
                                pieVar.u(fj6.M0(2131747183, null), str2, true, R.drawable.msg2_permissions, true);
                            } else {
                                i28 = privacySettingsActivity19.passcodeRow;
                                if (i == i28) {
                                    pieVar.u(fj6.M0(2131747189, null), apa.q.length() != 0 ? fj6.M0(2131746970, null) : fj6.M0(2131746971, null), true, R.drawable.msg2_secret, true);
                                } else {
                                    i29 = ((PrivacySettingsActivity) this.e).blockedRow;
                                    if (i == i29) {
                                        int i38 = ((PrivacySettingsActivity) this.e).getMessagesController().D0;
                                        if (i38 == 0) {
                                            str = fj6.M0(2131753636, "BlockedEmpty");
                                        } else if (i38 > 0) {
                                            str = String.format(fj6.D0().y, "%d", Integer.valueOf(i38));
                                        } else {
                                            z5 = true;
                                            str = str8;
                                        }
                                        pieVar.u(fj6.M0(2131753635, "BlockedUsers"), str, true, R.drawable.msg2_block2, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            pieVar.h(16, z5, z7);
        }
    }

    private final void S(ci9 ci9Var, int i) {
        String M0;
        xx8 xx8Var = (xx8) this.e;
        boolean z = xx8Var.H;
        int i2 = ci9Var.f;
        View view = ci9Var.a;
        if (i2 == 0) {
            fr6 fr6Var = (fr6) view;
            if (!z) {
                throw null;
            }
            long keyAt = xx8Var.getMessagesController().C0.keyAt(i - xx8Var.r);
            fr6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                bxb O0 = xx8Var.getMessagesController().O0(Long.valueOf(-keyAt));
                if (O0 != null) {
                    int i3 = O0.participants_count;
                    fr6Var.c(O0, null, i3 != 0 ? fj6.G(i3, "Members", new Object[0]) : O0.has_geo ? fj6.M0(2131748248, null) : !qe2.t0(O0) ? fj6.M0(2131748247, null) : fj6.M0(2131748244, null), i != xx8Var.s - 1);
                    return;
                }
                return;
            }
            k2d b2 = xx8Var.getMessagesController().b2(Long.valueOf(keyAt));
            if (b2 != null) {
                if (b2.bot) {
                    M0 = fj6.M0(2131753111, null).substring(0, 1).toUpperCase() + fj6.M0(2131753111, null).substring(1);
                } else {
                    String str = b2.phone;
                    M0 = (str == null || str.length() == 0) ? fj6.M0(2131747364, null) : mob.l(new StringBuilder("+"), b2.phone, kh8.g());
                }
                fr6Var.c(b2, null, M0, i != xx8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            fje fjeVar = (fje) view;
            if (i != xx8Var.h) {
                if (i == xx8Var.w) {
                    fjeVar.setFixedSize(12);
                    fjeVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                fjeVar.setFixedSize(0);
                fjeVar.setText(fj6.M0(2131753631, null));
                return;
            } else {
                fjeVar.setFixedSize(8);
                fjeVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            br6 br6Var = (br6) view;
            br6Var.a(yle.p6, yle.o6);
            if (z) {
                br6Var.b(R.drawable.msg_contact_add, 5, fj6.M0(2131753646, null), false);
                return;
            } else {
                fj6.M0(2131746401, null);
                throw null;
            }
        }
        if (i2 == 3) {
            bm5 bm5Var = (bm5) view;
            if (i == xx8Var.n) {
                if (z) {
                    bm5Var.setText(fj6.G(xx8Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                } else {
                    bm5Var.setText(fj6.M0(2131746373, null));
                }
            }
        }
    }

    private final void T(ci9 ci9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i4 = ci9Var.f;
        View view = ci9Var.a;
        switch (i4) {
            case 1:
                nke nkeVar = (nke) view;
                ane.X(nkeVar.getTextView(), yle.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    nkeVar.b(fj6.M0(2131754384, null), proxyListActivity.H != -1);
                    break;
                } else if (i == proxyListActivity.H) {
                    ane.X(nkeVar.getTextView(), yle.j7, null);
                    nkeVar.b(fj6.M0(2131751503, null), false);
                    break;
                }
                break;
            case 2:
                bm5 bm5Var = (bm5) view;
                if (i == proxyListActivity.h) {
                    bm5Var.setText(fj6.M0(2131746136, null));
                    break;
                }
                break;
            case 3:
                tie tieVar = (tie) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    tieVar.f(fj6.M0(2131743198, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    tieVar.f(fj6.M0(2131743200, null), apa.W0, true);
                    break;
                }
                break;
            case 4:
                fje fjeVar = (fje) view;
                if (i == proxyListActivity.y) {
                    fjeVar.setText(fj6.M0(2131746134, null));
                    break;
                }
                break;
            case 5:
                p79 p79Var = (p79) view;
                zoa zoaVar = (zoa) arrayList2.get(i - proxyListActivity.n);
                p79Var.setProxy(zoaVar);
                p79Var.setChecked(apa.x1 == zoaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                p79Var.h = contains;
                p79Var.f.a(contains, false);
                p79Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    xwa xwaVar = (xwa) view;
                    ArrayList arrayList3 = new ArrayList(q79.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = fj6.a0(null, null, 2131746133, arrayList3.get(i5));
                    }
                    xwaVar.setCallback(new s98((byte) 18));
                    xwaVar.b(apa.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void U(ci9 ci9Var, int i) {
        int i2;
        int i3;
        re9 re9Var = (re9) this.e;
        if (d(i) != 1) {
            return;
        }
        zc0 zc0Var = (zc0) ci9Var.a;
        lsb lsbVar = (lsb) re9Var.getMediaDataController().h.get(i - re9Var.d);
        String str = lsbVar.reaction;
        i2 = ((e) re9Var).currentAccount;
        boolean contains = str.contains(zz6.e0(i2).T());
        i3 = ((e) re9Var).currentAccount;
        zc0Var.a(lsbVar, contains, i3);
    }

    private final void V(ci9 ci9Var, int i) {
        int i2;
        int i3 = ci9Var.f;
        if (i3 == 0) {
            pie pieVar = (pie) ci9Var.a;
            i2 = ((SessionsActivity) this.e).terminateAllSessionsRow;
            if (i != i2) {
                if (i == ((SessionsActivity) this.e).T) {
                    int i4 = yle.k6;
                    pieVar.g(i4, i4);
                    pieVar.setTag(Integer.valueOf(i4));
                    pieVar.o(R.drawable.msg_qrcode, fj6.M0(2131753848, null), !((SessionsActivity) this.e).d.isEmpty());
                    return;
                }
                return;
            }
            int i5 = yle.j7;
            pieVar.g(i5, i5);
            pieVar.setTag(Integer.valueOf(i5));
            if (((SessionsActivity) this.e).w) {
                pieVar.o(R.drawable.msg_block2, fj6.M0(2131743622, null), false);
                return;
            } else {
                pieVar.o(R.drawable.msg_block2, fj6.M0(2131743623, null), false);
                return;
            }
        }
        if (i3 == 1) {
            fje fjeVar = (fje) ci9Var.a;
            fjeVar.setFixedSize(0);
            SessionsActivity sessionsActivity = (SessionsActivity) this.e;
            if (i == sessionsActivity.H) {
                if (sessionsActivity.w) {
                    fjeVar.setText(fj6.M0(2131751996, null));
                    return;
                } else {
                    fjeVar.setText(fj6.M0(2131751997, null));
                    return;
                }
            }
            if (i == sessionsActivity.R) {
                if (sessionsActivity.w) {
                    fjeVar.setText(fj6.M0(2131743618, null));
                    return;
                } else if (sessionsActivity.d.isEmpty()) {
                    fjeVar.setText("");
                    return;
                } else {
                    fjeVar.setText(fj6.M0(2131745077, null));
                    return;
                }
            }
            if (i == sessionsActivity.L) {
                fjeVar.setText(fj6.M0(2131748344, null));
                return;
            } else {
                if (i == sessionsActivity.U || i == sessionsActivity.X || i == sessionsActivity.S) {
                    fjeVar.setText("");
                    fjeVar.setFixedSize(12);
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            bm5 bm5Var = (bm5) ci9Var.a;
            SessionsActivity sessionsActivity2 = (SessionsActivity) this.e;
            if (i == sessionsActivity2.x) {
                bm5Var.setText(fj6.M0(2131751616, null));
                return;
            }
            if (i == sessionsActivity2.M) {
                if (sessionsActivity2.w) {
                    bm5Var.setText(fj6.M0(2131747295, null));
                    return;
                } else {
                    bm5Var.setText(fj6.M0(2131747298, null));
                    return;
                }
            }
            if (i == sessionsActivity2.I) {
                bm5Var.setText(fj6.M0(2131748345, null));
                return;
            } else {
                if (i == sessionsActivity2.W) {
                    bm5Var.setText(fj6.M0(2131743621, null));
                    return;
                }
                return;
            }
        }
        if (i3 != 5) {
            View view = ci9Var.a;
            if (i3 == 6) {
                nke nkeVar = (nke) view;
                int i6 = ((SessionsActivity) this.e).s;
                nkeVar.c(fj6.M0(2131748914, null), (i6 <= 30 || i6 > 183) ? i6 == 365 ? fj6.G(i6 / 365, "Years", new Object[0]) : fj6.G(i6 / 7, "Weeks", new Object[0]) : fj6.G(i6 / 30, "Months", new Object[0]), true, false);
                return;
            }
            gja gjaVar = (gja) view;
            SessionsActivity sessionsActivity3 = (SessionsActivity) this.e;
            if (i != sessionsActivity3.y) {
                int i7 = sessionsActivity3.N;
                if (i >= i7 && i < sessionsActivity3.O) {
                    gjaVar.c((TLObject) sessionsActivity3.d.get(i - i7), i != ((SessionsActivity) this.e).O - 1);
                    return;
                }
                int i8 = sessionsActivity3.P;
                if (i < i8 || i >= sessionsActivity3.Q) {
                    int i9 = sessionsActivity3.J;
                    if (i < i9 || i >= sessionsActivity3.K) {
                        return;
                    }
                    gjaVar.c((TLObject) sessionsActivity3.e.get(i - i9), i != ((SessionsActivity) this.e).K - 1);
                    return;
                }
                int i10 = i - i8;
                ArrayList arrayList = sessionsActivity3.f;
                if (arrayList == null || i10 < 0 || i10 >= arrayList.size()) {
                    return;
                }
                xzb xzbVar = (xzb) ((SessionsActivity) this.e).f.get(i10);
                SessionsActivity sessionsActivity4 = (SessionsActivity) this.e;
                if (i != sessionsActivity4.Q - 1 && i != sessionsActivity4.O - 1) {
                    r1 = true;
                }
                gjaVar.c(xzbVar, r1);
                return;
            }
            isb isbVar = sessionsActivity3.h;
            if (isbVar == null) {
                isbVar = new isb();
                isbVar.flags = 1;
                isbVar.current = true;
                isbVar.platform = "Android";
                isbVar.device_model = Build.MANUFACTURER + " " + Build.MODEL;
                StringBuilder sb = new StringBuilder("SDK ");
                sb.append(Build.VERSION.SDK_INT);
                isbVar.system_version = sb.toString();
                isbVar.app_name = "Telegram Android";
                isbVar.app_version = "";
                try {
                    PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                    isbVar.app_version = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                    boolean z = z21.a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(isbVar.app_version);
                    sb2.append(" beta");
                    isbVar.app_version = sb2.toString();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                isbVar.country = "";
                isbVar.region = "";
                isbVar.ip = "";
            }
            gjaVar.c(isbVar, (((SessionsActivity) this.e).d.isEmpty() && ((SessionsActivity) this.e).e.isEmpty() && ((SessionsActivity) this.e).T == -1) ? false : true);
        }
    }

    private final void W(ci9 ci9Var, int i) {
        TextView textView;
        kta ktaVar = (kta) this.e;
        int i2 = ci9Var.f;
        if (i2 == 0) {
            ((hta) ci9Var.a).setDialog(kta.z0(i - 1));
        } else {
            if (i2 != 1 || (textView = ktaVar.n1) == null) {
                return;
            }
            textView.setText(fj6.a0("SharingLiveLocationTitle", null, 2131744915, fj6.G(zk6.g(), "Chats", new Object[0])));
        }
    }

    private final void X(ci9 ci9Var, int i) {
        pt ptVar = (pt) ci9Var.a;
        ArrayList arrayList = ((neb) this.e).c;
        ptVar.b((juc) arrayList.get(i), i != arrayList.size() - 1);
    }

    private final void Y(ci9 ci9Var, int i) {
        lpb lpbVar = (lpb) ci9Var.a;
        mpb mpbVar = (mpb) this.d;
        ArrayList arrayList = mpbVar.x;
        String str = arrayList == null ? null : ((vz6) arrayList.get(i)).a;
        int direction = mpbVar.getDirection();
        int i2 = lpb.h;
        lpbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            lpbVar.setImageDrawable(oz3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = lpbVar.b;
                if (!(drawable instanceof cn) || ((cn) drawable).h() != parseLong) {
                    lpbVar.setImageDrawable(cn.m(t9f.w0, parseLong, null, lpbVar.f.d()));
                }
            } catch (Exception unused) {
                lpbVar.setImageDrawable(null);
            }
        }
        if (lpbVar.d != direction) {
            lpbVar.d = direction;
            lpbVar.requestLayout();
        }
    }

    private final void Z(ci9 ci9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (ci9Var.f == 0) {
            yi3 yi3Var = (yi3) ci9Var.a;
            yi3Var.w2 = i != arrayList.size() - 1;
            yi3Var.setDialog((ti3) arrayList.get(i));
        }
    }

    private final ci9 a0(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        SessionsActivity sessionsActivity = (SessionsActivity) this.e;
        Context context = (Context) this.d;
        if (i == 0) {
            frameLayout = new pie(context);
        } else if (i == 1) {
            frameLayout = new fje(context);
        } else if (i == 2) {
            frameLayout = new bm5(context);
        } else if (i == 5) {
            frameLayout = new zka(sessionsActivity, context);
        } else if (i != 6) {
            boolean z = sessionsActivity.w;
            gja gjaVar = new gja(context);
            gjaVar.s = new sn(gjaVar);
            gjaVar.x = t9f.w0;
            LinearLayout linearLayout = new LinearLayout(context);
            gjaVar.w = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setWeightSum(1.0f);
            gjaVar.a = z;
            int i2 = 21;
            if (z) {
                boolean z2 = fj6.a0;
                gjaVar.addView(linearLayout, euh.d(-1, 30.0f, (z2 ? 5 : 3) | 48, z2 ? 15 : 49, 11.0f, z2 ? 49 : 15, 0.0f));
                sd0 sd0Var = new sd0((ule) null);
                gjaVar.n = sd0Var;
                sd0Var.s(nm.M(10.0f));
                cg0 cg0Var = new cg0(context);
                gjaVar.h = cg0Var;
                cg0Var.setRoundRadius(nm.M(10.0f));
                boolean z3 = fj6.a0;
                gjaVar.addView(cg0Var, euh.d(20, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 21, 13.0f, z3 ? 21 : 0, 0.0f));
            } else {
                cg0 cg0Var2 = new cg0(context);
                gjaVar.f = cg0Var2;
                cg0Var2.setRoundRadius(nm.M(10.0f));
                boolean z4 = fj6.a0;
                gjaVar.addView(cg0Var2, euh.d(42, 42.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 16, 9.0f, z4 ? 16 : 0, 0.0f));
                gjaVar.n = new sd0((ule) null);
                cg0 cg0Var3 = new cg0(context);
                gjaVar.h = cg0Var3;
                cg0Var3.setRoundRadius(nm.M(10.0f));
                boolean z5 = fj6.a0;
                gjaVar.addView(cg0Var3, euh.d(42, 42.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 16, 9.0f, z5 ? 16 : 0, 0.0f));
                boolean z6 = fj6.a0;
                gjaVar.addView(linearLayout, euh.d(-1, 30.0f, (z6 ? 5 : 3) | 48, z6 ? 15 : 72, 6.333f, z6 ? 72 : 15, 0.0f));
            }
            TextView textView = new TextView(context);
            gjaVar.b = textView;
            int i3 = yle.A6;
            ane.X(textView, i3, null);
            textView.setTextSize(1, !z ? 15.0f : 16.0f);
            textView.setLines(1);
            textView.setTypeface(nm.o());
            textView.setMaxLines(1);
            textView.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView.setEllipsize(truncateAt);
            textView.setGravity((fj6.a0 ? 5 : 3) | 48);
            TextView textView2 = new TextView(context);
            gjaVar.c = textView2;
            textView2.setTextSize(1, !z ? 12.0f : 13.0f);
            textView2.setGravity((fj6.a0 ? 3 : 5) | 48);
            if (fj6.a0) {
                linearLayout.addView(textView2, euh.t(-2, -1, 51, 0, 2, 0, 0));
                linearLayout.addView(textView, euh.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
            } else {
                linearLayout.addView(textView, euh.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                linearLayout.addView(textView2, euh.t(-2, -1, 53, 0, 2, 0, 0));
            }
            if (!fj6.a0) {
                i2 = z ? 21 : 72;
                r7 = 21;
            } else if (z) {
                r7 = 21;
            }
            TextView textView3 = new TextView(context);
            gjaVar.d = textView3;
            ane.X(textView3, i3, null);
            nu8.x(textView3, 1, !z ? 13.0f : 14.0f, 1, 1);
            textView3.setSingleLine(true);
            textView3.setEllipsize(truncateAt);
            textView3.setGravity((fj6.a0 ? 5 : 3) | 48);
            float f = i2;
            float f2 = r7;
            gjaVar.addView(textView3, euh.d(-1, -2.0f, (fj6.a0 ? 5 : 3) | 48, f, !z ? 28.0f : 36.0f, f2, 0.0f));
            TextView textView4 = new TextView(context);
            gjaVar.e = textView4;
            ane.X(textView4, yle.u6, null);
            nu8.x(textView4, 1, z ? 14.0f : 13.0f, 1, 1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((fj6.a0 ? 5 : 3) | 48);
            gjaVar.addView(textView4, euh.d(-1, -2.0f, (fj6.a0 ? 5 : 3) | 48, f, !z ? 46.0f : 59.0f, f2, 0.0f));
            frameLayout = gjaVar;
        } else {
            frameLayout = new nke(context);
        }
        return new mg9(frameLayout);
    }

    @Override // gh9
    public final void A(ci9 ci9Var) {
        switch (this.c) {
            case 1:
                View view = ci9Var.a;
                if (view instanceof fr6) {
                    ((fr6) view).a();
                    break;
                }
                break;
            case 11:
                View view2 = ci9Var.a;
                if (view2 instanceof fr6) {
                    ((fr6) view2).a();
                    break;
                }
                break;
        }
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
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
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = ci9Var.b();
                p82 p82Var = (p82) obj;
                if (b2 == p82Var.J0 || b2 == p82Var.V0 || b2 == p82Var.Q0 || b2 == p82Var.U0 || b2 == p82Var.R0 || b2 == p82Var.W0 || b2 == p82Var.S0 || b2 == p82Var.T0 || b2 == p82Var.X0 || b2 == p82Var.Y0 || b2 == p82Var.c1.b || b2 == p82Var.b1.b || b2 == p82Var.a1) {
                    break;
                }
                break;
            case 1:
                int i46 = ci9Var.f;
                if (i46 == 0 || i46 == 2) {
                    break;
                }
            case 2:
                break;
            case 3:
                int b3 = ci9Var.b();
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
            case 4:
                int b4 = ci9Var.b();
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
            case 5:
            case 6:
                break;
            case 7:
                if (nu8.G(3)[ci9Var.f] == 1) {
                    break;
                }
                break;
            case 8:
                int b5 = ci9Var.b();
                tj5 tj5Var = (tj5) obj;
                if (b5 == tj5Var.r || b5 == tj5Var.n || b5 == tj5Var.s || b5 == 0) {
                    break;
                }
                break;
            case 9:
                break;
            case 10:
                int b6 = ci9Var.b();
                np6 np6Var = (np6) obj;
                if (b6 == np6Var.c || b6 == np6Var.d || b6 == np6Var.e || b6 == np6Var.f || b6 == np6Var.h || b6 == np6Var.r) {
                    break;
                }
                break;
            case 11:
                int b7 = ci9Var.b();
                sr6 sr6Var = (sr6) obj;
                if (sr6Var.U == b7 || sr6Var.y == b7 || ((b7 >= sr6Var.H && b7 < sr6Var.I) || ((b7 >= sr6Var.L && b7 < sr6Var.M) || b7 == sr6Var.R || (b7 >= sr6Var.Y && b7 < sr6Var.Z)))) {
                    break;
                }
                break;
            case 12:
                int b8 = ci9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b8 != notificationsSettingsActivity.y && b8 != notificationsSettingsActivity.H && b8 != notificationsSettingsActivity.I && b8 != notificationsSettingsActivity.O && b8 != notificationsSettingsActivity.Q && b8 != notificationsSettingsActivity.W && b8 != notificationsSettingsActivity.R && b8 != notificationsSettingsActivity.P && b8 != notificationsSettingsActivity.V && b8 != notificationsSettingsActivity.J && b8 != notificationsSettingsActivity.K && b8 != notificationsSettingsActivity.S && b8 != notificationsSettingsActivity.r && b8 != notificationsSettingsActivity.s && b8 != notificationsSettingsActivity.X && b8 != notificationsSettingsActivity.N) {
                    break;
                }
                break;
            case 13:
                int b9 = ci9Var.b();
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
            case 14:
                break;
            case 15:
                break;
            case 16:
                kj8 kj8Var = (kj8) obj;
                if (kj8Var.N == null) {
                    if (TextUtils.isEmpty(kj8Var.w)) {
                        if (ci9Var.f != 3) {
                        }
                    } else if (ci9Var.b() >= kj8Var.f.size()) {
                    }
                }
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                int b10 = ci9Var.b();
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj;
                i16 = privacySettingsActivity.passcodeRow;
                if (b10 != i16) {
                    i17 = privacySettingsActivity.passwordRow;
                    if (b10 != i17) {
                        i18 = privacySettingsActivity.passkeysRow;
                        if (b10 != i18) {
                            i19 = privacySettingsActivity.blockedRow;
                            if (b10 != i19 && b10 != privacySettingsActivity.s) {
                                i20 = privacySettingsActivity.secretWebpageRow;
                                if (b10 != i20) {
                                    i21 = privacySettingsActivity.webSessionsRow;
                                    if (b10 != i21 && (b10 != privacySettingsActivity.n || privacySettingsActivity.getContactsController().t(1))) {
                                        i22 = privacySettingsActivity.lastSeenRow;
                                        if (b10 != i22 || privacySettingsActivity.getContactsController().t(0)) {
                                            i23 = privacySettingsActivity.callsRow;
                                            if (b10 != i23 || privacySettingsActivity.getContactsController().t(2)) {
                                                i24 = privacySettingsActivity.profilePhotoRow;
                                                if (b10 != i24 || privacySettingsActivity.getContactsController().t(4)) {
                                                    i25 = privacySettingsActivity.bioRow;
                                                    if (b10 != i25 || privacySettingsActivity.getContactsController().t(9)) {
                                                        i26 = privacySettingsActivity.musicRow;
                                                        if (b10 != i26 || privacySettingsActivity.getContactsController().t(14)) {
                                                            i27 = privacySettingsActivity.birthdayRow;
                                                            if (b10 != i27 || privacySettingsActivity.getContactsController().t(11)) {
                                                                i28 = privacySettingsActivity.giftsRow;
                                                                if (b10 != i28 || privacySettingsActivity.getContactsController().t(12)) {
                                                                    i29 = privacySettingsActivity.forwardsRow;
                                                                    if (b10 != i29 || privacySettingsActivity.getContactsController().t(5)) {
                                                                        i30 = privacySettingsActivity.phoneNumberRow;
                                                                        if (b10 != i30 || privacySettingsActivity.getContactsController().t(6)) {
                                                                            i31 = privacySettingsActivity.voicesRow;
                                                                            if (b10 != i31 || privacySettingsActivity.getContactsController().t(8)) {
                                                                                i32 = privacySettingsActivity.noncontactsRow;
                                                                                if (b10 != i32) {
                                                                                    i33 = privacySettingsActivity.deleteAccountRow;
                                                                                    if (b10 != i33 || privacySettingsActivity.getContactsController().K != 2) {
                                                                                        i34 = privacySettingsActivity.newChatsRow;
                                                                                        if (b10 != i34 || privacySettingsActivity.getContactsController().J != 2) {
                                                                                            i35 = privacySettingsActivity.emailLoginRow;
                                                                                            if (b10 != i35) {
                                                                                                i36 = privacySettingsActivity.paymentsClearRow;
                                                                                                if (b10 != i36) {
                                                                                                    i37 = privacySettingsActivity.secretMapRow;
                                                                                                    if (b10 != i37) {
                                                                                                        i38 = privacySettingsActivity.contactsSyncRow;
                                                                                                        if (b10 != i38 && b10 != privacySettingsActivity.K) {
                                                                                                            i39 = privacySettingsActivity.contactsDeleteRow;
                                                                                                            if (b10 != i39) {
                                                                                                                i40 = privacySettingsActivity.contactsSuggestRow;
                                                                                                                if (b10 != i40) {
                                                                                                                    i41 = privacySettingsActivity.autoDeleteMesages;
                                                                                                                    if (b10 != i41 && b10 != privacySettingsActivity.L) {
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
            case 20:
                int i47 = ci9Var.f;
                if (i47 == 0 || i47 == 2 || i47 == 4) {
                    break;
                }
            case 21:
                int b11 = ci9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i42 = proxyListActivity.useProxyRow;
                if (b11 != i42 && b11 != proxyListActivity.w) {
                    i43 = proxyListActivity.proxyAddRow;
                    if (b11 != i43 && b11 != proxyListActivity.H && (b11 < proxyListActivity.n || b11 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 22:
                int i48 = ci9Var.f;
                if (i48 == 3 || i48 == 2) {
                    break;
                }
            case 23:
                int b12 = ci9Var.b();
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i44 = sessionsActivity.terminateAllSessionsRow;
                if (b12 != i44 && ((b12 < sessionsActivity.N || b12 >= sessionsActivity.O) && ((b12 < sessionsActivity.P || b12 >= sessionsActivity.Q) && ((b12 < sessionsActivity.J || b12 >= sessionsActivity.K) && b12 != sessionsActivity.y)))) {
                    i45 = sessionsActivity.ttlRow;
                    if (b12 != i45) {
                    }
                }
                break;
            case 24:
                if (ci9Var.f == 0) {
                    break;
                }
                break;
            case 25:
                break;
            case 26:
                break;
            case 27:
                if (ci9Var.f != 1) {
                    break;
                }
                break;
            default:
                if (ci9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        gva gvaVar;
        gva gvaVar2;
        gva gvaVar3;
        gva gvaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        gvaVar = ((e) proxyListActivity).simpleActionBar;
        boolean N = gvaVar.N();
        if (size <= 0) {
            if (N) {
                gvaVar2 = ((e) proxyListActivity).simpleActionBar;
                gvaVar2.M();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        gvaVar3 = ((e) proxyListActivity).simpleActionBar;
        gvaVar3.a0(size, N);
        if (N) {
            return;
        }
        gvaVar4 = ((e) proxyListActivity).simpleActionBar;
        gvaVar4.h0();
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

    @Override // gh9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                return ((p82) obj2).f1;
            case 1:
                ec2 ec2Var = (ec2) obj2;
                if (!ec2Var.x || ec2Var.y) {
                    return ec2Var.Q;
                }
                return 0;
            case 2:
                return ((ArrayList) obj).size();
            case 3:
                return ((DataAutoDownloadActivity) obj2).y;
            case 4:
                return ((DataSettingsActivity) obj2).X;
            case 5:
                return ((cl4) obj2).h.size();
            case 6:
                int size = ((xl4) obj2).t1.size();
                return size < 10 ? size + 1 : size;
            case 7:
                return ((dq4) obj2).I.size();
            case 8:
                tj5 tj5Var = (tj5) obj2;
                if (tj5Var.e) {
                    return 0;
                }
                return tj5Var.x;
            case 9:
                return ((z26) obj2).r1.size();
            case 10:
                return ((np6) obj2).w;
            case 11:
                return ((sr6) obj2).b0;
            case 12:
                return ((NotificationsSettingsActivity) obj2).Y;
            case 13:
                return ((PasscodeActivity) obj2).T;
            case 14:
                if (((wh8) obj2).d != null) {
                    return (int) Math.ceil(r0.size() / r4.n);
                }
                return 0;
            case 15:
                return ((cj8) obj2).J;
            case 16:
                kj8 kj8Var = (kj8) obj2;
                ArrayList arrayList = kj8Var.n;
                ArrayList arrayList2 = kj8Var.f;
                rv6 rv6Var = kj8Var.N;
                if (rv6Var != null) {
                    return rv6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!kj8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(kj8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 17:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                fn8 fn8Var = photoViewer.d;
                if (fn8Var == null || fn8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 18:
                return ((yv8) obj2).n.d.size();
            case 19:
                return ((PrivacySettingsActivity) obj2).S;
            case 20:
                return ((xx8) obj2).e;
            case 21:
                return ((ProxyListActivity) obj2).e;
            case 22:
                re9 re9Var = (re9) obj2;
                return re9Var.f + (re9Var.e < 0 ? re9Var.getMediaDataController().h.size() : 0) + 1;
            case 23:
                return ((SessionsActivity) obj2).V;
            case 24:
                return zk6.g() + 1;
            case 25:
                return ((neb) obj2).c.size();
            case 26:
                ArrayList arrayList3 = ((mpb) obj).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 27:
                return ((ArrayList) obj2).size();
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                if (twoStepVerificationActivity.x || twoStepVerificationActivity.H == null) {
                    return 0;
                }
                return twoStepVerificationActivity.Z;
        }
    }

    public final void b0(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        zoa zoaVar = (zoa) proxyListActivity.J.get(i - i2);
        if (arrayList.contains(zoaVar)) {
            arrayList.remove(zoaVar);
        } else {
            arrayList.add(zoaVar);
        }
        h(i, 1);
        E();
    }

    @Override // gh9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int hash;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 5:
                return ((cl4) obj).p0.get(i);
            case 15:
            case 16:
                return i;
            case 21:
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
                return ((zoa) proxyListActivity.J.get(i - r9)).hashCode();
            case 23:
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
                                if (tLObject instanceof isb) {
                                    hash = Objects.hash(2, Long.valueOf(((isb) tLObject).hash));
                                } else {
                                    if (tLObject instanceof y4d) {
                                        hash = Objects.hash(2, Long.valueOf(((y4d) tLObject).hash));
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
                            hash = Objects.hash(3, Long.valueOf(((xzb) sessionsActivity.f.get(i - i7)).bot_id));
                        }
                    } else {
                        TLObject tLObject2 = (TLObject) sessionsActivity.d.get(i - i6);
                        if (tLObject2 instanceof isb) {
                            hash = Objects.hash(1, Long.valueOf(((isb) tLObject2).hash));
                        } else {
                            if (tLObject2 instanceof y4d) {
                                hash = Objects.hash(1, Long.valueOf(((y4d) tLObject2).hash));
                            }
                            hash = Objects.hash(0, -1);
                        }
                    }
                }
                return hash;
            case 26:
                if (((mpb) this.d).x == null) {
                    return 0L;
                }
                return ((vz6) r9.get(i)).a.hashCode();
            default:
                return super.c(i);
        }
    }

    @Override // gh9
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
                p82 p82Var = (p82) obj;
                if (i == p82Var.Q0 || i == p82Var.U0 || i == p82Var.V0 || i == p82Var.R0 || i == p82Var.S0 || i == p82Var.T0 || i == p82Var.W0 || i == p82Var.b1.b || i == p82Var.c1.b) {
                    return 10;
                }
                if (i == p82Var.A0 || i == p82Var.H0 || i == p82Var.L0 || i == p82Var.D0) {
                    return 0;
                }
                if (i == p82Var.G0) {
                    return 1;
                }
                if (i == p82Var.K0 || i == p82Var.M0 || i == p82Var.F0 || i == p82Var.Z0) {
                    return 2;
                }
                if (i == p82Var.J0 || i == p82Var.X0 || i == p82Var.a1) {
                    return 3;
                }
                if (i == p82Var.B0) {
                    return 4;
                }
                if (i == p82Var.C0) {
                    return 11;
                }
                if (i == p82Var.E0) {
                    return 7;
                }
                if (i == p82Var.N0 || i == p82Var.O0 || i == p82Var.Y0) {
                    return 6;
                }
                if (i == p82Var.P0) {
                    return 8;
                }
                return i == 0 ? 9 : 5;
            case 1:
                ec2 ec2Var = (ec2) obj;
                if (i == 0) {
                    return 3;
                }
                if (i == ec2Var.J || i == ec2Var.M) {
                    return 2;
                }
                if (i < ec2Var.K || i >= ec2Var.L) {
                    return i == ec2Var.O ? 4 : 1;
                }
                return 0;
            case 2:
            case 18:
            case 25:
            case 26:
            default:
                return super.d(i);
            case 3:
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
            case 4:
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
            case 5:
            case 6:
                return 0;
            case 7:
                return nu8.F(((vp4) ((dq4) obj).I.get(i)).b);
            case 8:
                tj5 tj5Var = (tj5) obj;
                if (i != tj5Var.n && i != tj5Var.s && i != tj5Var.r) {
                    if (i == tj5Var.w || i == tj5Var.h) {
                        return 1;
                    }
                    if (i == 0) {
                        return 2;
                    }
                }
                return 0;
            case 9:
                return 0;
            case 10:
                np6 np6Var = (np6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == np6Var.c || i == np6Var.d || i == np6Var.e || i == np6Var.f || i == np6Var.h) {
                    return 1;
                }
                if (i == np6Var.n) {
                    return 2;
                }
                return i != np6Var.r ? 4 : 3;
            case 11:
                sr6 sr6Var = (sr6) obj;
                if (i == sr6Var.r) {
                    return 0;
                }
                if (i != sr6Var.s && i != sr6Var.P && i != sr6Var.W && i != sr6Var.T) {
                    if (i == sr6Var.w) {
                        return 2;
                    }
                    if (i == sr6Var.y) {
                        return 3;
                    }
                    if (i == sr6Var.x || i == sr6Var.N || i == sr6Var.Q || i == sr6Var.V || i == sr6Var.X) {
                        return 4;
                    }
                    if ((i >= sr6Var.H && i < sr6Var.I) || (i >= sr6Var.L && i < sr6Var.M)) {
                        return 5;
                    }
                    if (i == sr6Var.J) {
                        return 6;
                    }
                    if (i == sr6Var.O) {
                        return 7;
                    }
                    if (i == sr6Var.R) {
                        return 8;
                    }
                    if (i == sr6Var.S) {
                        return 9;
                    }
                    if (i == sr6Var.U) {
                        return 10;
                    }
                    if (i >= sr6Var.Y && i < sr6Var.Z) {
                        return 10;
                    }
                    if (i == sr6Var.K) {
                        return 11;
                    }
                }
                return 1;
            case 12:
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
            case 13:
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
            case 14:
                return 0;
            case 15:
                cj8 cj8Var = (cj8) obj;
                return (i == cj8Var.H || i == cj8Var.I) ? 1 : 0;
            case 16:
                kj8 kj8Var = (kj8) obj;
                ArrayList arrayList = kj8Var.f;
                if (kj8Var.c0) {
                    return 2;
                }
                if (kj8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        return i == kj8Var.n.size() ? 4 : 3;
                    }
                    if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 17:
                return 0;
            case 19:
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
            case 20:
                xx8 xx8Var = (xx8) obj;
                if (i == xx8Var.x) {
                    return 4;
                }
                if (i == xx8Var.n) {
                    return 3;
                }
                if (i == xx8Var.f) {
                    return 2;
                }
                return (i == xx8Var.h || i == xx8Var.w) ? 1 : 0;
            case 21:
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
            case 22:
                re9 re9Var = (re9) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == re9Var.c) {
                    return 2;
                }
                if (i != re9Var.e) {
                    return i == b() - 1 ? 4 : 1;
                }
                return 3;
            case 23:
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
            case 24:
                return i != 0 ? 0 : 1;
            case 27:
                return i != ((ArrayList) obj).size() ? 0 : 1;
            case 28:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                if (i == twoStepVerificationActivity.O || i == twoStepVerificationActivity.R || i == twoStepVerificationActivity.Y) {
                    return 1;
                }
                if (i == twoStepVerificationActivity.S) {
                    return 2;
                }
                if (i != twoStepVerificationActivity.U) {
                    return i == twoStepVerificationActivity.V ? 4 : 0;
                }
                return 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0590  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        String G;
        int i2;
        int i3;
        int i4;
        int i5;
        String M0;
        int i6;
        au3 o;
        int i7;
        int i8;
        int i9;
        int i10;
        StringBuilder sb;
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
        String M02;
        int i21;
        int i22;
        au3 o2;
        int i23;
        boolean z2;
        boolean z3;
        int i24;
        boolean z4;
        int i25;
        String str;
        CharSequence charSequence;
        int i26;
        int i27;
        String M03;
        int i28;
        CharSequence c;
        int i29;
        boolean a;
        boolean z5;
        CharSequence charSequence2;
        int i30;
        pie pieVar;
        int i31;
        int i32;
        int i33;
        byte b = this.c;
        Object obj = this.d;
        Object obj2 = this.e;
        int i34 = 0;
        switch (b) {
            case 0:
                Context context = (Context) obj;
                p82 p82Var = (p82) obj2;
                boolean z6 = p82Var.t0;
                hcf hcfVar = p82Var.b1;
                hcf hcfVar2 = p82Var.c1;
                ule uleVar = p82Var.c;
                boolean z7 = p82Var.M;
                int i35 = ci9Var.f;
                View view = ci9Var.a;
                if (i35 == 0) {
                    bm5 bm5Var = (bm5) view;
                    if (i != p82Var.A0) {
                        if (i != p82Var.D0) {
                            bm5Var.getTextView().setGravity((fj6.a0 ? 5 : 3) | 16);
                            if (i != p82Var.H0) {
                                if (i == p82Var.L0) {
                                    bm5Var.setText(fj6.M0(2131745018, null));
                                    break;
                                }
                            } else if (!z6) {
                                bm5Var.setText(fj6.M0(z7 ? 2131743485 : 2131754199, null));
                                break;
                            } else {
                                bm5Var.setText(fj6.M0(2131745978, null));
                                break;
                            }
                        } else {
                            bm5Var.getTextView().setGravity(19);
                            bm5Var.setText(fj6.M0(2131754466, null));
                            break;
                        }
                    } else {
                        bm5Var.getTextView().setGravity(19);
                        bm5Var.setText(fj6.M0(z7 ? 2131743467 : 2131746696, null));
                        break;
                    }
                } else if (i35 == 6) {
                    tie tieVar = (tie) view;
                    if (i != p82Var.N0) {
                        if (i != p82Var.O0) {
                            if (i == p82Var.Y0) {
                                tieVar.f(fj6.M0(2131746670, null), p82Var.o0, false);
                                tieVar.e(null, true);
                                break;
                            }
                        } else {
                            tieVar.f(fj6.M0(2131743505, null), p82Var.v0, false);
                            tieVar.e(null, true);
                            break;
                        }
                    } else {
                        tieVar.f(fj6.M0(2131743506, null), p82Var.u0, p82Var.O0 != -1);
                        tieVar.e(null, true);
                        break;
                    }
                } else if (i35 == 2) {
                    fje fjeVar = (fje) view;
                    fjeVar.setFixedSize(0);
                    new wo2(new ColorDrawable(yle.u0(yle.U6, uleVar)), yle.Y0(context, R.drawable.greydivider_bottom, yle.V6)).x = true;
                    if (i != p82Var.F0) {
                        if (i != p82Var.M0) {
                            int i36 = p82Var.b0 - p82Var.e0;
                            if (i36 > 0) {
                                if (!z7) {
                                    if (i != p82Var.Z0) {
                                        fjeVar.setText(fj6.a0(null, null, 2131754463, fj6.G(i36, "Option", new Object[0])));
                                        break;
                                    } else {
                                        fjeVar.setText(fj6.M0(2131746669, null));
                                        break;
                                    }
                                } else {
                                    fjeVar.setText(fj6.H(',', "TodoNewTaskInfo", i36));
                                    break;
                                }
                            } else {
                                fjeVar.setText(fj6.M0(z7 ? 2131743521 : 2131754462, null));
                                break;
                            }
                        } else {
                            fjeVar.setFixedSize(12);
                            fjeVar.setText(null);
                            break;
                        }
                    } else {
                        fjeVar.setText(fj6.M0(2131754465, null));
                        break;
                    }
                } else if (i35 == 3) {
                    pie pieVar2 = (pie) view;
                    if (i != p82Var.a1) {
                        if (i != p82Var.X0) {
                            pieVar2.g(-1, yle.Rl);
                            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                            int u0 = yle.u0(yle.H6, uleVar);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                            drawable2.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.e7, uleVar), mode));
                            p82Var.D1 = drawable;
                            p82Var.E1 = drawable2;
                            pieVar2.p(fj6.M0(z7 ? 2131743481 : 2131754464, null), new wo2(drawable, drawable2), false);
                            pieVar2.y = 20;
                            pieVar2.s = 58;
                            break;
                        } else {
                            p82Var.j0(pieVar2, false);
                            break;
                        }
                    } else {
                        String M04 = fj6.M0(2131746676, null);
                        ArrayList arrayList = p82Var.e1;
                        if (arrayList.isEmpty()) {
                            G = fj6.M0(2131745340, null);
                            z = false;
                        } else if (arrayList.size() == 1) {
                            z = false;
                            G = fj6.i0(2131750439, (String) arrayList.get(0));
                        } else {
                            z = false;
                            G = fj6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                        }
                        pieVar2.q(M04, G, z, true);
                        break;
                    }
                } else if (i35 == 9) {
                    view.requestLayout();
                    break;
                } else if (i35 == 10) {
                    bs8 bs8Var = (bs8) view;
                    bs8Var.setDivider(false);
                    if (i == p82Var.Q0) {
                        bs8Var.a(fj6.M0(2131746655, null), fj6.M0(2131746654, null), es5.c, R.drawable.filled_poll_view_24, !p82Var.p0);
                    } else if (i == p82Var.U0) {
                        bs8Var.a(fj6.M0(2131746680, null), fj6.M0(2131746679, null), es5.f, R.drawable.filled_poll_multiple_24, p82Var.q0);
                    } else if (i == p82Var.S0) {
                        bs8Var.a(fj6.M0(2131746678, null), fj6.M0(2131746677, null), es5.w, R.drawable.filled_poll_revote_24, p82Var.j0);
                    } else if (i == p82Var.R0) {
                        bs8Var.a(fj6.M0(2131746682, null), fj6.M0(2131746681, null), es5.s, R.drawable.filled_poll_add_24, p82Var.l0);
                    } else if (i == p82Var.T0) {
                        bs8Var.a(fj6.M0(2131746653, null), fj6.M0(2131746652, null), es5.h, R.drawable.filled_poll_shuffle_24, p82Var.k0);
                    } else if (i == p82Var.V0) {
                        bs8Var.a(fj6.M0(2131746657, null), fj6.M0(2131746656, null), es5.n, R.drawable.filled_poll_correct_24, p82Var.r0);
                    } else if (i == hcfVar2.b) {
                        bs8Var.a(fj6.M0(2131746668, null), fj6.M0(2131746667, null), es5.e, R.drawable.filled_location, hcfVar2.a);
                    } else if (i == hcfVar.b) {
                        bs8Var.a(fj6.M0(2131746660, null), fj6.M0(2131746659, null), es5.d, R.drawable.msg_folders_groups, hcfVar.a);
                    } else if (i == p82Var.W0) {
                        bs8Var.a(fj6.M0(2131746666, null), fj6.M0(2131746665, null), es5.r, R.drawable.filled_poll_deadline_24, (p82Var.m0 == 0 && p82Var.n0 == 0) ? false : true);
                        bs8Var.setDivider((p82Var.m0 == 0 && p82Var.n0 == 0) ? false : true);
                    }
                    if (i != p82Var.V0) {
                        if (i != p82Var.R0) {
                            bs8Var.getCheckBox().a.a(false, false);
                            break;
                        } else {
                            Switch checkBox = bs8Var.getCheckBox();
                            if (!p82Var.r0 && !p82Var.p0) {
                                r12 = false;
                            }
                            checkBox.a.a(r12, false);
                            break;
                        }
                    } else {
                        bs8Var.getCheckBox().a.a(z6, false);
                        break;
                    }
                }
                break;
            case 1:
                ec2 ec2Var = (ec2) obj2;
                boolean z8 = ec2Var.s;
                int i37 = ci9Var.f;
                View view2 = ci9Var.a;
                if (i37 == 0) {
                    fr6 fr6Var = (fr6) view2;
                    fr6Var.setTag(Integer.valueOf(i));
                    bxb bxbVar = (bxb) ec2Var.w.get(i - ec2Var.K);
                    String K = qe2.K(bxbVar, false);
                    String i38 = TextUtils.isEmpty(K) ? null : h50.i("@", K);
                    if (i == ec2Var.L - 1 && ec2Var.h.linked_chat_id == 0) {
                        r12 = false;
                    }
                    fr6Var.c(bxbVar, null, i38, r12);
                    break;
                } else if (i37 == 1) {
                    fje fjeVar2 = (fje) view2;
                    if (i != ec2Var.P) {
                        if (i == ec2Var.N) {
                            if (!z8) {
                                fjeVar2.setText(fj6.M0(2131751306, null));
                                break;
                            } else {
                                fjeVar2.setText(fj6.M0(2131751310, null));
                                break;
                            }
                        }
                    } else {
                        fjeVar2.setText(fj6.M0(2131752228, null));
                        break;
                    }
                } else if (i37 == 2) {
                    br6 br6Var = (br6) view2;
                    if (!z8) {
                        int i39 = yle.j7;
                        br6Var.a(i39, i39);
                        br6Var.b(R.drawable.msg_remove, 5, fj6.M0(2131751296, null), false);
                        break;
                    } else if (ec2Var.h.linked_chat_id == 0) {
                        br6Var.a(yle.p6, yle.o6);
                        br6Var.b(R.drawable.msg_groups, 5, fj6.M0(2131751308, null), true);
                        break;
                    } else {
                        int i40 = yle.j7;
                        br6Var.a(i40, i40);
                        br6Var.b(R.drawable.msg_remove, 5, fj6.M0(2131751294, null), false);
                        break;
                    }
                }
                break;
            case 2:
                ny2 ny2Var = (ny2) ci9Var.a;
                juc jucVar = (juc) ((ArrayList) obj).get(i);
                cg0 cg0Var = ny2Var.a;
                ny2Var.d = jucVar;
                boolean z9 = jucVar instanceof nuc;
                bwa bwaVar = ny2Var.b;
                if (!z9) {
                    bwaVar.l(jucVar.set.title, false);
                    TLRPC.Document document = jucVar.cover;
                    if (document == null) {
                        cg0Var.k(null, null, null, null, null, 0);
                        break;
                    } else {
                        TLRPC.PhotoSize y = pg4.y(document.thumbs, 90, false, null, false);
                        tqb f = bt3.f(jucVar.cover, yle.U6, 1.0f, ny2Var.c);
                        TLRPC.Document document2 = jucVar.cover;
                        if (f == null) {
                            cg0Var.o(au5.c(y, document2), null, "webp", null, jucVar);
                            break;
                        } else if (y == null) {
                            cg0Var.o(au5.b(document2), null, "webp", f, jucVar);
                            break;
                        } else {
                            cg0Var.o(au5.c(y, document2), null, "webp", f, jucVar);
                            break;
                        }
                    }
                } else {
                    bwaVar.l(fj6.M0(2131747863, null), false);
                    cg0Var.setImageResource(R.drawable.msg_addbot);
                    break;
                }
            case 3:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i41 = dataAutoDownloadActivity.f;
                au3 au3Var = dataAutoDownloadActivity.K;
                int i42 = ci9Var.f;
                View view3 = ci9Var.a;
                if (i42 == 0) {
                    tie tieVar2 = (tie) view3;
                    i2 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i2) {
                        tieVar2.setDrawCheckRipple(true);
                        tieVar2.f(fj6.M0(2131753784, null), au3Var.g, false);
                        tieVar2.setTag(Integer.valueOf(au3Var.g ? yle.Z5 : yle.Y5));
                        ane.h(au3Var.g ? yle.Z5 : yle.Y5, null, tieVar2);
                        break;
                    }
                } else if (i42 == 2) {
                    bm5 bm5Var2 = (bm5) view3;
                    if (i != dataAutoDownloadActivity.r) {
                        if (i == dataAutoDownloadActivity.w) {
                            bm5Var2.setText(fj6.M0(2131753762, null));
                            break;
                        }
                    } else {
                        bm5Var2.setText(fj6.M0(2131753793, null));
                        break;
                    }
                } else if (i42 == 3) {
                    dataAutoDownloadActivity.z0((xwa) view3);
                    break;
                } else if (i42 == 4) {
                    qy7 qy7Var = (qy7) view3;
                    qy7Var.setDrawLine(true);
                    i3 = dataAutoDownloadActivity.photosRow;
                    if (i == i3) {
                        M0 = fj6.M0(2131753771, null);
                        r15 = 1;
                    } else {
                        i4 = dataAutoDownloadActivity.videosRow;
                        if (i == i4) {
                            M0 = fj6.M0(2131753760, null);
                            r15 = 4;
                        } else {
                            i5 = dataAutoDownloadActivity.storiesRow;
                            if (i == i5) {
                                String M05 = fj6.M0(2131753763, null);
                                qy7Var.setDrawLine(false);
                                M0 = M05;
                            } else {
                                M0 = fj6.M0(2131753792, null);
                                r15 = 8;
                            }
                        }
                    }
                    if (i41 == 0) {
                        i13 = ((e) dataAutoDownloadActivity).currentAccount;
                        o = bu3.q(i13).n();
                    } else if (i41 == 1) {
                        i7 = ((e) dataAutoDownloadActivity).currentAccount;
                        o = bu3.q(i7).p();
                    } else {
                        i6 = ((e) dataAutoDownloadActivity).currentAccount;
                        o = bu3.q(i6).o();
                    }
                    int i43 = r15;
                    long j = o.b[bu3.x(r15)];
                    StringBuilder sb2 = new StringBuilder();
                    i8 = dataAutoDownloadActivity.storiesRow;
                    if (i != i8) {
                        int i44 = 0;
                        i9 = 0;
                        while (true) {
                            int[] iArr = o.a;
                            if (i44 < iArr.length) {
                                if ((iArr[i44] & i43) != 0) {
                                    if (sb2.length() != 0) {
                                        sb2.append(", ");
                                    }
                                    if (i44 == 0) {
                                        sb2.append(fj6.M0(2131753795, null));
                                    } else if (i44 == 1) {
                                        sb2.append(fj6.M0(2131753768, null));
                                    } else if (i44 == 2) {
                                        sb2.append(fj6.M0(2131753789, null));
                                    } else if (i44 == 3) {
                                        sb2.append(fj6.M0(2131753796, null));
                                    }
                                    i9++;
                                }
                                i44++;
                            } else {
                                if (i9 == 4) {
                                    sb2.setLength(0);
                                    i11 = dataAutoDownloadActivity.photosRow;
                                    if (i == i11) {
                                        sb2.append(fj6.M0(2131753780, null));
                                    } else {
                                        sb2.append(fj6.a0("AutoDownloadUpToOnAllChats", null, 2131753761, nm.j0(j, false, false)));
                                    }
                                } else if (i9 == 0) {
                                    sb2.append(fj6.M0(2131753782, null));
                                } else {
                                    i10 = dataAutoDownloadActivity.photosRow;
                                    sb = i == i10 ? new StringBuilder(fj6.a0("AutoDownloadOnFor", null, 2131753779, sb2.toString())) : new StringBuilder(fj6.a0("AutoDownloadOnUpToFor", null, 2131753774, nm.j0(j, false, false), sb2.toString()));
                                }
                                sb = sb2;
                            }
                        }
                    } else if (o.e) {
                        sb = new StringBuilder(fj6.a0("AutoDownloadOn", null, 2131753781, sb2.toString()));
                        i9 = 1;
                    } else {
                        sb = new StringBuilder(fj6.a0("AutoDownloadOff", null, 2131753782, sb2.toString()));
                        i9 = 0;
                    }
                    if (dataAutoDownloadActivity.h) {
                        qy7Var.setChecked(i9 != 0);
                    }
                    boolean z10 = i9 != 0;
                    i12 = dataAutoDownloadActivity.storiesRow;
                    qy7Var.b(M0, sb, 0, z10, 0, true, i != i12, false);
                    break;
                } else if (i42 == 5) {
                    fje fjeVar3 = (fje) view3;
                    if (i != dataAutoDownloadActivity.x) {
                        if (i == dataAutoDownloadActivity.n) {
                            if (dataAutoDownloadActivity.r != -1) {
                                fjeVar3.setText(null);
                                fjeVar3.setFixedSize(12);
                                fjeVar3.setImportantForAccessibility(4);
                                break;
                            } else {
                                if (i41 == 0) {
                                    fjeVar3.setText(fj6.M0(2131753777, null));
                                } else if (i41 == 1) {
                                    fjeVar3.setText(fj6.M0(2131753772, null));
                                } else if (i41 == 2) {
                                    fjeVar3.setText(fj6.M0(2131753775, null));
                                }
                                fjeVar3.setImportantForAccessibility(1);
                                break;
                            }
                        }
                    } else {
                        fjeVar3.setText(fj6.M0(2131753797, null));
                        fjeVar3.setFixedSize(0);
                        fjeVar3.setImportantForAccessibility(1);
                        break;
                    }
                }
                break;
            case 4:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i45 = ci9Var.f;
                View view4 = ci9Var.a;
                switch (i45) {
                    case 1:
                        nke nkeVar = (nke) view4;
                        nkeVar.setCanDisable(false);
                        ane.X(nkeVar.getTextView(), yle.A6, null);
                        i14 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i != i14) {
                            i15 = dataSettingsActivity.proxyRow;
                            if (i != i15) {
                                i16 = dataSettingsActivity.resetDownloadRow;
                                if (i != i16) {
                                    i17 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i17) {
                                        nkeVar.setIcon(0);
                                        nkeVar.b(fj6.M0(2131746374, null), false);
                                        break;
                                    }
                                } else {
                                    nkeVar.setIcon(0);
                                    nkeVar.setCanDisable(true);
                                    ane.X(nkeVar.getTextView(), yle.j7, null);
                                    nkeVar.b(fj6.M0(2131745639, null), false);
                                    break;
                                }
                            } else {
                                nkeVar.setIcon(0);
                                nkeVar.b(fj6.M0(2131746132, null), false);
                                break;
                            }
                        } else {
                            nkeVar.setIcon(0);
                            int i46 = mk7.g1().getInt("VoipDataSaving", ulf.c());
                            nkeVar.c(fj6.M0(2131742639, null), i46 != 0 ? i46 != 1 ? i46 != 2 ? i46 != 3 ? null : fj6.M0(2131743208, null) : fj6.M0(2131743211, null) : fj6.M0(2131743209, null) : fj6.M0(2131743210, null), dataSettingsActivity.Y, true);
                            dataSettingsActivity.Y = false;
                            break;
                        }
                        break;
                    case 2:
                        bm5 bm5Var3 = (bm5) view4;
                        if (i != dataSettingsActivity.d) {
                            if (i != 0) {
                                if (i != dataSettingsActivity.Q) {
                                    if (i != dataSettingsActivity.S) {
                                        if (i != dataSettingsActivity.y) {
                                            if (i != dataSettingsActivity.M) {
                                                if (i == dataSettingsActivity.V) {
                                                    bm5Var3.setText(fj6.M0(2131745447, null));
                                                    break;
                                                }
                                            } else {
                                                bm5Var3.setText(fj6.M0(2131753718, null));
                                                break;
                                            }
                                        } else {
                                            bm5Var3.setText(fj6.M0(2131743853, null));
                                            break;
                                        }
                                    } else {
                                        bm5Var3.setText(fj6.M0(2131746142, null));
                                        break;
                                    }
                                } else {
                                    bm5Var3.setText(fj6.M0(2131752539, null));
                                    break;
                                }
                            } else {
                                bm5Var3.setText(fj6.M0(2131751599, null));
                                break;
                            }
                        } else {
                            bm5Var3.setText(fj6.M0(2131753721, null));
                            break;
                        }
                        break;
                    case 3:
                        tie tieVar3 = (tie) view4;
                        if (i != dataSettingsActivity.H) {
                            if (i != dataSettingsActivity.I) {
                                if (i != dataSettingsActivity.K) {
                                    if (i != dataSettingsActivity.J) {
                                        if (i != dataSettingsActivity.N) {
                                            if (i == dataSettingsActivity.O) {
                                                String M06 = fj6.M0(2131753717, null);
                                                boolean z11 = apa.a;
                                                tieVar3.f(M06, tuh.e(1024), false);
                                                break;
                                            }
                                        } else {
                                            String M07 = fj6.M0(2131753719, null);
                                            boolean z12 = apa.a;
                                            tieVar3.f(M07, tuh.e(2048), true);
                                            break;
                                        }
                                    } else {
                                        tieVar3.f("(beta only) Stream All Videos", apa.w0, false);
                                        break;
                                    }
                                } else {
                                    tieVar3.f("(beta only) Show MKV as Video", apa.x0, true);
                                    break;
                                }
                            }
                        } else {
                            tieVar3.f(fj6.M0(2131751067, null), apa.v0, dataSettingsActivity.J != -1);
                            break;
                        }
                        break;
                    case 4:
                        fje fjeVar4 = (fje) view4;
                        if (i == dataSettingsActivity.L) {
                            fjeVar4.setText(fj6.M0(2131751081, null));
                            break;
                        }
                        break;
                    case 5:
                        qy7 qy7Var2 = (qy7) view4;
                        i18 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i18) {
                            M03 = fj6.M0(2131745448, null);
                            h3a h3aVar = q0i.a;
                            i30 = ((e) dataSettingsActivity).currentAccount;
                            c = h3aVar.c(i30);
                            a = q0i.a.a();
                        } else {
                            i19 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i19) {
                                M03 = fj6.M0(2131745455, null);
                                h3a h3aVar2 = q0i.b;
                                i29 = ((e) dataSettingsActivity).currentAccount;
                                c = h3aVar2.c(i29);
                                a = q0i.b.a();
                            } else {
                                i20 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i20) {
                                    M03 = fj6.M0(2131745457, null);
                                    h3a h3aVar3 = q0i.c;
                                    i28 = ((e) dataSettingsActivity).currentAccount;
                                    c = h3aVar3.c(i28);
                                    z3 = q0i.c.a();
                                    z2 = false;
                                    str = M03;
                                    charSequence = c;
                                    o2 = null;
                                    if (o2 == null) {
                                        long[] jArr = o2.b;
                                        StringBuilder sb3 = new StringBuilder();
                                        int i47 = 0;
                                        boolean z13 = false;
                                        int i48 = 0;
                                        boolean z14 = false;
                                        boolean z15 = false;
                                        while (true) {
                                            int[] iArr2 = o2.a;
                                            if (i47 < iArr2.length) {
                                                if (!z13 && (iArr2[i47] & 1) != 0) {
                                                    i48++;
                                                    z13 = true;
                                                }
                                                if (!z14 && (iArr2[i47] & 4) != 0) {
                                                    i48++;
                                                    z14 = true;
                                                }
                                                if (!z15 && (iArr2[i47] & 8) != 0) {
                                                    i48++;
                                                    z15 = true;
                                                }
                                                i47++;
                                            } else {
                                                if (!o2.g || i48 == 0) {
                                                    sb3.append(fj6.M0(2131747733, null));
                                                } else {
                                                    if (z13) {
                                                        sb3.append(fj6.M0(2131753770, null));
                                                    }
                                                    if (z14) {
                                                        if (sb3.length() > 0) {
                                                            sb3.append(", ");
                                                        }
                                                        sb3.append(fj6.M0(2131753759, null));
                                                        sb3.append(String.format(" (%1$s)", nm.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb3.length() > 0) {
                                                            sb3.append(", ");
                                                        }
                                                        sb3.append(fj6.M0(2131753791, null));
                                                        sb3.append(String.format(" (%1$s)", nm.j0(jArr[bu3.x(8)], true, false)));
                                                    }
                                                }
                                                z5 = (z13 || z14 || z15) && z3;
                                                charSequence2 = sb3;
                                            }
                                        }
                                    } else {
                                        z5 = z3;
                                        charSequence2 = charSequence;
                                    }
                                    qy7Var2.setAnimationsEnabled(true);
                                    qy7Var2.b(str, charSequence2, 0, z5, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = fj6.M0(2131742195, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = bu3.q(i26).Q.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = bu3.q(i27).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = fj6.M0(2131742197, null);
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = bu3.q(i24).R.g;
                                        i25 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = bu3.q(i25).p();
                                    } else {
                                        M02 = fj6.M0(2131742196, null);
                                        i21 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z16 = bu3.q(i21).S.g;
                                        i22 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = bu3.q(i22).o();
                                        i23 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i23 >= 0;
                                        z3 = z16;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        qy7Var2.setAnimationsEnabled(true);
                                        qy7Var2.b(str, charSequence2, 0, z5, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    qy7Var2.setAnimationsEnabled(true);
                                    qy7Var2.b(str, charSequence2, 0, z5, 0, true, z2, false);
                                }
                            }
                        }
                        z3 = a;
                        z2 = true;
                        str = M03;
                        charSequence = c;
                        o2 = null;
                        if (o2 == null) {
                        }
                        qy7Var2.setAnimationsEnabled(true);
                        qy7Var2.b(str, charSequence2, 0, z5, 0, true, z2, false);
                        break;
                    case 6:
                        pie pieVar3 = (pie) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.a0) {
                                pieVar3.r(fj6.M0(2131744236, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                pieVar = pieVar3;
                                pieVar.h(45, true, dataSettingsActivity.Z);
                            } else {
                                pieVar = pieVar3;
                                String M08 = fj6.M0(2131744236, null);
                                long j2 = dataSettingsActivity.b0;
                                pieVar.r(M08, j2 <= 0 ? "" : nm.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                pieVar.h(45, false, dataSettingsActivity.Z);
                            }
                            dataSettingsActivity.Z = false;
                        } else {
                            pieVar = pieVar3;
                            if (i == dataSettingsActivity.w) {
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                ubb c2 = ubb.c(i31);
                                pieVar.r(fj6.M0(2131747899, null), nm.j0(c2.e(2, 6) + c2.e(1, 6) + c2.e(0, 6) + c2.d(2, 6) + c2.d(1, 6) + c2.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(apa.c0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i34 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i34)).getAbsolutePath();
                                                if (absolutePath2.startsWith(apa.c0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    pieVar.r(fj6.M0(2131744240, null), fj6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748830 : 2131745369, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                pieVar = pieVar;
                            }
                        }
                        pieVar.setOffsetFromImage(64);
                        break;
                }
            case 5:
                zk4 zk4Var = (zk4) ci9Var.a;
                r15 = zk4Var.b != null ? zk4Var.getId() : -1;
                xk4 xk4Var = (xk4) ((cl4) obj2).h.get(i);
                zk4Var.b = xk4Var;
                zk4Var.e = i;
                zk4Var.setContentDescription(xk4Var.b);
                zk4Var.requestLayout();
                boolean z17 = zk4Var.n;
                xk4 xk4Var2 = zk4Var.b;
                if (z17 != (xk4Var2 != null && xk4Var2.g)) {
                    nn.release(zk4Var, zk4Var.r);
                    nn.release(zk4Var, zk4Var.S);
                    nn.release(zk4Var, zk4Var.U);
                    nn.release(zk4Var, zk4Var.W);
                    if (zk4Var.p0) {
                        zk4Var.r = nn.update(zk4Var.b.g ? 26 : 0, zk4Var, zk4Var.r, zk4Var.s);
                        zk4Var.S = nn.update(zk4Var.b.g ? 26 : 0, zk4Var, zk4Var.S, zk4Var.T);
                        zk4Var.U = nn.update(zk4Var.b.g ? 26 : 0, zk4Var, zk4Var.U, zk4Var.V);
                        zk4Var.W = nn.update(zk4Var.b.g ? 26 : 0, zk4Var, zk4Var.W, zk4Var.a0);
                    }
                    zk4Var.n = zk4Var.b.g;
                }
                if (r15 != zk4Var.getId()) {
                    zk4Var.o0 = zk4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 6:
                G(ci9Var, i);
                break;
            case 7:
                View view5 = ci9Var.a;
                vp4 vp4Var = (vp4) ((dq4) obj2).I.get(i);
                int i49 = vp4Var.b;
                ep epVar = vp4Var.f;
                String str2 = vp4Var.a;
                int F = nu8.F(i49);
                if (F == 0) {
                    ke keVar = (ke) view5;
                    keVar.setTextColor(yle.v0(null, yle.d5, false));
                    keVar.a(0, str2);
                    break;
                } else if (F == 1) {
                    bm5 bm5Var4 = (bm5) view5;
                    bm5Var4.setTextColor(yle.v0(null, yle.F6, false));
                    bm5Var4.setText(str2);
                    break;
                } else if (F == 2) {
                    cq4 cq4Var = (cq4) view5;
                    cq4Var.f = str2.toString();
                    cq4Var.d = ((Float) epVar.get(null)).floatValue();
                    cq4Var.b = vp4Var.d;
                    cq4Var.c = vp4Var.e;
                    cq4Var.e = epVar;
                    cq4Var.invalidate();
                    break;
                }
                break;
            case 8:
                H(ci9Var, i);
                break;
            case 9:
                I(ci9Var, i);
                break;
            case 10:
                J(ci9Var, i);
                break;
            case 11:
                K(ci9Var, i);
                break;
            case 12:
                L(ci9Var, i);
                break;
            case 13:
                M(ci9Var, i);
                break;
            case 14:
                nj8 nj8Var = (nj8) ci9Var.a;
                wh8 wh8Var = (wh8) obj2;
                nj8Var.setAlbumsCount(wh8Var.n);
                while (true) {
                    byte b2 = wh8Var.n;
                    if (i34 >= b2) {
                        nj8Var.requestLayout();
                        break;
                    } else {
                        int i50 = (b2 * i) + i34;
                        if (i50 < wh8Var.d.size()) {
                            nj8Var.a(i34, (rv6) wh8Var.d.get(i50));
                        } else {
                            nj8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 15:
                N(ci9Var, i);
                break;
            case 16:
                O(ci9Var, i);
                break;
            case 17:
                P(ci9Var, i);
                break;
            case 18:
                Q(ci9Var, i);
                break;
            case 19:
                R(ci9Var, i);
                break;
            case 20:
                S(ci9Var, i);
                break;
            case 21:
                T(ci9Var, i);
                break;
            case 22:
                U(ci9Var, i);
                break;
            case 23:
                V(ci9Var, i);
                break;
            case 24:
                W(ci9Var, i);
                break;
            case 25:
                X(ci9Var, i);
                break;
            case 26:
                Y(ci9Var, i);
                break;
            case 27:
                Z(ci9Var, i);
                break;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                int i51 = ci9Var.f;
                View view6 = ci9Var.a;
                if (i51 == 0) {
                    nke nkeVar2 = (nke) view6;
                    if (i == twoStepVerificationActivity.W || i == twoStepVerificationActivity.X) {
                        ane.X(nkeVar2.getTextView(), yle.k6, null);
                    } else {
                        ane.X(nkeVar2.getTextView(), yle.A6, null);
                    }
                    i32 = twoStepVerificationActivity.changePasswordRow;
                    if (i != i32) {
                        if (i != twoStepVerificationActivity.N) {
                            i33 = twoStepVerificationActivity.turnPasswordOffRow;
                            if (i != i33) {
                                if (i != twoStepVerificationActivity.Q) {
                                    if (i != twoStepVerificationActivity.P) {
                                        if (i != twoStepVerificationActivity.W) {
                                            if (i == twoStepVerificationActivity.X) {
                                                nkeVar2.b(fj6.M0(2131752514, null), false);
                                                break;
                                            }
                                        } else {
                                            nkeVar2.b(fj6.M0(twoStepVerificationActivity.H.pending_reset_date == 0 ? 2131750509 : 2131745621, null), false);
                                            break;
                                        }
                                    } else {
                                        nkeVar2.b(fj6.M0(2131745038, null), false);
                                        break;
                                    }
                                } else {
                                    nkeVar2.b(fj6.M0(2131752474, null), false);
                                    break;
                                }
                            } else {
                                nkeVar2.b(fj6.M0(2131743357, null), true);
                                break;
                            }
                        } else {
                            nkeVar2.b(fj6.M0(2131745072, null), true);
                            break;
                        }
                    } else {
                        nkeVar2.b(fj6.M0(2131752484, null), true);
                        break;
                    }
                } else if (i51 == 1) {
                    fje fjeVar5 = (fje) view6;
                    if (i != twoStepVerificationActivity.O) {
                        if (i != twoStepVerificationActivity.R) {
                            if (i == twoStepVerificationActivity.Y) {
                                int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                                fjeVar5.setText(fj6.a0("RestorePasswordResetIn", null, 2131745597, max > 86400 ? fj6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? fj6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                                break;
                            }
                        } else {
                            fjeVar5.setText(fj6.M0(2131751065, null));
                            break;
                        }
                    } else {
                        fjeVar5.setText(fj6.M0(2131745071, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // gh9
    public final void w(ci9 ci9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 21:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i3 = ci9Var.f;
                View view = ci9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    p79 p79Var = (p79) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != p79Var.h) {
                        p79Var.h = contains;
                        p79Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        p79Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (ci9Var.f != 3 || !list.contains(0)) {
                    t(ci9Var, i);
                    break;
                } else {
                    tie tieVar = (tie) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            tieVar.setChecked(apa.W0);
                            break;
                        }
                    } else {
                        tieVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(ci9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v114, types: [android.view.ViewGroup, android.widget.FrameLayout, java.lang.Object, ni8] */
    /* JADX WARN: Type inference failed for: r0v122, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, pj8] */
    /* JADX WARN: Type inference failed for: r0v152, types: [fje] */
    /* JADX WARN: Type inference failed for: r0v153, types: [qe9] */
    /* JADX WARN: Type inference failed for: r0v22, types: [lb2] */
    /* JADX WARN: Type inference failed for: r0v68, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, cq4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v81, types: [aje, android.view.View] */
    /* JADX WARN: Type inference failed for: r14v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v6, types: [int] */
    /* JADX WARN: Type inference failed for: r19v2, types: [java.lang.Object, jc6] */
    /* JADX WARN: Type inference failed for: r1v13, types: [a6, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v66, types: [xs3] */
    /* JADX WARN: Type inference failed for: r2v24, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, bc2] */
    /* JADX WARN: Type inference failed for: r4v3, types: [i82] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        int i2;
        View bm5Var;
        int i3;
        View view;
        FrameLayout fr6Var;
        View view2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        View sj5Var;
        View view3;
        View view4;
        ule uleVar;
        ule uleVar2;
        View bm5Var2;
        ule uleVar3;
        ule uleVar4;
        ule uleVar5;
        ule uleVar6;
        ule uleVar7;
        View tieVar;
        mi8 mi8Var;
        ViewGroup viewGroup2;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        View tmaVar;
        lr5 lr5Var;
        View view5;
        FrameLayout frameLayout5;
        View nkeVar;
        byte b = this.c;
        byte b2 = 23;
        Object obj = this.e;
        final byte b3 = 2;
        final ?? r14 = 0;
        final byte b4 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                p82 p82Var = (p82) obj;
                boolean z = p82Var.M;
                ule uleVar8 = p82Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        bm5Var = new bm5((Context) obj2, yle.F6, 21, 15, false, p82Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        bm5Var = new tma(context, (y69) null);
                        new wo2(new ColorDrawable(yle.u0(yle.U6, uleVar8)), yle.Y0(context, R.drawable.greydivider, yle.V6)).x = true;
                        break;
                    case 2:
                        i3 = -2;
                        view = new fje(context, uleVar8);
                        bm5Var = view;
                        i2 = i3;
                        break;
                    case 3:
                        i3 = -2;
                        view = new pie(context, uleVar8);
                        bm5Var = view;
                        i2 = i3;
                        break;
                    case 4:
                    case 11:
                        i3 = -2;
                        j82 j82Var = new j82(this, (Context) obj2, p82Var.a0 ? 1 : 0, p82Var.c, i);
                        if (i == 11 && !z) {
                            j82Var.setTextRight(98);
                            j82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: i82
                                public final /* synthetic */ n82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view6) {
                                    byte b5 = r14;
                                    n82 n82Var = this.b;
                                    switch (b5) {
                                        case 0:
                                            ((p82) n82Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((p82) n82Var.e).t0(-3);
                                            break;
                                        default:
                                            ((p82) n82Var.e).m0(view6, (ds8) view6.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        j82Var.e();
                        j82Var.setIconsColor(yle.i7);
                        j82Var.d(new k82(this, j82Var, i));
                        view = j82Var;
                        bm5Var = view;
                        i2 = i3;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        m82 m82Var = new m82(this, (Context) obj2, p82Var.a0 ? 1 : 0, new View.OnClickListener(this) { // from class: i82
                            public final /* synthetic */ n82 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view6) {
                                byte b5 = b3;
                                n82 n82Var = this.b;
                                switch (b5) {
                                    case 0:
                                        ((p82) n82Var.e).t0(-2);
                                        break;
                                    case 1:
                                        ((p82) n82Var.e).t0(-3);
                                        break;
                                    default:
                                        ((p82) n82Var.e).m0(view6, (ds8) view6.getParent(), true);
                                        break;
                                }
                            }
                        }, p82Var.c);
                        if (!z) {
                            m82Var.setTextRight(ex7.V1);
                            m82Var.b().setOnClickListener(new hd1((Object) this, (Object) m82Var, (byte) 12));
                        }
                        int i4 = yle.i7;
                        m82Var.setIconsColor(i4);
                        ki2 ki2Var = m82Var.r;
                        if (ki2Var != null) {
                            ki2Var.getCheckBoxBase().i(nm.M(6.0f));
                            CheckBoxBase checkBoxBase = ki2Var.getCheckBoxBase();
                            float f = m82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        m82Var.getCheckBox().b(-1, i4, yle.e7);
                        m82Var.d(new q00(this, m82Var, b3));
                        m82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = m82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new zg(this, m82Var, b3));
                        textView.setOnKeyListener(new x6(m82Var, b3));
                        view = m82Var;
                        bm5Var = view;
                        i2 = i3;
                        break;
                    case 6:
                        i3 = -2;
                        view = new tie(context, uleVar8);
                        bm5Var = view;
                        i2 = i3;
                        break;
                    case 7:
                        i3 = -2;
                        l82 l82Var = new l82(this, context, p82Var.a0 ? 1 : 0);
                        l82Var.e();
                        if (!z) {
                            l82Var.setTextRight(98);
                            l82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: i82
                                public final /* synthetic */ n82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view6) {
                                    byte b5 = b4;
                                    n82 n82Var = this.b;
                                    switch (b5) {
                                        case 0:
                                            ((p82) n82Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((p82) n82Var.e).t0(-3);
                                            break;
                                        default:
                                            ((p82) n82Var.e).m0(view6, (ds8) view6.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        l82Var.setIconsColor(yle.i7);
                        l82Var.d(new q00(this, l82Var, b4));
                        view = l82Var;
                        bm5Var = view;
                        i2 = i3;
                        break;
                    case 8:
                        i3 = -2;
                        View h82Var = new h82(context, r14);
                        h82Var.setTag(-33024);
                        view = h82Var;
                        bm5Var = view;
                        i2 = i3;
                        break;
                    case 9:
                        i3 = -2;
                        View ubVar = new ub((byte) 6, context, this);
                        ubVar.setTag(-33024);
                        view = ubVar;
                        bm5Var = view;
                        i2 = i3;
                        break;
                    case 10:
                        i3 = -2;
                        bs8 bs8Var = new bs8(context, uleVar8);
                        bs8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = bs8Var;
                        bm5Var = view;
                        i2 = i3;
                        break;
                }
                return zt6.i(bm5Var, bm5Var, -1, i2);
            case 1:
                ec2 ec2Var = (ec2) obj;
                boolean z2 = ec2Var.s;
                Context context2 = (Context) obj2;
                if (i == 0) {
                    fr6Var = new fr6(6, 2, null, (Context) obj2, false);
                } else if (i == 1) {
                    fr6Var = new fje(context2);
                } else if (i == 2) {
                    fr6Var = new br6(context2, null);
                } else if (i != 4) {
                    ?? a6Var = new a6(context2, (byte) 7);
                    ?? bc2Var = new bc2(context2);
                    bc2Var.c = t9f.w0;
                    bc2Var.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
                    bc2Var.setOrientation(1);
                    cg0 cg0Var = new cg0(context2);
                    bc2Var.a = cg0Var;
                    yh6 yh6Var = new yh6(cg0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", nm.M(104.0f), nm.M(104.0f));
                    bc2Var.b = yh6Var;
                    cg0Var.setImageDrawable(yh6Var);
                    bc2Var.addView(cg0Var, euh.t(ex7.o1, ex7.o1, 49, 0, 2, 0, 0));
                    a6Var.addView(bc2Var, euh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                    TextView textView2 = new TextView(context2);
                    ane.X(textView2, yle.a9, null);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    if (z2) {
                        dxb dxbVar = ec2Var.h;
                        if (dxbVar == null || dxbVar.linked_chat_id == 0) {
                            textView2.setText(fj6.M0(2131751309, null));
                        } else {
                            bxb O0 = ec2Var.getMessagesController().O0(Long.valueOf(ec2Var.h.linked_chat_id));
                            if (O0 != null) {
                                y69.q("DiscussionChannelGroupSetHelp2", null, 2131751311, new Object[]{O0.title}, textView2);
                            }
                        }
                    } else {
                        bxb O02 = ec2Var.getMessagesController().O0(Long.valueOf(ec2Var.h.linked_chat_id));
                        if (O02 != null) {
                            y69.q("DiscussionGroupHelp", null, 2131751307, new Object[]{O02.title}, textView2);
                        }
                    }
                    a6Var.addView(textView2, euh.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                    a6Var.setTag(-33024);
                    fr6Var = a6Var;
                } else {
                    bxb bxbVar = z2 ? (bxb) ec2Var.w.get(0) : ec2Var.f;
                    ?? lb2Var = new lb2(this, context2, bxbVar, bxbVar, (byte) 1);
                    ec2Var.H = lb2Var;
                    fr6Var = lb2Var;
                }
                return new mg9(fr6Var);
            case 2:
                ny2 ny2Var = new ny2(viewGroup.getContext(), ((oy2) obj).c0);
                ny2Var.setLayoutParams(new oh9(-2, nm.M(48.0f)));
                return new mg9(ny2Var);
            case 3:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    tie tieVar2 = new tie(context3);
                    tieVar2.d(yle.a6, yle.I6, yle.J6, yle.K6, yle.L6);
                    tieVar2.setTypeface(nm.o());
                    tieVar2.setHeight(56);
                    view2 = tieVar2;
                } else if (i == 1) {
                    view2 = new tma(context3, (y69) null);
                } else if (i == 2) {
                    view2 = new bm5(context3);
                } else if (i != 3) {
                    view2 = i != 4 ? new fje(context3) : new qy7(context3);
                } else {
                    xwa xwaVar = new xwa(context3, null);
                    xwaVar.setCallback(new ao2(this, (byte) 15));
                    view2 = xwaVar;
                }
                return zt6.i(view2, view2, -1, -2);
            case 4:
                Context context4 = (Context) obj2;
                View pieVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new pie(context4) : new qy7(context4) : new fje(context4) : new tie(context4) : new bm5(context4, 22) : new nke(context4) : new tma(context4, (y69) null);
                return zt6.i(pieVar, pieVar, -1, -2);
            case 5:
                return new mg9(new zk4((cl4) obj, (Context) obj2));
            case 6:
                xy0 xy0Var = new xy0(0, null, (Activity) obj2);
                xy0Var.setBackground(null);
                xy0Var.setLayoutParams(new oh9(-1, -2));
                return new mg9(xy0Var);
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = nu8.F(nu8.G(3)[i]);
                if (F == 1) {
                    frameLayout = new bm5(launchActivity);
                } else if (F != 2) {
                    frameLayout = new ke(launchActivity, null);
                } else {
                    ?? cq4Var = new cq4(launchActivity);
                    cq4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    cq4Var.h = textPaint;
                    textPaint.setTextSize(nm.M(16.0f));
                    w8a w8aVar = new w8a(launchActivity);
                    cq4Var.a = w8aVar;
                    w8aVar.setReportChanges(true);
                    w8aVar.setDelegate(new zd3((Object) cq4Var, (byte) 8));
                    w8aVar.setImportantForAccessibility(2);
                    cq4Var.addView(w8aVar, euh.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout = cq4Var;
                }
                frameLayout.setLayoutParams(new oh9(-1, -2));
                return new mg9(frameLayout);
            case 8:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    FrameLayout nkeVar2 = new nke(context5);
                    ane.h(yle.X5, null, nkeVar2);
                    frameLayout2 = nkeVar2;
                } else if (i != 1) {
                    oie oieVar = new oie(context5);
                    TextView textView3 = new TextView(context5);
                    oieVar.a = textView3;
                    ane.X(textView3, yle.A6, null);
                    textView3.setTextSize(1, 16.0f);
                    textView3.setGravity((fj6.a0 ? 5 : 3) | 16);
                    oieVar.addView(textView3, euh.d(-1, -2.0f, (fj6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                    ane.h(yle.X5, null, oieVar);
                    frameLayout2 = oieVar;
                } else {
                    frameLayout2 = new fje(context5);
                }
                return new mg9(frameLayout2);
            case 9:
                int i5 = ((z26) obj).u1;
                if (i5 == 0) {
                    sj5Var = new qoa(2, null, (Context) obj2);
                    sj5Var.setLayoutParams(new oh9(nm.M(80.0f), nm.M(100.0f)));
                } else {
                    sj5Var = new sj5(2, 0, null, (Context) obj2, false, i5 == 2);
                }
                return new mg9(sj5Var);
            case 10:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    View bm5Var3 = new bm5(context6);
                    ane.h(yle.X5, null, bm5Var3);
                    view3 = bm5Var3;
                } else if (i == 1) {
                    ?? ajeVar = new aje(context6);
                    ajeVar.setMultilineDetail(true);
                    ane.h(yle.X5, null, ajeVar);
                    view3 = ajeVar;
                } else if (i == 2) {
                    view3 = new tma(context6, (y69) null);
                } else if (i != 3) {
                    view3 = new fje(context6);
                } else {
                    View nkeVar3 = new nke(context6);
                    ane.h(yle.X5, null, nkeVar3);
                    view3 = nkeVar3;
                }
                return zt6.i(view3, view3, -1, -2);
            case 11:
                sr6 sr6Var = (sr6) obj;
                Context context7 = (Context) obj2;
                switch (i) {
                    case 1:
                        view4 = new bm5(context7, 23);
                        break;
                    case 2:
                        ?? jc6Var = new jc6((Context) obj2, sr6Var, null, true, sr6Var.h);
                        jc6Var.setPermanent(true);
                        jc6Var.setDelegate(new kf4(this, jc6Var, r14, (byte) 12));
                        view4 = jc6Var;
                        break;
                    case 3:
                        uleVar = ((e) sr6Var).resourceProvider;
                        view4 = new b43(64, uleVar, context7);
                        break;
                    case 4:
                        view4 = new tma(context7, (y69) null);
                        break;
                    case 5:
                        view4 = new rr6(sr6Var, context7);
                        break;
                    case 6:
                        lp4 lp4Var = new lp4(context7, null);
                        lp4Var.setIsSingleCell(true);
                        lp4Var.setViewType(9);
                        lp4Var.x = false;
                        view4 = lp4Var;
                        break;
                    case 7:
                        view4 = new tma(context7, (y69) null);
                        break;
                    case 8:
                        nke nkeVar4 = new nke(context7);
                        nkeVar4.b(fj6.M0(2131751498, null), false);
                        ane.X(nkeVar4.getTextView(), yle.j7, null);
                        view4 = nkeVar4;
                        break;
                    case 9:
                        view4 = new fje(context7);
                        break;
                    case 10:
                        view4 = new fr6(8, 6, null, (Context) obj2, false);
                        break;
                    case 11:
                        uleVar2 = ((e) sr6Var).resourceProvider;
                        view4 = new fje(context7, uleVar2);
                        break;
                    default:
                        FrameLayout a6Var2 = new a6(context7, (byte) 24);
                        a6Var2.addView(new nr6(context7), euh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView4 = new TextView(context7);
                        ane.X(textView4, yle.a9, null);
                        textView4.setTextSize(1, 14.0f);
                        textView4.setGravity(17);
                        textView4.setText(fj6.M0(sr6Var.h ? 2131746403 : 2131746404, null));
                        a6Var2.addView(textView4, euh.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        a6Var2.setTag(-33024);
                        view4 = a6Var2;
                        break;
                }
                return zt6.i(view4, view4, -1, -2);
            case 12:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context8 = (Context) obj2;
                if (i == 0) {
                    uleVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    bm5Var2 = new bm5(context8, uleVar3);
                } else if (i == 1) {
                    uleVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    bm5Var2 = new tie(context8, uleVar4);
                } else if (i == 2) {
                    bm5Var2 = new aje(context8);
                } else if (i == 3) {
                    uleVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    bm5Var2 = new qy7(21, 64, uleVar5, (Context) obj2, true);
                } else if (i == 4) {
                    bm5Var2 = new tma(context8, (y69) null);
                } else if (i != 5) {
                    uleVar7 = ((e) notificationsSettingsActivity).resourceProvider;
                    bm5Var2 = new fje(context8, uleVar7);
                } else {
                    uleVar6 = ((e) notificationsSettingsActivity).resourceProvider;
                    bm5Var2 = new nke(0, uleVar6, context8);
                }
                return new mg9(bm5Var2);
            case 13:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    tieVar = new tie(context9);
                } else if (i == 1) {
                    tieVar = new nke(context9);
                } else if (i == 3) {
                    tieVar = new bm5(context9);
                } else if (i != 4) {
                    tieVar = new fje(context9);
                } else {
                    tieVar = new e98(context9);
                    tieVar.setTag(-33024);
                }
                return new mg9(tieVar);
            case 14:
                Context context10 = (Context) obj2;
                nj8 nj8Var = new nj8(context10);
                nj8Var.e = new Paint();
                nj8Var.b = new rv6[4];
                nj8Var.a = new lj8[4];
                while (r14 < 4) {
                    nj8Var.a[r14] = new lj8(nj8Var, context10);
                    nj8Var.addView(nj8Var.a[r14]);
                    nj8Var.a[r14].setVisibility(4);
                    nj8Var.a[r14].setTag(Integer.valueOf((int) r14));
                    nj8Var.a[r14].setOnClickListener(new cr6(nj8Var, (byte) 21));
                    r14++;
                }
                nj8Var.setDelegate(new c18(this, (byte) 11));
                return new mg9(nj8Var);
            case 15:
                Context context11 = (Context) obj2;
                if (i == 0) {
                    ule uleVar9 = ((cj8) obj).M0;
                    ?? ni8Var = new ni8(context11);
                    ni8Var.e = new hw6(ni8Var, (byte) 12);
                    TextView textView5 = new TextView(context11);
                    ni8Var.a = textView5;
                    textView5.setGravity(5);
                    textView5.setTextColor(-1);
                    textView5.setTextSize(1, 12.0f);
                    textView5.setMaxLines(1);
                    textView5.setSingleLine(true);
                    textView5.setEllipsize(TextUtils.TruncateAt.END);
                    ni8Var.addView(textView5, euh.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView6 = new TextView(context11);
                    ni8Var.b = textView6;
                    ane.X(textView6, yle.ig, uleVar9);
                    textView6.setTextSize(1, 12.0f);
                    textView6.setGravity(5);
                    textView6.setSingleLine(true);
                    ni8Var.addView(textView6, euh.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    pi8 pi8Var = new pi8(context11);
                    Paint paint = new Paint();
                    pi8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    pi8Var.b = paint2;
                    pi8Var.c = nm.M(16.0f);
                    pi8Var.d = 0;
                    pi8Var.e = 0.0f;
                    pi8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    ni8Var.c = pi8Var;
                    ni8Var.addView(pi8Var, euh.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    ni8Var.setSeekBarDelegate(new c18(this, (byte) 12));
                    mi8Var = ni8Var;
                } else {
                    mi8 mi8Var2 = new mi8(context11);
                    mi8Var2.setOnClickListener(new cr6(this, (byte) 19));
                    mi8Var = mi8Var2;
                }
                return new mg9(mi8Var);
            case 16:
                kj8 kj8Var = (kj8) obj;
                boolean z3 = kj8Var.v0;
                Context context12 = (Context) obj2;
                if (i == 0) {
                    ei8 ei8Var = new ei8(context12, null);
                    ei8Var.setDelegate(new hj8(this, (byte) r14));
                    ei8Var.getCheckFrame().setVisibility(kj8Var.X != 0 ? 8 : 0);
                    viewGroup2 = ei8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout6 = new FrameLayout(context12);
                    frameLayout6.setLayoutParams(new oh9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context12, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout6.addView(radialProgressView, euh.c(-1.0f, -1));
                    viewGroup2 = frameLayout6;
                } else if (i == 2) {
                    viewGroup2 = new cpa(1, null, context12);
                } else if (i != 3) {
                    ?? xs3Var = new xs3(context12, null);
                    xs3Var.setForceDarkTheme(z3);
                    viewGroup2 = xs3Var;
                } else {
                    pie pieVar2 = new pie(23, context12, true);
                    pieVar2.setLayoutParams(new oh9(-1, -2));
                    viewGroup2 = pieVar2;
                    if (z3) {
                        ane.W(pieVar2.a, kj8Var.z0, null);
                        ane.s(pieVar2.e, yle.ah, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = pieVar2;
                    }
                }
                return new mg9(viewGroup2);
            case 17:
                Context context13 = (Context) obj2;
                ?? pj8Var = new pj8(context13);
                pj8Var.setWillNotDraw(false);
                cg0 cg0Var2 = new cg0(context13);
                pj8Var.a = cg0Var2;
                cg0Var2.setRoundRadius(nm.M(4.0f));
                pj8Var.addView(cg0Var2, euh.c(-1.0f, -1));
                FrameLayout frameLayout7 = new FrameLayout(context13);
                pj8Var.b = frameLayout7;
                pj8Var.addView(frameLayout7, euh.e(42, 42, 53));
                oj8 oj8Var = new oj8(context13);
                pj8Var.e = oj8Var;
                oj8Var.setWillNotDraw(false);
                oj8Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
                pj8Var.addView(oj8Var, euh.e(-1, 16, 83));
                oj8Var.addView(sh4.l(context13, R.drawable.ic_video), euh.e(-2, -2, 19));
                TextView textView7 = new TextView(context13);
                pj8Var.d = textView7;
                textView7.setTextColor(-1);
                textView7.setTextSize(1, 12.0f);
                textView7.setImportantForAccessibility(2);
                oj8Var.addView(textView7, euh.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                ki2 ki2Var2 = new ki2(24, null, context13);
                pj8Var.c = ki2Var2;
                ki2Var2.setDrawBackgroundAsArc(11);
                ki2Var2.b(yle.Q9, yle.R9, yle.P9);
                pj8Var.addView(ki2Var2, euh.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                ki2Var2.setVisibility(0);
                pj8Var.setFocusable(true);
                frameLayout7.setOnClickListener(new cr6(this, b2));
                return new mg9(pj8Var);
            case 18:
                xv8 xv8Var = new xv8(this, (Context) obj2);
                xv8Var.setCirclePaintProvider(new ve8((Object) this, (Object) xv8Var, (byte) 14));
                return new mg9(xv8Var);
            case 19:
                Context context14 = (Context) obj2;
                return new mg9(i != 0 ? i != 1 ? i != 2 ? i != 4 ? i != 5 ? new tie(context14) : new pie(context14) : new tma(context14, (y69) null) : new bm5(context14) : new fje(context14) : new nke(context14));
            case 20:
                Context context15 = (Context) obj2;
                if (i != 0) {
                    if (i == 1) {
                        frameLayout4 = new fje(context15);
                    } else if (i == 2) {
                        frameLayout4 = new br6(context15, null);
                    } else if (i != 4) {
                        bm5 bm5Var4 = new bm5((Context) obj2, yle.F6, 21, 11, false, null);
                        bm5Var4.setHeight(43);
                        frameLayout3 = bm5Var4;
                    } else {
                        pie pieVar3 = new pie(viewGroup.getContext());
                        pieVar3.k(fj6.M0(2131747447, null), false);
                        pieVar3.g(-1, yle.j7);
                        frameLayout3 = pieVar3;
                    }
                    frameLayout3 = frameLayout4;
                } else {
                    fr6 fr6Var2 = new fr6(7, 6, null, (Context) obj2, true);
                    fr6Var2.setDelegate(new c18(this, (byte) 24));
                    frameLayout3 = fr6Var2;
                }
                return new mg9(frameLayout3);
            case 21:
                Context context16 = (Context) obj2;
                if (i == 0) {
                    tmaVar = new tma(context16, (y69) null);
                } else if (i == 1) {
                    tmaVar = new nke(context16);
                    ane.h(yle.X5, null, tmaVar);
                } else if (i == 2) {
                    tmaVar = new bm5(context16);
                    ane.h(yle.X5, null, tmaVar);
                } else if (i == 3) {
                    tmaVar = new tie(context16);
                    ane.h(yle.X5, null, tmaVar);
                } else if (i == 4) {
                    tmaVar = new fje(context16);
                } else if (i != 6) {
                    tmaVar = new p79((ProxyListActivity) obj, context16);
                    ane.h(yle.X5, null, tmaVar);
                } else {
                    tmaVar = new xwa(context16, null);
                    ane.h(yle.X5, null, tmaVar);
                }
                return zt6.i(tmaVar, tmaVar, -1, -2);
            case 22:
                re9 re9Var = (re9) obj;
                Context context17 = (Context) obj2;
                if (i == 0) {
                    lr5Var = ((e) re9Var).parentLayout;
                    toe toeVar = new toe(context17, lr5Var, 2);
                    toeVar.setImportantForAccessibility(4);
                    toeVar.y = re9Var;
                    view5 = toeVar;
                } else if (i == 2) {
                    ?? fjeVar = new fje(context17);
                    fjeVar.setText(fj6.M0(2131751275, null));
                    view5 = fjeVar;
                } else if (i == 3) {
                    ?? qe9Var = new qe9(re9Var, context17);
                    qe9Var.a(false);
                    view5 = qe9Var;
                } else if (i != 4) {
                    view5 = new zc0(context17, true, true);
                } else {
                    View h82Var2 = new h82(context17, b2);
                    h82Var2.setTag(-33024);
                    view5 = h82Var2;
                }
                return new mg9(view5);
            case 23:
                return a0(viewGroup, i);
            case 24:
                Context context18 = (Context) obj2;
                kta ktaVar = (kta) obj;
                if (i != 0) {
                    FrameLayout sn8Var = new sn8(context18, (byte) 13);
                    sn8Var.setWillNotDraw(false);
                    TextView textView8 = new TextView(context18);
                    ktaVar.n1 = textView8;
                    ane.X(textView8, yle.D5, ktaVar.K0);
                    ktaVar.n1.setTextSize(1, 14.0f);
                    ktaVar.n1.setGravity(17);
                    ktaVar.n1.setPadding(0, 0, 0, nm.M(8.0f));
                    sn8Var.addView(ktaVar.n1, euh.c(40.0f, -1));
                    frameLayout5 = sn8Var;
                } else {
                    frameLayout5 = new hta(54, ktaVar.K0, context18, false);
                }
                return new mg9(frameLayout5);
            case 25:
                pt ptVar = new pt((Activity) obj2, false);
                ptVar.setLayoutParams(new oh9(-1, nm.M(82.0f)));
                return new mg9(ptVar);
            case 26:
                return new mg9(new lpb((mpb) obj, ((mpb) obj2).getContext()));
            case 27:
                Context context19 = (Context) obj2;
                View yi3Var = i == 0 ? new yi3(context19, false) : new th6(context19);
                yi3Var.setLayoutParams(new oh9(-1, -2));
                return new mg9(yi3Var);
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                Context context20 = (Context) obj2;
                if (i == 0) {
                    nkeVar = new nke(context20);
                } else if (i == 2) {
                    nkeVar = twoStepVerificationActivity.d;
                    nm.F2(nkeVar);
                } else if (i != 3) {
                    nkeVar = i != 4 ? new fje(context20) : new tma(context20, (y69) null);
                } else {
                    nkeVar = twoStepVerificationActivity.n;
                    nm.F2(nkeVar);
                }
                mg9 mg9Var = new mg9(nkeVar);
                if (i == 2 || i == 3) {
                    mg9Var.q(false);
                }
                return mg9Var;
        }
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                p82 p82Var = (p82) obj;
                mr8 mr8Var = p82Var.C1;
                boolean z = p82Var.M;
                int i2 = ci9Var.f;
                View view = ci9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                ds8 ds8Var = (ds8) view;
                                ds8Var.setTag(1);
                                CharSequence charSequence = p82Var.h0;
                                ds8Var.o(charSequence != null ? charSequence : "", fj6.M0(2131754467, null), false);
                                ds8Var.setTag(null);
                                if (!z) {
                                    ds8Var.e.a(mr8Var.b(-3), false);
                                }
                                p82Var.x0(ci9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = ci9Var.b();
                            ds8 ds8Var2 = (ds8) view;
                            ds8Var2.setTag(1);
                            ds8Var2.a.a(p82Var.q0, false);
                            int i3 = b2 - p82Var.I0;
                            ds8Var2.o(p82Var.c0[i3], fj6.M0(z ? 2131743468 : 2131747306, null), true);
                            ds8Var2.setTag(null);
                            if (p82Var.z0 == b2) {
                                EditTextBoldCursor textView = ds8Var2.getTextView();
                                textView.requestFocus();
                                p82Var.d.v(textView);
                                p82Var.z0 = -1;
                            }
                            if (!z) {
                                ds8Var2.e.a(mr8Var.b(i3), false);
                            }
                            p82Var.x0(b2, view);
                            break;
                        }
                    } else {
                        ds8 ds8Var3 = (ds8) view;
                        ds8Var3.setTag(1);
                        CharSequence charSequence2 = p82Var.g0;
                        ds8Var3.o(charSequence2 != null ? charSequence2 : "", fj6.M0(2131745980, null), false);
                        ds8Var3.setTag(null);
                        ds8Var3.e.a(mr8Var.b(-2), false);
                        p82Var.x0(ci9Var.b(), view);
                        break;
                    }
                } else {
                    ds8 ds8Var4 = (ds8) view;
                    ds8Var4.setTag(1);
                    CharSequence charSequence3 = p82Var.f0;
                    ds8Var4.o(charSequence3 != null ? charSequence3 : "", fj6.M0(z ? 2131743466 : 2131745979, null), true);
                    ds8Var4.setTag(null);
                    p82Var.x0(ci9Var.b(), view);
                    break;
                }
                break;
            case 4:
                if (ci9Var.f == 3) {
                    tie tieVar = (tie) ci9Var.a;
                    int b3 = ci9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.I) {
                        if (b3 != dataSettingsActivity.H) {
                            if (b3 != dataSettingsActivity.J) {
                                if (b3 != dataSettingsActivity.K) {
                                    if (b3 != dataSettingsActivity.N) {
                                        if (b3 == dataSettingsActivity.O) {
                                            boolean z2 = apa.a;
                                            tieVar.setChecked(tuh.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = apa.a;
                                        tieVar.setChecked(tuh.e(2048));
                                        break;
                                    }
                                } else {
                                    tieVar.setChecked(apa.x0);
                                    break;
                                }
                            } else {
                                tieVar.setChecked(apa.w0);
                                break;
                            }
                        } else {
                            tieVar.setChecked(apa.v0);
                            break;
                        }
                    } else {
                        tieVar.setChecked(apa.y0);
                        break;
                    }
                }
                break;
            case 9:
                ci9Var.b();
                long G1 = dc7.G1(((z26) obj).v1);
                View view2 = ci9Var.a;
                if (!(view2 instanceof sj5)) {
                    qoa qoaVar = (qoa) view2;
                    qoaVar.b(G1 == qoaVar.getCurrentDialog(), false);
                    break;
                } else {
                    sj5 sj5Var = (sj5) view2;
                    Object object = sj5Var.getObject();
                    sj5Var.c(G1 == (object != null ? object instanceof bxb ? -((bxb) object).id : ((k2d) object).id : 0L), false);
                    break;
                }
            case 21:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (ci9Var.f == 3) {
                    tie tieVar2 = (tie) ci9Var.a;
                    int b4 = ci9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            tieVar2.setChecked(apa.W0);
                            break;
                        }
                    } else {
                        tieVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // gh9
    public final void z(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                p82 p82Var = (p82) this.e;
                int i = ci9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((ds8) ci9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (p82Var.a0) {
                            g82 g82Var = p82Var.R;
                            if (g82Var != null) {
                                g82Var.f();
                            }
                            p82Var.o0(true);
                        }
                        p82Var.v1 = null;
                        textView.clearFocus();
                        p82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ n82(Object obj, Object obj2, boolean z, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public /* synthetic */ n82(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public n82(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 21;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }

    public n82(SessionsActivity sessionsActivity, Context context) {
        this.c = (byte) 23;
        this.e = sessionsActivity;
        this.d = context;
        C(true);
    }
}
