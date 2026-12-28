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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m82 extends jf9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public m82(Context context) {
        this.c = (byte) 27;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        si3 si3Var = new si3();
        si3Var.a = ki6.M0(2131743620, null);
        si3Var.b = ki6.M0(2131743612, null);
        si3Var.c = (byte) 0;
        si3Var.d = (byte) 0;
        si3Var.e = true;
        si3Var.f = false;
        si3Var.g = (byte) 0;
        si3Var.h = currentTimeMillis;
        si3Var.i = false;
        si3Var.j = false;
        si3Var.k = 2;
        arrayList.add(si3Var);
        si3 si3Var2 = new si3();
        si3Var2.a = ki6.M0(2131743619, null);
        si3Var2.b = ki6.M0(2131743611, null);
        si3Var2.c = (byte) 1;
        si3Var2.d = (byte) 2;
        si3Var2.e = false;
        si3Var2.f = false;
        si3Var2.g = (byte) 0;
        si3Var2.h = currentTimeMillis - 3600;
        si3Var2.i = false;
        si3Var2.j = false;
        si3Var2.k = -1;
        arrayList.add(si3Var2);
        si3 si3Var3 = new si3();
        si3Var3.a = ki6.M0(2131743618, null);
        si3Var3.b = ki6.M0(2131743610, null);
        si3Var3.c = (byte) 2;
        si3Var3.d = (byte) 3;
        si3Var3.e = false;
        si3Var3.f = true;
        si3Var3.g = (byte) 0;
        si3Var3.h = currentTimeMillis - 7200;
        si3Var3.i = false;
        si3Var3.j = true;
        si3Var3.k = -1;
        arrayList.add(si3Var3);
        si3 si3Var4 = new si3();
        si3Var4.a = ki6.M0(2131743617, null);
        si3Var4.b = ki6.M0(2131743609, null);
        si3Var4.c = (byte) 3;
        si3Var4.d = (byte) 0;
        si3Var4.e = false;
        si3Var4.f = false;
        si3Var4.g = (byte) 2;
        si3Var4.h = currentTimeMillis - 10800;
        si3Var4.i = false;
        si3Var4.j = false;
        si3Var4.k = -1;
        arrayList.add(si3Var4);
        si3 si3Var5 = new si3();
        si3Var5.a = ki6.M0(2131743616, null);
        si3Var5.b = ki6.M0(2131743608, null);
        si3Var5.c = (byte) 4;
        si3Var5.d = (byte) 0;
        si3Var5.e = false;
        si3Var5.f = false;
        si3Var5.g = (byte) 1;
        si3Var5.h = currentTimeMillis - 14400;
        si3Var5.i = false;
        si3Var5.j = false;
        si3Var5.k = 2;
        arrayList.add(si3Var5);
        si3 si3Var6 = new si3();
        si3Var6.a = ki6.M0(2131743615, null);
        si3Var6.b = ki6.M0(2131743607, null);
        si3Var6.c = (byte) 5;
        si3Var6.d = (byte) 0;
        si3Var6.e = false;
        si3Var6.f = false;
        si3Var6.g = (byte) 0;
        si3Var6.h = currentTimeMillis - 18000;
        si3Var6.i = false;
        si3Var6.j = false;
        si3Var6.k = -1;
        arrayList.add(si3Var6);
        si3 si3Var7 = new si3();
        si3Var7.a = ki6.M0(2131743614, null);
        si3Var7.b = ki6.M0(2131743606, null);
        si3Var7.c = (byte) 6;
        si3Var7.d = (byte) 0;
        si3Var7.e = false;
        si3Var7.f = false;
        si3Var7.g = (byte) 0;
        si3Var7.h = currentTimeMillis - 21600;
        si3Var7.i = true;
        si3Var7.j = false;
        si3Var7.k = -1;
        arrayList.add(si3Var7);
        si3 si3Var8 = new si3();
        si3Var8.a = ki6.M0(2131743613, null);
        si3Var8.b = ki6.M0(2131743605, null);
        si3Var8.c = (byte) 0;
        si3Var8.d = (byte) 0;
        si3Var8.e = false;
        si3Var8.f = false;
        si3Var8.g = (byte) 0;
        si3Var8.h = currentTimeMillis - 25200;
        si3Var8.i = true;
        si3Var8.j = false;
        si3Var8.k = -1;
        arrayList.add(si3Var8);
    }

    private final void G(kg9 kg9Var, int i) {
        Activity activity = (Activity) this.d;
        xy0 xy0Var = (xy0) kg9Var.a;
        wl4 wl4Var = (wl4) this.e;
        ArrayList arrayList = wl4Var.u1;
        ArrayList arrayList2 = wl4Var.t1;
        if (i >= arrayList2.size()) {
            xy0Var.getImageView().setColorFilter((ColorFilter) null);
            Drawable drawable = activity.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
            ImageView imageView = xy0Var.getImageView();
            int i2 = aje.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cke.x(imageView, drawable, i2, null, mode);
            cke.x(xy0Var.getImageView(), drawable2, aje.e7, null, mode);
            vo2 vo2Var = new vo2(drawable, drawable2);
            cke.X(xy0Var.getTextView(), aje.k6, null);
            xy0Var.a(ki6.M0(2131751639, null), 0, vo2Var, false);
            return;
        }
        cke.s(xy0Var.getImageView(), aje.D5, null, PorterDuff.Mode.MULTIPLY);
        ni7 ni7Var = (ni7) arrayList2.get(i);
        cke.X(xy0Var.getTextView(), aje.d5, null);
        int i3 = ni7Var.g;
        int i4 = gj7.B5;
        int i5 = i3 & i4;
        boolean z = true;
        xy0Var.a(xa7.P5(nz3.m(ni7Var.b, xy0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), ni7Var.c, xy0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new js4(wl4Var.getContext(), i5 == 3 ? R.drawable.msg_openprofile : ((i3 & 64) == 0 || i5 != i4) ? i5 == 8 ? R.drawable.msg_channel : i5 == 4 ? R.drawable.msg_groups : i5 == 1 ? R.drawable.msg_contacts : i5 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, ni7Var.m), false);
        xy0Var.getTextView().setEmojiColor(aje.u0(aje.xi, wl4Var.K0));
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            if (!ni7Var.a(j5.a(wl4Var.a), ((Long) arrayList.get(i6)).longValue())) {
                z = false;
            }
        }
        xy0Var.setChecked(z);
    }

    private final void H(kg9 kg9Var, int i) {
        rj5 rj5Var = (rj5) this.e;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            rhe rheVar = (rhe) view;
            if (i == rj5Var.n) {
                rheVar.b(ki6.M0(2131751685, null), true);
                return;
            } else if (i == rj5Var.s) {
                rheVar.b(ki6.M0(2131745014, null), false);
                return;
            } else {
                if (i == rj5Var.r) {
                    rheVar.b(ki6.M0(2131745584, null), true);
                    return;
                }
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                sfe sfeVar = (sfe) view;
                xzb xzbVar = rj5Var.f;
                sfeVar.a.setText(xzbVar != null ? xzbVar.link : "error");
                sfeVar.setWillNotDraw(true);
                return;
            }
            return;
        }
        jge jgeVar = (jge) view;
        if (i == rj5Var.w) {
            jgeVar.setText("");
            return;
        }
        if (i == rj5Var.h) {
            tub O0 = rj5Var.getMessagesController().O0(Long.valueOf(rj5Var.d));
            if (!pe2.T(O0) || O0.megagroup) {
                jgeVar.setText(ki6.M0(2131748550, null));
            } else {
                jgeVar.setText(ki6.M0(2131752317, null));
            }
        }
    }

    private final void I(kg9 kg9Var, int i) {
        TLObject O0;
        String str;
        y26 y26Var = (y26) this.e;
        long G1 = xa7.G1((cic) y26Var.r1.get(i));
        int i2 = y26Var.a;
        if (G1 > 0) {
            O0 = gj7.w1(i2).b2(Long.valueOf(G1));
            str = ki6.M0(2131742794, null);
        } else {
            O0 = gj7.w1(i2).O0(Long.valueOf(-G1));
            str = null;
        }
        int i3 = y26Var.u1;
        View view = kg9Var.a;
        if (i3 == 0) {
            ((uma) view).c(G1, G1 == xa7.G1(y26Var.v1), null);
        } else {
            ((qj5) view).e(O0, null, str, i != b() - 1);
        }
    }

    private final void J(kg9 kg9Var, int i) {
        so6 so6Var = (so6) this.e;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            zl5 zl5Var = (zl5) view;
            if (i == 0) {
                zl5Var.setText(ki6.M0(2131754223, null));
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 3) {
                rhe rheVar = (rhe) view;
                if (i == so6Var.r) {
                    cke.X(rheVar.getTextView(), aje.j7, null);
                    rheVar.b(ki6.M0(2131748380, null), false);
                    return;
                }
                return;
            }
            if (i2 == 4) {
                jge jgeVar = (jge) view;
                if (i == so6Var.s) {
                    jgeVar.setText(ki6.M0(2131748381, null));
                    return;
                }
                return;
            }
            return;
        }
        ege egeVar = (ege) view;
        if (i == so6Var.c) {
            egeVar.b(R.drawable.msg_contact_add, ki6.M0(2131754461, null), ki6.M0(2131754460, null), true);
            return;
        }
        if (i == so6Var.d) {
            egeVar.b(R.drawable.msg_permissions, ki6.M0(2131745077, null), ki6.M0(2131745076, null), true);
            return;
        }
        if (i == so6Var.e) {
            egeVar.b(R.drawable.msg_clearcache, ki6.M0(2131752021, null), ki6.M0(2131752017, null), true);
        } else if (i == so6Var.f) {
            egeVar.b(R.drawable.msg_newphone, ki6.M0(2131752480, null), ki6.M0(2131752479, null), true);
        } else if (i == so6Var.h) {
            egeVar.b(R.drawable.msg_help, ki6.M0(2131751706, null), ki6.M0(2131751705, null), false);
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
    private final void K(kg9 kg9Var, int i) {
        xzb xzbVar;
        int i2;
        qzc qzcVar;
        Context context = (Context) this.d;
        xq6 xq6Var = (xq6) this.e;
        ArrayList arrayList = xq6Var.m0;
        long j = xq6Var.f;
        long j2 = xq6Var.n;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        boolean z = true;
        if (i3 == 1) {
            zl5 zl5Var = (zl5) view;
            if (i == xq6Var.s) {
                if (xq6Var.s0 && j == b6f.h(xq6Var.getAccountInstance().a).n) {
                    zl5Var.setText(ki6.M0(2131746155, null));
                    return;
                } else if (j == b6f.h(xq6Var.getAccountInstance().a).n) {
                    zl5Var.setText(ki6.M0(2131752334, null));
                    return;
                } else {
                    zl5Var.setText(ki6.M0(2131746885, null));
                    return;
                }
            }
            if (i == xq6Var.P) {
                zl5Var.setText(ki6.M0(2131745574, null));
                return;
            } else if (i == xq6Var.T) {
                zl5Var.setText(ki6.M0(2131748519, null));
                return;
            } else {
                if (i == xq6Var.W) {
                    zl5Var.setText(ki6.M0(2131748520, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            fc6 fc6Var = (fc6) view;
            fc6Var.setCanEdit(j == b6f.h(xq6Var.getAccountInstance().a).n);
            if (xq6Var.s0 && j == b6f.h(xq6Var.getAccountInstance().a).n) {
                if (xq6Var.d != null) {
                    fc6Var.setLink("https://t.me/" + pe2.K(xq6Var.c, false));
                    fc6Var.e(0, null, false);
                    fc6Var.b(true);
                    return;
                }
                return;
            }
            fc6Var.b(!xq6Var.t0);
            xzb xzbVar2 = xq6Var.e;
            if (xzbVar2 != null) {
                fc6Var.setLink(xzbVar2.link);
                fc6Var.c(xzbVar2, j2);
                return;
            } else {
                fc6Var.setLink(null);
                fc6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            a43 a43Var = (a43) view;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = aje.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            cke.x(a43Var, drawable, i4, null, mode);
            cke.x(a43Var, drawable2, aje.e7, null, mode);
            vo2 vo2Var = new vo2(drawable, drawable2);
            String M0 = ki6.M0(2131751636, null);
            boolean z2 = !arrayList.isEmpty();
            a43Var.a.l(M0, false);
            a43Var.b.setImageDrawable(vo2Var);
            a43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = xq6Var.H;
            if (i < i5 || i >= xq6Var.I) {
                xzbVar = (xzb) xq6Var.n0.get(i - xq6Var.L);
            } else {
                xzbVar = (xzb) arrayList.get(i - i5);
            }
            wq6 wq6Var = (wq6) view;
            wq6Var.b(xzbVar, i - xq6Var.H);
            wq6Var.L = z;
            return;
        }
        switch (i3) {
            case 9:
                jge jgeVar = (jge) view;
                vub P0 = xq6Var.getMessagesController().P0(j2);
                tub O0 = xq6Var.getMessagesController().O0(Long.valueOf(j2));
                if (P0 == null || !P0.paid_media_allowed || !pe2.V(O0)) {
                    jgeVar.setText(ki6.M0(2131752315, null));
                    break;
                } else {
                    jgeVar.setText(ki6.M0(2131752314, null));
                    break;
                }
                break;
            case 10:
                kq6 kq6Var = (kq6) view;
                if (i != xq6Var.U) {
                    uub uubVar = (uub) xq6Var.q0.get(i - xq6Var.Y);
                    qzc qzcVar2 = (qzc) xq6Var.o0.get(Long.valueOf(uubVar.admin_id));
                    int i6 = uubVar.invites_count;
                    if (i != xq6Var.Z - 1) {
                        i2 = i6;
                        qzcVar = qzcVar2;
                        if (qzcVar == null) {
                            kq6Var.c(qzcVar, hx2.m(0, qzcVar.first_name, qzcVar.last_name), ki6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        qzcVar = qzcVar2;
                    }
                } else {
                    qzcVar = xq6Var.getMessagesController().b2(Long.valueOf(j));
                    i2 = xq6Var.j0;
                }
                z = false;
                if (qzcVar == null) {
                }
                break;
            case 11:
                jge jgeVar2 = (jge) view;
                if (i == xq6Var.K) {
                    vub P02 = xq6Var.getMessagesController().P0(j2);
                    tub O02 = xq6Var.getMessagesController().O0(Long.valueOf(j2));
                    if (P02 == null || !P02.paid_media_allowed || !pe2.V(O02)) {
                        jgeVar2.setText(ki6.M0(2131752315, null));
                        break;
                    } else {
                        jgeVar2.setText(ki6.M0(2131752314, null));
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
    private final void L(kg9 kg9Var, int i) {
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
        int i31 = kg9Var.f;
        if (i31 == 0) {
            zl5 zl5Var = (zl5) kg9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                zl5Var.setText(ki6.M0(2131747474, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.I) {
                zl5Var.setText(ki6.M0(2131748861, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.O) {
                zl5Var.setText(ki6.M0(2131750808, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.Q) {
                zl5Var.setText(ki6.M0(2131747456, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.W) {
                zl5Var.setText(ki6.M0(2131745679, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.K) {
                zl5Var.setText(ki6.M0(2131742724, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.R) {
                zl5Var.setText(ki6.M0(2131753687, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    zl5Var.setText(ki6.M0(2131744892, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            xfe xfeVar = (xfe) kg9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = gj7.w1(i2).c4;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                xfeVar.f(ki6.M0(2131748857, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                xfeVar.f(ki6.M0(2131748856, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                xfeVar.f(ki6.M0(2131748858, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                xfeVar.g(ki6.M0(2131748860, null), ki6.M0(2131748859, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                xfeVar.f(ki6.M0(2131751713, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                xfeVar.f(ki6.M0(2131746792, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.T) {
                xfeVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                xfeVar.g(ki6.M0(2131747441, "NotificationsService"), ki6.M0(2131747438, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.O3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                xfeVar.g(ki6.M0(2131747440, "NotificationsServiceConnection"), ki6.M0(2131747439, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.P3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                xfeVar.f(ki6.M0(2131753685, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().V, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                xfeVar.f(ki6.M0(2131753686, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().W, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                xfeVar.f(ki6.M0(2131753684, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().X, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                xfeVar.f(ki6.M0(2131748855, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.L) {
                xfeVar.f(ki6.M0(2131743063, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                xfeVar.f(ki6.M0(2131754255, "AllAccounts"), gj7.h1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            ege egeVar = (ege) kg9Var.a;
            egeVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                egeVar.a(ki6.M0(2131745673, "ResetAllNotifications"), ki6.M0(2131743335, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    jge jgeVar = (jge) kg9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        jgeVar.setText(ki6.M0(2131744891, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            rhe rheVar = (rhe) kg9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = gj7.w1(i30).c4;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.M) {
                String string = sharedPreferences2.getString("CallsRingtone", ki6.M0(2131751522, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = ki6.M0(2131747720, "NoSound");
                }
                rheVar.c(ki6.M0(2131742686, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).a0, false);
                ((NotificationsSettingsActivity) this.e).a0 = false;
                return;
            }
            if (i != notificationsSettingsActivity4.L) {
                if (i == notificationsSettingsActivity4.U) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    rheVar.c(ki6.M0(2131745837, "RepeatNotifications"), i32 == 0 ? ki6.M0(2131745836, "RepeatNotificationsNever") : i32 < 60 ? ki6.G(i32, "Minutes", new Object[0]) : ki6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).b0, false);
                    ((NotificationsSettingsActivity) this.e).b0 = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                rheVar.c(ki6.M0(2131743063, "Vibrate"), ki6.M0(2131743062, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 1) {
                rheVar.c(ki6.M0(2131743063, "Vibrate"), ki6.M0(2131744922, "Short"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 2) {
                rheVar.c(ki6.M0(2131743063, "Vibrate"), ki6.M0(2131743061, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 3) {
                rheVar.c(ki6.M0(2131743063, "Vibrate"), ki6.M0(2131748362, "Long"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 4) {
                rheVar.c(ki6.M0(2131743063, "Vibrate"), ki6.M0(2131747386, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).Z, true);
            }
            ((NotificationsSettingsActivity) this.e).Z = false;
            return;
        }
        kx7 kx7Var = (kx7) kg9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = gj7.w1(i15).c4;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = ki6.M0(2131747443, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = ki6.M0(2131747497, null);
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
                        M0 = ki6.M0(2131747501, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = ki6.M0(2131747486, null);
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
                            sb.append(ki6.M0(2131747457, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(ki6.M0(2131747459, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = ki6.e1(i21);
                            sb.append(ki6.a0("NotificationsOffUntil", null, 2131747458, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(ki6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(ki6.M0(2131743710, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(ki6.M0(2131747459, "NotificationsOff"));
                        } else {
                            sb.append(ki6.M0(2131747457, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(ki6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(ki6.M0(2131747459, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(ki6.M0(2131747500, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(ki6.M0(2131747499, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                kx7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = ki6.M0(2131747472, null);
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
        kx7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.F(r7).X() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void M(kg9 kg9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = kg9Var.f;
        View view = kg9Var.a;
        boolean z = true;
        if (i9 == 0) {
            xfe xfeVar = (xfe) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                xfeVar.f(ki6.M0(2131743322, null), fna.B, false);
                return;
            }
            if (i == passcodeActivity.R) {
                xfeVar.f(ki6.M0(2131745403, null), fna.y, false);
                return;
            }
            if (i != passcodeActivity.O) {
                if (i == passcodeActivity.N) {
                    String M0 = ki6.M0(2131742608, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    xfeVar.f(M0, c.F(i3).Y(), false);
                    return;
                }
                return;
            }
            String M02 = ki6.M0(2131742609, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.F(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            xfeVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            rhe rheVar = (rhe) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                rheVar.b(ki6.M0(2131752487, null), true);
                if (fna.q.isEmpty()) {
                    int i10 = aje.y6;
                    rheVar.setTag(Integer.valueOf(i10));
                    cke.X(rheVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = aje.A6;
                    rheVar.setTag(Integer.valueOf(i11));
                    cke.X(rheVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = fna.w;
                rheVar.c(ki6.M0(2131753754, null), i12 == 0 ? ki6.a0("AutoLockDisabled", null, 2131753753, new Object[0]) : i12 < 3600 ? ki6.a0("AutoLockInTime", null, 2131753752, ki6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? ki6.a0("AutoLockInTime", null, 2131753752, ki6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : ki6.a0("AutoLockInTime", null, 2131753752, ki6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = aje.A6;
                rheVar.setTag(Integer.valueOf(i13));
                cke.X(rheVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                rheVar.b(ki6.M0(2131751356, null), false);
                int i14 = aje.k7;
                rheVar.setTag(Integer.valueOf(i14));
                cke.X(rheVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    m78 m78Var = (m78) view;
                    m78Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    m78Var.a.d();
                    return;
                }
                return;
            }
            zl5 zl5Var = (zl5) view;
            zl5Var.setHeight(46);
            if (i == passcodeActivity.Q) {
                zl5Var.setText(ki6.M0(2131745405, null));
                return;
            } else {
                if (i == passcodeActivity.M) {
                    zl5Var.setText(ki6.M0(2131742521, null));
                    return;
                }
                return;
            }
        }
        jge jgeVar = (jge) view;
        if (i == passcodeActivity.K) {
            jgeVar.setText(ki6.M0(2131747220, null));
            jgeVar.setBackground(null);
            jgeVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.L) {
            jgeVar.setText(ki6.M0(2131753751, null));
            jgeVar.getTextView().setGravity(ki6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            jgeVar.setText(ki6.M0(2131742520, null));
            jgeVar.getTextView().setGravity(ki6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.S) {
            jgeVar.setText(ki6.M0(2131745404, null));
            jgeVar.getTextView().setGravity(ki6.a0 ? 5 : 3);
        }
    }

    private final void N(kg9 kg9Var, int i) {
        kh8 kh8Var = (kh8) this.e;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                tg8 tg8Var = (tg8) view;
                tg8Var.setTag(Integer.valueOf(i));
                if (i == kh8Var.H) {
                    tg8Var.a(kh8Var.R, ki6.M0(2131743561, null));
                    return;
                } else {
                    if (i == kh8Var.I) {
                        tg8Var.a(kh8Var.S, ki6.M0(2131743562, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ug8 ug8Var = (ug8) view;
        ug8Var.setTag(Integer.valueOf(i));
        if (i == kh8Var.b) {
            ug8Var.a(ki6.M0(2131751049, null), 0, kh8Var.K);
            return;
        }
        if (i == kh8Var.r) {
            ug8Var.a(ki6.M0(2131748944, null), -100, kh8Var.T);
            return;
        }
        if (i == kh8Var.d) {
            ug8Var.a(ki6.M0(2131751692, null), -100, kh8Var.M);
            return;
        }
        if (i == kh8Var.c) {
            ug8Var.a(ki6.M0(2131750780, null), -100, kh8Var.L);
            return;
        }
        if (i == kh8Var.f) {
            ug8Var.a(ki6.M0(2131742295, null), -100, kh8Var.N);
            return;
        }
        if (i == kh8Var.e) {
            ug8Var.a(ki6.M0(2131745509, null), -100, kh8Var.O);
            return;
        }
        if (i == kh8Var.w) {
            ug8Var.a(ki6.M0(2131742970, null), 0, kh8Var.V);
            return;
        }
        if (i == kh8Var.s) {
            ug8Var.a(ki6.M0(2131745021, null), -100, kh8Var.U);
            return;
        }
        if (i == kh8Var.x) {
            ug8Var.a(ki6.M0(2131749183, null), 0, kh8Var.W);
            return;
        }
        if (i == kh8Var.y) {
            ug8Var.a(ki6.M0(2131744923, null), 0, kh8Var.b0);
        } else if (i == kh8Var.h) {
            ug8Var.a(ki6.M0(2131750769, null), 0, kh8Var.P);
        } else if (i == kh8Var.n) {
            ug8Var.a(ki6.M0(2131744820, null), 0, kh8Var.Q);
        }
    }

    private final void O(kg9 kg9Var, int i) {
        boolean S0;
        sh8 sh8Var = (sh8) this.e;
        lu6 lu6Var = sh8Var.N;
        ArrayList arrayList = sh8Var.n;
        ArrayList arrayList2 = sh8Var.c;
        HashMap hashMap = sh8Var.b;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            lg8 lg8Var = (lg8) view;
            lg8Var.setItemSize(sh8Var.V);
            lg8Var.setUnderColor(aje.v0(null, sh8Var.y0, false));
            cg0 imageView = lg8Var.getImageView();
            lg8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (lu6Var != null) {
                uu6 uu6Var = (uu6) lu6Var.e.get(i);
                lg8Var.h(uu6Var, arrayList2.size() > 1, true, false, false);
                int i3 = uu6Var.C;
                lg8Var.e(sh8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                S0 = PhotoViewer.S0(uu6Var.I);
            } else {
                yu6 yu6Var = (yu6) sh8Var.f.get(i);
                lg8Var.i(yu6Var);
                lg8Var.getVideoInfoContainer().setVisibility(4);
                lg8Var.e(sh8Var.e ? arrayList2.indexOf(yu6Var.B) : -1, hashMap.containsKey(yu6Var.B), false);
                S0 = PhotoViewer.S0(yu6Var.g());
            }
            imageView.getImageReceiver().t0(!S0, true);
            lg8Var.getCheckBox().setVisibility((sh8Var.X != 0 || S0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = sh8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            uu6 uu6Var2 = (uu6) lu6Var.e.get(i);
            hna hnaVar = (hna) view;
            hnaVar.setPhotoEntry(uu6Var2);
            hnaVar.b(hashMap.containsKey(Integer.valueOf(uu6Var2.C)), false);
            hnaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            tfe tfeVar = (tfe) view;
            if (i < arrayList.size()) {
                tfeVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                tfeVar.o(R.drawable.msg_clear_recent, ki6.M0(2131751990, null), false);
            }
        }
    }

    private final void P(kg9 kg9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        xh8 xh8Var = (xh8) kg9Var.a;
        int M = nm.M(85.0f);
        int M2 = i != 0 ? nm.M(6.0f) : 0;
        xh8Var.f = M;
        ji2 ji2Var = xh8Var.c;
        cg0 cg0Var = xh8Var.a;
        wh8 wh8Var = xh8Var.e;
        xh8Var.h = M2;
        ((FrameLayout.LayoutParams) xh8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) cg0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) wh8Var.getLayoutParams()).rightMargin = M2;
        cg0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof uu6)) {
            if (obj instanceof yu6) {
                yu6 yu6Var = (yu6) obj;
                xh8Var.setTag(yu6Var);
                xh8Var.setImage(yu6Var);
                wh8Var.setVisibility(4);
                ji2Var.a.f(-1, true, false);
                ji2Var.setVisibility(0);
                return;
            }
            return;
        }
        uu6 uu6Var = (uu6) obj;
        int i2 = uu6Var.C;
        xh8Var.setTag(uu6Var);
        wh8Var.setVisibility(4);
        String str = uu6Var.c;
        if (str != null) {
            cg0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (uu6Var.I != null) {
            cg0Var.s(uu6Var.J, uu6Var.K, true);
            if (!uu6Var.b || uu6Var.d()) {
                StringBuilder m = emb.m(i2, "thumb://", ":");
                m.append(uu6Var.I);
                cg0Var.p(m.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                wh8Var.setVisibility(0);
                xh8Var.d.setText(nm.h0(uu6Var.E, false, false));
                cg0Var.p("vthumb://" + i2 + ":" + uu6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            cg0Var.setImageResource(R.drawable.nophotos);
        }
        ji2Var.a.f(-1, true, false);
        ji2Var.setVisibility(0);
    }

    private final void Q(kg9 kg9Var, int i) {
        ru8 ru8Var = (ru8) kg9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = ((fu8) this.e).n;
        ru8Var.a((hu8) premiumPreviewFragment.d.get(i), i != b() - 1);
        ru8Var.c(premiumPreviewFragment.e == i, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void R(kg9 kg9Var, int i) {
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
        int i31 = kg9Var.f;
        byte b = 16;
        String str7 = null;
        boolean z5 = false;
        if (i31 == 0) {
            boolean z6 = kg9Var.a.getTag() != null && ((Integer) kg9Var.a.getTag()).intValue() == i;
            kg9Var.a.setTag(Integer.valueOf(i));
            rhe rheVar = (rhe) kg9Var.a;
            rheVar.setBetterLayout(true);
            i2 = ((PrivacySettingsActivity) this.e).webSessionsRow;
            if (i == i2) {
                rheVar.b(ki6.M0(2131742257, "WebSessionsTitle"), false);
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
                    rheVar.c(ki6.M0(2131746356, "PrivacyPhone"), str7, false, true);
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
                        rheVar.c(ki6.M0(2131746381, "PrivacyLastSeen"), str7, false, true);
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
                            rheVar.c(ki6.M0(2131746383, null), I04, false, false);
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
                                rheVar.c(ki6.M0(2131752539, "Calls"), str7, false, true);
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
                                    rheVar.c(ki6.M0(2131746343, "PrivacyProfilePhoto"), str7, false, true);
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
                                        rheVar.c(ki6.M0(2131746433, "PrivacyBio"), str7, false, true);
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
                                            rheVar.c(ki6.M0(2131746370, null), I03, false, true);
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
                                                rheVar.c(ki6.M0(2131746426, null), I02, false, true);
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
                                                    rheVar.c(ki6.M0(2131746395, null), I0, false, true);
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
                                                        rheVar.c(ki6.M0(2131746403, "PrivacyForwards"), str7, false, true);
                                                    } else {
                                                        i12 = privacySettingsActivity9.voicesRow;
                                                        PrivacySettingsActivity privacySettingsActivity10 = (PrivacySettingsActivity) this.e;
                                                        int i32 = 2131747318;
                                                        if (i == i12) {
                                                            if (privacySettingsActivity10.getContactsController().t(8)) {
                                                                M0 = null;
                                                                z2 = true;
                                                                b = 30;
                                                            } else {
                                                                M0 = !((PrivacySettingsActivity) this.e).getUserConfig().p() ? ki6.M0(2131747318, null) : PrivacySettingsActivity.I0(((PrivacySettingsActivity) this.e).getAccountInstance(), 8);
                                                                z2 = false;
                                                            }
                                                            SpannableStringBuilder H0 = ((PrivacySettingsActivity) this.e).H0(ki6.M0(2131746324, null));
                                                            i19 = ((PrivacySettingsActivity) this.e).noncontactsRow;
                                                            rheVar.c(H0, M0, false, i19 != -1);
                                                            cke.s(rheVar.getValueImageView(), aje.g6, null, PorterDuff.Mode.MULTIPLY);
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
                                                                String M02 = ki6.M0(i32, null);
                                                                CharSequence H02 = (!((PrivacySettingsActivity) this.e).getMessagesController().r4.D2.f || ((PrivacySettingsActivity) this.e).getMessagesController().r4.a2.f) ? ((PrivacySettingsActivity) this.e).H0(ki6.M0(2131746376, null)) : ki6.M0(2131746376, null);
                                                                i18 = ((PrivacySettingsActivity) this.e).musicRow;
                                                                rheVar.c(H02, M02, false, i18 != -1);
                                                            } else if (i == privacySettingsActivity11.K) {
                                                                rheVar.b(ki6.M0(2131743686, "TelegramPassport"), true);
                                                            } else {
                                                                i14 = privacySettingsActivity11.deleteAccountRow;
                                                                PrivacySettingsActivity privacySettingsActivity12 = (PrivacySettingsActivity) this.e;
                                                                if (i == i14) {
                                                                    if (privacySettingsActivity12.getContactsController().K != 2) {
                                                                        z = true;
                                                                    } else {
                                                                        int i33 = ((PrivacySettingsActivity) this.e).getContactsController().L;
                                                                        str7 = i33 <= 182 ? ki6.G(i33 / 30, "Months", new Object[0]) : i33 == 365 ? ki6.G(12, "Months", new Object[0]) : i33 == 548 ? ki6.G(18, "Months", new Object[0]) : i33 == 730 ? ki6.G(24, "Months", new Object[0]) : i33 > 30 ? ki6.G((int) Math.round(i33 / 30.0d), "Months", new Object[0]) : ki6.G(i33, "Days", new Object[0]);
                                                                        z = false;
                                                                    }
                                                                    rheVar.c(ki6.M0(2131751518, "DeleteAccountIfAwayFor3"), str7, ((PrivacySettingsActivity) this.e).U, false);
                                                                    ((PrivacySettingsActivity) this.e).U = false;
                                                                } else {
                                                                    i15 = privacySettingsActivity12.paymentsClearRow;
                                                                    if (i == i15) {
                                                                        rheVar.b(ki6.M0(2131746363, "PrivacyPaymentsClear"), true);
                                                                    } else {
                                                                        PrivacySettingsActivity privacySettingsActivity13 = (PrivacySettingsActivity) this.e;
                                                                        if (i == privacySettingsActivity13.L) {
                                                                            rheVar.b(ki6.M0(2131746428, null), true);
                                                                        } else {
                                                                            i16 = privacySettingsActivity13.secretMapRow;
                                                                            if (i == i16) {
                                                                                int i34 = fna.j0;
                                                                                rheVar.c(ki6.M0(2131748328, "MapPreviewProvider"), i34 != 0 ? i34 != 1 ? i34 != 2 ? ki6.M0(2131748323, "MapPreviewProviderYandex") : ki6.M0(2131748326, "MapPreviewProviderNobody") : ki6.M0(2131748327, "MapPreviewProviderGoogle") : ki6.M0(2131748325, "MapPreviewProviderTelegram"), ((PrivacySettingsActivity) this.e).V, true);
                                                                                ((PrivacySettingsActivity) this.e).V = false;
                                                                            } else {
                                                                                i17 = ((PrivacySettingsActivity) this.e).contactsDeleteRow;
                                                                                if (i == i17) {
                                                                                    rheVar.b(ki6.M0(2131743745, "SyncContactsDelete"), true);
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
            rheVar.r = z5;
            rheVar.H = b;
            if (z6) {
                rheVar.I = true;
            } else {
                rheVar.y = z5 ? 1.0f : 0.0f;
            }
            rheVar.invalidate();
            return;
        }
        if (i31 == 1) {
            jge jgeVar = (jge) kg9Var.a;
            PrivacySettingsActivity privacySettingsActivity14 = (PrivacySettingsActivity) this.e;
            if (i == privacySettingsActivity14.I) {
                jgeVar.setText(ki6.M0(2131751520, "DeleteAccountHelp"));
                return;
            }
            if (i == privacySettingsActivity14.r) {
                jgeVar.setText(ki6.M0(2131749023, "GroupsAndChannelsHelp"));
                return;
            }
            if (i == privacySettingsActivity14.w) {
                jgeVar.setText(ki6.M0(2131745108, "SessionsSettingsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.R) {
                jgeVar.setText(ki6.M0(2131745245, "SecretWebPageInfo"));
                return;
            }
            if (i == privacySettingsActivity14.M) {
                jgeVar.setText(ki6.M0(2131746415, "PrivacyBotsInfo"));
                return;
            }
            if (i == privacySettingsActivity14.h) {
                jgeVar.setText(ki6.M0(2131746382, null));
                return;
            } else if (i == privacySettingsActivity14.P) {
                jgeVar.setText(ki6.M0(2131743859, "SuggestContactsInfo"));
                return;
            } else {
                if (i == privacySettingsActivity14.y) {
                    jgeVar.setText(ki6.M0(2131754123, "ArchiveAndMuteInfo"));
                    return;
                }
                return;
            }
        }
        if (i31 == 2) {
            zl5 zl5Var = (zl5) kg9Var.a;
            PrivacySettingsActivity privacySettingsActivity15 = (PrivacySettingsActivity) this.e;
            if (i == privacySettingsActivity15.f) {
                zl5Var.setText(ki6.M0(2131746335, "PrivacyTitle"));
                return;
            }
            if (i == 0) {
                zl5Var.setText(ki6.M0(2131745238, "SecurityTitle"));
                return;
            }
            if (i == privacySettingsActivity15.H) {
                zl5Var.setText(ki6.M0(2131751441, "DeleteMyAccount"));
                return;
            }
            if (i == privacySettingsActivity15.Q) {
                zl5Var.setText(ki6.M0(2131745257, "SecretChat"));
                return;
            }
            if (i == privacySettingsActivity15.J) {
                zl5Var.setText(ki6.M0(2131746416, "PrivacyBots"));
                return;
            } else if (i == privacySettingsActivity15.O) {
                zl5Var.setText(ki6.M0(2131751703, "Contacts"));
                return;
            } else {
                if (i == privacySettingsActivity15.x) {
                    zl5Var.setText(ki6.M0(2131747919, "NewChatsFromNonContacts"));
                    return;
                }
                return;
            }
        }
        if (i31 == 3) {
            xfe xfeVar = (xfe) kg9Var.a;
            i20 = ((PrivacySettingsActivity) this.e).secretWebpageRow;
            if (i == i20) {
                xfeVar.f(ki6.M0(2131745246, "SecretWebPage"), ((PrivacySettingsActivity) this.e).getMessagesController().E2 == 1, false);
                return;
            }
            i21 = ((PrivacySettingsActivity) this.e).contactsSyncRow;
            if (i == i21) {
                xfeVar.f(ki6.M0(2131743747, "SyncContacts"), ((PrivacySettingsActivity) this.e).X, true);
                return;
            }
            i22 = ((PrivacySettingsActivity) this.e).contactsSuggestRow;
            if (i == i22) {
                xfeVar.f(ki6.M0(2131743861, "SuggestContacts"), ((PrivacySettingsActivity) this.e).Z, false);
                return;
            }
            i23 = ((PrivacySettingsActivity) this.e).newChatsRow;
            if (i == i23) {
                xfeVar.f(ki6.M0(2131754124, "ArchiveAndMute"), ((PrivacySettingsActivity) this.e).a0, false);
                return;
            }
            return;
        }
        if (i31 == 5) {
            View view = kg9Var.a;
            tfe tfeVar = (tfe) view;
            boolean z7 = view.getTag() != null && ((Integer) kg9Var.a.getTag()).intValue() == i;
            kg9Var.a.setTag(Integer.valueOf(i));
            tfeVar.setPrioritizeTitleOverValue(false);
            i24 = ((PrivacySettingsActivity) this.e).autoDeleteMesages;
            PrivacySettingsActivity privacySettingsActivity16 = (PrivacySettingsActivity) this.e;
            if (i == i24) {
                int i35 = privacySettingsActivity16.getUserConfig().t0;
                if (i35 == -1) {
                    c0 = null;
                    z5 = true;
                } else {
                    c0 = i35 > 0 ? ki6.c0(i35 * 60) : ki6.M0(2131747004, "PasswordOff");
                }
                tfeVar.u(ki6.M0(2131753804, "AutoDeleteMessages"), c0, true, R.drawable.msg2_autodelete, true);
            } else {
                String str8 = "";
                if (i == privacySettingsActivity16.s) {
                    if (privacySettingsActivity16.e0.q0() != 0) {
                        str6 = String.format(ki6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).e0.q0()));
                    } else if (((PrivacySettingsActivity) this.e).getMessagesController().a == 0) {
                        z5 = true;
                        str6 = str8;
                    } else {
                        str6 = String.format(ki6.D0().y, "%d", Integer.valueOf(((PrivacySettingsActivity) this.e).getMessagesController().a));
                    }
                    ((PrivacySettingsActivity) this.e).getMessagesController().a = ((PrivacySettingsActivity) this.e).e0.q0();
                    tfeVar.u(ki6.M0(2131745107, null), str6, true, R.drawable.msg2_devices, false);
                } else {
                    i25 = privacySettingsActivity16.emailLoginRow;
                    PrivacySettingsActivity privacySettingsActivity17 = (PrivacySettingsActivity) this.e;
                    if (i == i25) {
                        p3d p3dVar = privacySettingsActivity17.d;
                        if (p3dVar == null) {
                            z4 = true;
                            str5 = str8;
                        } else {
                            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(p3dVar.login_email_pattern);
                            int indexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.indexOf(42);
                            int lastIndexOf = ((PrivacySettingsActivity) this.e).d.login_email_pattern.lastIndexOf(42);
                            if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                                she sheVar = new she();
                                sheVar.a |= 256;
                                sheVar.b = indexOf;
                                int i36 = lastIndexOf + 1;
                                sheVar.c = i36;
                                valueOf.setSpan(new the(sheVar, 0), indexOf, i36, 0);
                            }
                            z4 = false;
                            str5 = valueOf;
                        }
                        tfeVar.setPrioritizeTitleOverValue(true);
                        String M03 = ki6.M0(2131751125, null);
                        tfeVar.y = tfeVar.getDefaultImageLeft();
                        tfeVar.s = tfeVar.c(false);
                        hua huaVar = tfeVar.a;
                        huaVar.l(M03, false);
                        huaVar.i(null);
                        hua huaVar2 = tfeVar.d;
                        huaVar2.setVisibility(0);
                        huaVar2.l(str5, false);
                        tfeVar.c.setVisibility(8);
                        tfeVar.h.setVisibility(8);
                        sa9 sa9Var = tfeVar.e;
                        sa9Var.setVisibility(0);
                        sa9Var.setTranslationX(0.0f);
                        sa9Var.setTranslationY(0.0f);
                        sa9Var.setPadding(0, nm.M(7.0f), 0, 0);
                        sa9Var.setImageResource(R.drawable.msg2_email);
                        tfeVar.r = true;
                        tfeVar.setWillNotDraw(false);
                        Switch r1 = tfeVar.f;
                        if (r1 != null) {
                            r1.setVisibility(8);
                        }
                        an anVar = tfeVar.P;
                        if (anVar != null) {
                            anVar.g(null, false);
                        }
                        z5 = z4;
                    } else {
                        i26 = privacySettingsActivity17.passwordRow;
                        PrivacySettingsActivity privacySettingsActivity18 = (PrivacySettingsActivity) this.e;
                        if (i == i26) {
                            p3d p3dVar2 = privacySettingsActivity18.d;
                            int i37 = R.drawable.menu_2sv;
                            if (p3dVar2 == null) {
                                i30 = R.drawable.menu_2sv;
                                z5 = true;
                                str4 = str8;
                            } else {
                                if (p3dVar2.has_password) {
                                    String M04 = ki6.M0(2131747003, null);
                                    i37 = R.drawable.menu_2sv_on;
                                    str3 = M04;
                                } else {
                                    str3 = ki6.M0(2131747004, null);
                                }
                                i30 = i37;
                                str4 = str3;
                            }
                            tfeVar.u(ki6.M0(2131743387, null), str4, true, i30, true);
                        } else {
                            i27 = privacySettingsActivity18.passkeysRow;
                            PrivacySettingsActivity privacySettingsActivity19 = (PrivacySettingsActivity) this.e;
                            if (i == i27) {
                                ArrayList arrayList = privacySettingsActivity19.e;
                                if (arrayList == null) {
                                    z5 = true;
                                    str2 = str8;
                                } else if (arrayList.size() == 1 && tfeVar.c.getPaint().measureText(((uhc) ((PrivacySettingsActivity) this.e).e.get(0)).name) < nm.q.x / 3.0f) {
                                    str2 = ((uhc) ((PrivacySettingsActivity) this.e).e.get(0)).name;
                                } else if (((PrivacySettingsActivity) this.e).e.size() > 0) {
                                    str2 = ((PrivacySettingsActivity) this.e).e.size() + "";
                                } else {
                                    str2 = ki6.M0(2131747004, null);
                                }
                                tfeVar.u(ki6.M0(2131747216, null), str2, true, R.drawable.msg2_permissions, true);
                            } else {
                                i28 = privacySettingsActivity19.passcodeRow;
                                if (i == i28) {
                                    tfeVar.u(ki6.M0(2131747222, null), fna.q.length() != 0 ? ki6.M0(2131747003, null) : ki6.M0(2131747004, null), true, R.drawable.msg2_secret, true);
                                } else {
                                    i29 = ((PrivacySettingsActivity) this.e).blockedRow;
                                    if (i == i29) {
                                        int i38 = ((PrivacySettingsActivity) this.e).getMessagesController().D0;
                                        if (i38 == 0) {
                                            str = ki6.M0(2131753636, "BlockedEmpty");
                                        } else if (i38 > 0) {
                                            str = String.format(ki6.D0().y, "%d", Integer.valueOf(i38));
                                        } else {
                                            z5 = true;
                                            str = str8;
                                        }
                                        tfeVar.u(ki6.M0(2131753635, "BlockedUsers"), str, true, R.drawable.msg2_block2, true);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            tfeVar.h(16, z5, z7);
        }
    }

    private final void S(kg9 kg9Var, int i) {
        String M0;
        gw8 gw8Var = (gw8) this.e;
        boolean z = gw8Var.H;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 0) {
            kq6 kq6Var = (kq6) view;
            if (!z) {
                throw null;
            }
            long keyAt = gw8Var.getMessagesController().C0.keyAt(i - gw8Var.r);
            kq6Var.setTag(Long.valueOf(keyAt));
            if (keyAt <= 0) {
                tub O0 = gw8Var.getMessagesController().O0(Long.valueOf(-keyAt));
                if (O0 != null) {
                    int i3 = O0.participants_count;
                    kq6Var.c(O0, null, i3 != 0 ? ki6.G(i3, "Members", new Object[0]) : O0.has_geo ? ki6.M0(2131748281, null) : !pe2.t0(O0) ? ki6.M0(2131748280, null) : ki6.M0(2131748277, null), i != gw8Var.s - 1);
                    return;
                }
                return;
            }
            qzc b2 = gw8Var.getMessagesController().b2(Long.valueOf(keyAt));
            if (b2 != null) {
                if (b2.bot) {
                    M0 = ki6.M0(2131753111, null).substring(0, 1).toUpperCase() + ki6.M0(2131753111, null).substring(1);
                } else {
                    String str = b2.phone;
                    M0 = (str == null || str.length() == 0) ? ki6.M0(2131747397, null) : emb.l(new StringBuilder("+"), b2.phone, sf8.g());
                }
                kq6Var.c(b2, null, M0, i != gw8Var.s - 1);
                return;
            }
            return;
        }
        if (i2 == 1) {
            jge jgeVar = (jge) view;
            if (i != gw8Var.h) {
                if (i == gw8Var.w) {
                    jgeVar.setFixedSize(12);
                    jgeVar.setText("");
                    return;
                }
                return;
            }
            if (z) {
                jgeVar.setFixedSize(0);
                jgeVar.setText(ki6.M0(2131753631, null));
                return;
            } else {
                jgeVar.setFixedSize(8);
                jgeVar.setText(null);
                return;
            }
        }
        if (i2 == 2) {
            gq6 gq6Var = (gq6) view;
            gq6Var.a(aje.p6, aje.o6);
            if (z) {
                gq6Var.b(R.drawable.msg_contact_add, 5, ki6.M0(2131753646, null), false);
                return;
            } else {
                ki6.M0(2131746434, null);
                throw null;
            }
        }
        if (i2 == 3) {
            zl5 zl5Var = (zl5) view;
            if (i == gw8Var.n) {
                if (z) {
                    zl5Var.setText(ki6.G(gw8Var.getMessagesController().D0, "BlockedUsersCount", new Object[0]));
                } else {
                    zl5Var.setText(ki6.M0(2131746406, null));
                }
            }
        }
    }

    private final void T(kg9 kg9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i4 = kg9Var.f;
        View view = kg9Var.a;
        switch (i4) {
            case 1:
                rhe rheVar = (rhe) view;
                cke.X(rheVar.getTextView(), aje.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    rheVar.b(ki6.M0(2131754384, null), proxyListActivity.H != -1);
                    break;
                } else if (i == proxyListActivity.H) {
                    cke.X(rheVar.getTextView(), aje.j7, null);
                    rheVar.b(ki6.M0(2131751503, null), false);
                    break;
                }
                break;
            case 2:
                zl5 zl5Var = (zl5) view;
                if (i == proxyListActivity.h) {
                    zl5Var.setText(ki6.M0(2131746169, null));
                    break;
                }
                break;
            case 3:
                xfe xfeVar = (xfe) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    xfeVar.f(ki6.M0(2131743232, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    xfeVar.f(ki6.M0(2131743234, null), fna.W0, true);
                    break;
                }
                break;
            case 4:
                jge jgeVar = (jge) view;
                if (i == proxyListActivity.y) {
                    jgeVar.setText(ki6.M0(2131746167, null));
                    break;
                }
                break;
            case 5:
                w59 w59Var = (w59) view;
                ena enaVar = (ena) arrayList2.get(i - proxyListActivity.n);
                w59Var.setProxy(enaVar);
                w59Var.setChecked(fna.x1 == enaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                w59Var.h = contains;
                w59Var.f.a(contains, false);
                w59Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    cva cvaVar = (cva) view;
                    ArrayList arrayList3 = new ArrayList(x59.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = ki6.a0(null, null, 2131746166, arrayList3.get(i5));
                    }
                    cvaVar.setCallback(new q78((byte) 19));
                    cvaVar.b(fna.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void U(kg9 kg9Var, int i) {
        int i2;
        int i3;
        zc9 zc9Var = (zc9) this.e;
        if (d(i) != 1) {
            return;
        }
        zc0 zc0Var = (zc0) kg9Var.a;
        dqb dqbVar = (dqb) zc9Var.getMediaDataController().h.get(i - zc9Var.d);
        String str = dqbVar.reaction;
        i2 = ((e) zc9Var).currentAccount;
        boolean contains = str.contains(sy6.e0(i2).T());
        i3 = ((e) zc9Var).currentAccount;
        zc0Var.a(dqbVar, contains, i3);
    }

    private final void V(kg9 kg9Var, int i) {
        int i2;
        int i3 = kg9Var.f;
        if (i3 == 0) {
            tfe tfeVar = (tfe) kg9Var.a;
            i2 = ((SessionsActivity) this.e).terminateAllSessionsRow;
            if (i != i2) {
                if (i == ((SessionsActivity) this.e).T) {
                    int i4 = aje.k6;
                    tfeVar.g(i4, i4);
                    tfeVar.setTag(Integer.valueOf(i4));
                    tfeVar.o(R.drawable.msg_qrcode, ki6.M0(2131753848, null), !((SessionsActivity) this.e).d.isEmpty());
                    return;
                }
                return;
            }
            int i5 = aje.j7;
            tfeVar.g(i5, i5);
            tfeVar.setTag(Integer.valueOf(i5));
            if (((SessionsActivity) this.e).w) {
                tfeVar.o(R.drawable.msg_block2, ki6.M0(2131743656, null), false);
                return;
            } else {
                tfeVar.o(R.drawable.msg_block2, ki6.M0(2131743657, null), false);
                return;
            }
        }
        if (i3 == 1) {
            jge jgeVar = (jge) kg9Var.a;
            jgeVar.setFixedSize(0);
            SessionsActivity sessionsActivity = (SessionsActivity) this.e;
            if (i == sessionsActivity.H) {
                if (sessionsActivity.w) {
                    jgeVar.setText(ki6.M0(2131751996, null));
                    return;
                } else {
                    jgeVar.setText(ki6.M0(2131751997, null));
                    return;
                }
            }
            if (i == sessionsActivity.R) {
                if (sessionsActivity.w) {
                    jgeVar.setText(ki6.M0(2131743652, null));
                    return;
                } else if (sessionsActivity.d.isEmpty()) {
                    jgeVar.setText("");
                    return;
                } else {
                    jgeVar.setText(ki6.M0(2131745110, null));
                    return;
                }
            }
            if (i == sessionsActivity.L) {
                jgeVar.setText(ki6.M0(2131748377, null));
                return;
            } else {
                if (i == sessionsActivity.U || i == sessionsActivity.X || i == sessionsActivity.S) {
                    jgeVar.setText("");
                    jgeVar.setFixedSize(12);
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            zl5 zl5Var = (zl5) kg9Var.a;
            SessionsActivity sessionsActivity2 = (SessionsActivity) this.e;
            if (i == sessionsActivity2.x) {
                zl5Var.setText(ki6.M0(2131751616, null));
                return;
            }
            if (i == sessionsActivity2.M) {
                if (sessionsActivity2.w) {
                    zl5Var.setText(ki6.M0(2131747328, null));
                    return;
                } else {
                    zl5Var.setText(ki6.M0(2131747331, null));
                    return;
                }
            }
            if (i == sessionsActivity2.I) {
                zl5Var.setText(ki6.M0(2131748378, null));
                return;
            } else {
                if (i == sessionsActivity2.W) {
                    zl5Var.setText(ki6.M0(2131743655, null));
                    return;
                }
                return;
            }
        }
        if (i3 != 5) {
            View view = kg9Var.a;
            if (i3 == 6) {
                rhe rheVar = (rhe) view;
                int i6 = ((SessionsActivity) this.e).s;
                rheVar.c(ki6.M0(2131748914, null), (i6 <= 30 || i6 > 183) ? i6 == 365 ? ki6.G(i6 / 365, "Years", new Object[0]) : ki6.G(i6 / 7, "Weeks", new Object[0]) : ki6.G(i6 / 30, "Months", new Object[0]), true, false);
                return;
            }
            mha mhaVar = (mha) view;
            SessionsActivity sessionsActivity3 = (SessionsActivity) this.e;
            if (i != sessionsActivity3.y) {
                int i7 = sessionsActivity3.N;
                if (i >= i7 && i < sessionsActivity3.O) {
                    mhaVar.c((TLObject) sessionsActivity3.d.get(i - i7), i != ((SessionsActivity) this.e).O - 1);
                    return;
                }
                int i8 = sessionsActivity3.P;
                if (i < i8 || i >= sessionsActivity3.Q) {
                    int i9 = sessionsActivity3.J;
                    if (i < i9 || i >= sessionsActivity3.K) {
                        return;
                    }
                    mhaVar.c((TLObject) sessionsActivity3.e.get(i - i9), i != ((SessionsActivity) this.e).K - 1);
                    return;
                }
                int i10 = i - i8;
                ArrayList arrayList = sessionsActivity3.f;
                if (arrayList == null || i10 < 0 || i10 >= arrayList.size()) {
                    return;
                }
                pxb pxbVar = (pxb) ((SessionsActivity) this.e).f.get(i10);
                SessionsActivity sessionsActivity4 = (SessionsActivity) this.e;
                if (i != sessionsActivity4.Q - 1 && i != sessionsActivity4.O - 1) {
                    r1 = true;
                }
                mhaVar.c(pxbVar, r1);
                return;
            }
            aqb aqbVar = sessionsActivity3.h;
            if (aqbVar == null) {
                aqbVar = new aqb();
                aqbVar.flags = 1;
                aqbVar.current = true;
                aqbVar.platform = "Android";
                aqbVar.device_model = Build.MANUFACTURER + " " + Build.MODEL;
                StringBuilder sb = new StringBuilder("SDK ");
                sb.append(Build.VERSION.SDK_INT);
                aqbVar.system_version = sb.toString();
                aqbVar.app_name = "Telegram Android";
                aqbVar.app_version = "";
                try {
                    PackageInfo packageInfo = a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0);
                    aqbVar.app_version = packageInfo.versionName + " (" + packageInfo.versionCode + ")";
                    boolean z = y21.a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(aqbVar.app_version);
                    sb2.append(" beta");
                    aqbVar.app_version = sb2.toString();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                aqbVar.country = "";
                aqbVar.region = "";
                aqbVar.ip = "";
            }
            mhaVar.c(aqbVar, (((SessionsActivity) this.e).d.isEmpty() && ((SessionsActivity) this.e).e.isEmpty() && ((SessionsActivity) this.e).T == -1) ? false : true);
        }
    }

    private final void W(kg9 kg9Var, int i) {
        TextView textView;
        rra rraVar = (rra) this.e;
        int i2 = kg9Var.f;
        if (i2 == 0) {
            ((ora) kg9Var.a).setDialog(rra.z0(i - 1));
        } else {
            if (i2 != 1 || (textView = rraVar.n1) == null) {
                return;
            }
            textView.setText(ki6.a0("SharingLiveLocationTitle", null, 2131744948, ki6.G(ek6.g(), "Chats", new Object[0])));
        }
    }

    private final void X(kg9 kg9Var, int i) {
        pt ptVar = (pt) kg9Var.a;
        ArrayList arrayList = ((ucb) this.e).c;
        ptVar.b((rrc) arrayList.get(i), i != arrayList.size() - 1);
    }

    private final void Y(kg9 kg9Var, int i) {
        dnb dnbVar = (dnb) kg9Var.a;
        enb enbVar = (enb) this.d;
        ArrayList arrayList = enbVar.x;
        String str = arrayList == null ? null : ((oy6) arrayList.get(i)).a;
        int direction = enbVar.getDirection();
        int i2 = dnb.h;
        dnbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            dnbVar.setImageDrawable(nz3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = dnbVar.b;
                if (!(drawable instanceof cn) || ((cn) drawable).h() != parseLong) {
                    dnbVar.setImageDrawable(cn.m(b6f.w0, parseLong, null, dnbVar.f.d()));
                }
            } catch (Exception unused) {
                dnbVar.setImageDrawable(null);
            }
        }
        if (dnbVar.d != direction) {
            dnbVar.d = direction;
            dnbVar.requestLayout();
        }
    }

    private final void Z(kg9 kg9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (kg9Var.f == 0) {
            xi3 xi3Var = (xi3) kg9Var.a;
            xi3Var.w2 = i != arrayList.size() - 1;
            xi3Var.setDialog((si3) arrayList.get(i));
        }
    }

    private final kg9 a0(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        SessionsActivity sessionsActivity = (SessionsActivity) this.e;
        Context context = (Context) this.d;
        if (i == 0) {
            frameLayout = new tfe(context);
        } else if (i == 1) {
            frameLayout = new jge(context);
        } else if (i == 2) {
            frameLayout = new zl5(context);
        } else if (i == 5) {
            frameLayout = new eja(sessionsActivity, context);
        } else if (i != 6) {
            boolean z = sessionsActivity.w;
            mha mhaVar = new mha(context);
            mhaVar.s = new sn(mhaVar);
            mhaVar.x = b6f.w0;
            LinearLayout linearLayout = new LinearLayout(context);
            mhaVar.w = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setWeightSum(1.0f);
            mhaVar.a = z;
            int i2 = 21;
            if (z) {
                boolean z2 = ki6.a0;
                mhaVar.addView(linearLayout, nqh.d(-1, 30.0f, (z2 ? 5 : 3) | 48, z2 ? 15 : 49, 11.0f, z2 ? 49 : 15, 0.0f));
                sd0 sd0Var = new sd0((wie) null);
                mhaVar.n = sd0Var;
                sd0Var.s(nm.M(10.0f));
                cg0 cg0Var = new cg0(context);
                mhaVar.h = cg0Var;
                cg0Var.setRoundRadius(nm.M(10.0f));
                boolean z3 = ki6.a0;
                mhaVar.addView(cg0Var, nqh.d(20, 20.0f, (z3 ? 5 : 3) | 48, z3 ? 0 : 21, 13.0f, z3 ? 21 : 0, 0.0f));
            } else {
                cg0 cg0Var2 = new cg0(context);
                mhaVar.f = cg0Var2;
                cg0Var2.setRoundRadius(nm.M(10.0f));
                boolean z4 = ki6.a0;
                mhaVar.addView(cg0Var2, nqh.d(42, 42.0f, (z4 ? 5 : 3) | 48, z4 ? 0 : 16, 9.0f, z4 ? 16 : 0, 0.0f));
                mhaVar.n = new sd0((wie) null);
                cg0 cg0Var3 = new cg0(context);
                mhaVar.h = cg0Var3;
                cg0Var3.setRoundRadius(nm.M(10.0f));
                boolean z5 = ki6.a0;
                mhaVar.addView(cg0Var3, nqh.d(42, 42.0f, (z5 ? 5 : 3) | 48, z5 ? 0 : 16, 9.0f, z5 ? 16 : 0, 0.0f));
                boolean z6 = ki6.a0;
                mhaVar.addView(linearLayout, nqh.d(-1, 30.0f, (z6 ? 5 : 3) | 48, z6 ? 15 : 72, 6.333f, z6 ? 72 : 15, 0.0f));
            }
            TextView textView = new TextView(context);
            mhaVar.b = textView;
            int i3 = aje.A6;
            cke.X(textView, i3, null);
            textView.setTextSize(1, !z ? 15.0f : 16.0f);
            textView.setLines(1);
            textView.setTypeface(nm.o());
            textView.setMaxLines(1);
            textView.setSingleLine(true);
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            textView.setEllipsize(truncateAt);
            textView.setGravity((ki6.a0 ? 5 : 3) | 48);
            TextView textView2 = new TextView(context);
            mhaVar.c = textView2;
            textView2.setTextSize(1, !z ? 12.0f : 13.0f);
            textView2.setGravity((ki6.a0 ? 3 : 5) | 48);
            if (ki6.a0) {
                linearLayout.addView(textView2, nqh.t(-2, -1, 51, 0, 2, 0, 0));
                linearLayout.addView(textView, nqh.q(0, -1, 1.0f, 53, 10, 0, 0, 0));
            } else {
                linearLayout.addView(textView, nqh.q(0, -1, 1.0f, 51, 0, 0, 10, 0));
                linearLayout.addView(textView2, nqh.t(-2, -1, 53, 0, 2, 0, 0));
            }
            if (!ki6.a0) {
                i2 = z ? 21 : 72;
                r7 = 21;
            } else if (z) {
                r7 = 21;
            }
            TextView textView3 = new TextView(context);
            mhaVar.d = textView3;
            cke.X(textView3, i3, null);
            vs8.x(textView3, 1, !z ? 13.0f : 14.0f, 1, 1);
            textView3.setSingleLine(true);
            textView3.setEllipsize(truncateAt);
            textView3.setGravity((ki6.a0 ? 5 : 3) | 48);
            float f = i2;
            float f2 = r7;
            mhaVar.addView(textView3, nqh.d(-1, -2.0f, (ki6.a0 ? 5 : 3) | 48, f, !z ? 28.0f : 36.0f, f2, 0.0f));
            TextView textView4 = new TextView(context);
            mhaVar.e = textView4;
            cke.X(textView4, aje.u6, null);
            vs8.x(textView4, 1, z ? 14.0f : 13.0f, 1, 1);
            textView4.setSingleLine(true);
            textView4.setEllipsize(truncateAt);
            textView4.setGravity((ki6.a0 ? 5 : 3) | 48);
            mhaVar.addView(textView4, nqh.d(-1, -2.0f, (ki6.a0 ? 5 : 3) | 48, f, !z ? 46.0f : 59.0f, f2, 0.0f));
            frameLayout = mhaVar;
        } else {
            frameLayout = new rhe(context);
        }
        return new ue9(frameLayout);
    }

    @Override // of9
    public final void A(kg9 kg9Var) {
        switch (this.c) {
            case 1:
                View view = kg9Var.a;
                if (view instanceof kq6) {
                    ((kq6) view).a();
                    break;
                }
                break;
            case 11:
                View view2 = kg9Var.a;
                if (view2 instanceof kq6) {
                    ((kq6) view2).a();
                    break;
                }
                break;
        }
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
                int b2 = kg9Var.b();
                o82 o82Var = (o82) obj;
                if (b2 == o82Var.J0 || b2 == o82Var.V0 || b2 == o82Var.Q0 || b2 == o82Var.U0 || b2 == o82Var.R0 || b2 == o82Var.W0 || b2 == o82Var.S0 || b2 == o82Var.T0 || b2 == o82Var.X0 || b2 == o82Var.Y0 || b2 == o82Var.c1.b || b2 == o82Var.b1.b || b2 == o82Var.a1) {
                    break;
                }
                break;
            case 1:
                int i46 = kg9Var.f;
                if (i46 == 0 || i46 == 2) {
                    break;
                }
            case 2:
                break;
            case 3:
                int b3 = kg9Var.b();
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
                int b4 = kg9Var.b();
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
                if (vs8.G(3)[kg9Var.f] == 1) {
                    break;
                }
                break;
            case 8:
                int b5 = kg9Var.b();
                rj5 rj5Var = (rj5) obj;
                if (b5 == rj5Var.r || b5 == rj5Var.n || b5 == rj5Var.s || b5 == 0) {
                    break;
                }
                break;
            case 9:
                break;
            case 10:
                int b6 = kg9Var.b();
                so6 so6Var = (so6) obj;
                if (b6 == so6Var.c || b6 == so6Var.d || b6 == so6Var.e || b6 == so6Var.f || b6 == so6Var.h || b6 == so6Var.r) {
                    break;
                }
                break;
            case 11:
                int b7 = kg9Var.b();
                xq6 xq6Var = (xq6) obj;
                if (xq6Var.U == b7 || xq6Var.y == b7 || ((b7 >= xq6Var.H && b7 < xq6Var.I) || ((b7 >= xq6Var.L && b7 < xq6Var.M) || b7 == xq6Var.R || (b7 >= xq6Var.Y && b7 < xq6Var.Z)))) {
                    break;
                }
                break;
            case 12:
                int b8 = kg9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b8 != notificationsSettingsActivity.y && b8 != notificationsSettingsActivity.H && b8 != notificationsSettingsActivity.I && b8 != notificationsSettingsActivity.O && b8 != notificationsSettingsActivity.Q && b8 != notificationsSettingsActivity.W && b8 != notificationsSettingsActivity.R && b8 != notificationsSettingsActivity.P && b8 != notificationsSettingsActivity.V && b8 != notificationsSettingsActivity.J && b8 != notificationsSettingsActivity.K && b8 != notificationsSettingsActivity.S && b8 != notificationsSettingsActivity.r && b8 != notificationsSettingsActivity.s && b8 != notificationsSettingsActivity.X && b8 != notificationsSettingsActivity.N) {
                    break;
                }
                break;
            case 13:
                int b9 = kg9Var.b();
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
                sh8 sh8Var = (sh8) obj;
                if (sh8Var.N == null) {
                    if (TextUtils.isEmpty(sh8Var.w)) {
                        if (kg9Var.f != 3) {
                        }
                    } else if (kg9Var.b() >= sh8Var.f.size()) {
                    }
                }
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                int b10 = kg9Var.b();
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
                int i47 = kg9Var.f;
                if (i47 == 0 || i47 == 2 || i47 == 4) {
                    break;
                }
            case 21:
                int b11 = kg9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i42 = proxyListActivity.useProxyRow;
                if (b11 != i42 && b11 != proxyListActivity.w) {
                    i43 = proxyListActivity.proxyAddRow;
                    if (b11 != i43 && b11 != proxyListActivity.H && (b11 < proxyListActivity.n || b11 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 22:
                int i48 = kg9Var.f;
                if (i48 == 3 || i48 == 2) {
                    break;
                }
            case 23:
                int b12 = kg9Var.b();
                SessionsActivity sessionsActivity = (SessionsActivity) obj;
                i44 = sessionsActivity.terminateAllSessionsRow;
                if (b12 != i44 && ((b12 < sessionsActivity.N || b12 >= sessionsActivity.O) && ((b12 < sessionsActivity.P || b12 >= sessionsActivity.Q) && ((b12 < sessionsActivity.J || b12 >= sessionsActivity.K) && b12 != sessionsActivity.y)))) {
                    i45 = sessionsActivity.ttlRow;
                    if (b12 != i45) {
                    }
                }
                break;
            case 24:
                if (kg9Var.f == 0) {
                    break;
                }
                break;
            case 25:
                break;
            case 26:
                break;
            case 27:
                if (kg9Var.f != 1) {
                    break;
                }
                break;
            default:
                if (kg9Var.f == 0) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        mta mtaVar;
        mta mtaVar2;
        mta mtaVar3;
        mta mtaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        mtaVar = ((e) proxyListActivity).simpleActionBar;
        boolean N = mtaVar.N();
        if (size <= 0) {
            if (N) {
                mtaVar2 = ((e) proxyListActivity).simpleActionBar;
                mtaVar2.M();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        mtaVar3 = ((e) proxyListActivity).simpleActionBar;
        mtaVar3.Z(size, N);
        if (N) {
            return;
        }
        mtaVar4 = ((e) proxyListActivity).simpleActionBar;
        mtaVar4.h0();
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

    @Override // of9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                return ((o82) obj2).f1;
            case 1:
                dc2 dc2Var = (dc2) obj2;
                if (!dc2Var.x || dc2Var.y) {
                    return dc2Var.Q;
                }
                return 0;
            case 2:
                return ((ArrayList) obj).size();
            case 3:
                return ((DataAutoDownloadActivity) obj2).y;
            case 4:
                return ((DataSettingsActivity) obj2).X;
            case 5:
                return ((bl4) obj2).h.size();
            case 6:
                int size = ((wl4) obj2).t1.size();
                return size < 10 ? size + 1 : size;
            case 7:
                return ((cq4) obj2).I.size();
            case 8:
                rj5 rj5Var = (rj5) obj2;
                if (rj5Var.e) {
                    return 0;
                }
                return rj5Var.x;
            case 9:
                return ((y26) obj2).r1.size();
            case 10:
                return ((so6) obj2).w;
            case 11:
                return ((xq6) obj2).b0;
            case 12:
                return ((NotificationsSettingsActivity) obj2).Y;
            case 13:
                return ((PasscodeActivity) obj2).T;
            case 14:
                if (((eg8) obj2).d != null) {
                    return (int) Math.ceil(r0.size() / r4.n);
                }
                return 0;
            case 15:
                return ((kh8) obj2).J;
            case 16:
                sh8 sh8Var = (sh8) obj2;
                ArrayList arrayList = sh8Var.n;
                ArrayList arrayList2 = sh8Var.f;
                lu6 lu6Var = sh8Var.N;
                if (lu6Var != null) {
                    return lu6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!sh8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(sh8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 17:
                PhotoViewer photoViewer = (PhotoViewer) obj2;
                nl8 nl8Var = photoViewer.d;
                if (nl8Var == null || nl8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 18:
                return ((fu8) obj2).n.d.size();
            case 19:
                return ((PrivacySettingsActivity) obj2).S;
            case 20:
                return ((gw8) obj2).e;
            case 21:
                return ((ProxyListActivity) obj2).e;
            case 22:
                zc9 zc9Var = (zc9) obj2;
                return zc9Var.f + (zc9Var.e < 0 ? zc9Var.getMediaDataController().h.size() : 0) + 1;
            case 23:
                return ((SessionsActivity) obj2).V;
            case 24:
                return ek6.g() + 1;
            case 25:
                return ((ucb) obj2).c.size();
            case 26:
                ArrayList arrayList3 = ((enb) obj).x;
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
        ena enaVar = (ena) proxyListActivity.J.get(i - i2);
        if (arrayList.contains(enaVar)) {
            arrayList.remove(enaVar);
        } else {
            arrayList.add(enaVar);
        }
        h(i, 1);
        E();
    }

    @Override // of9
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
                return ((bl4) obj).p0.get(i);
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
                return ((ena) proxyListActivity.J.get(i - r9)).hashCode();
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
                                if (tLObject instanceof aqb) {
                                    hash = Objects.hash(2, Long.valueOf(((aqb) tLObject).hash));
                                } else {
                                    if (tLObject instanceof e2d) {
                                        hash = Objects.hash(2, Long.valueOf(((e2d) tLObject).hash));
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
                            hash = Objects.hash(3, Long.valueOf(((pxb) sessionsActivity.f.get(i - i7)).bot_id));
                        }
                    } else {
                        TLObject tLObject2 = (TLObject) sessionsActivity.d.get(i - i6);
                        if (tLObject2 instanceof aqb) {
                            hash = Objects.hash(1, Long.valueOf(((aqb) tLObject2).hash));
                        } else {
                            if (tLObject2 instanceof e2d) {
                                hash = Objects.hash(1, Long.valueOf(((e2d) tLObject2).hash));
                            }
                            hash = Objects.hash(0, -1);
                        }
                    }
                }
                return hash;
            case 26:
                if (((enb) this.d).x == null) {
                    return 0L;
                }
                return ((oy6) r9.get(i)).a.hashCode();
            default:
                return super.c(i);
        }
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
                o82 o82Var = (o82) obj;
                if (i == o82Var.Q0 || i == o82Var.U0 || i == o82Var.V0 || i == o82Var.R0 || i == o82Var.S0 || i == o82Var.T0 || i == o82Var.W0 || i == o82Var.b1.b || i == o82Var.c1.b) {
                    return 10;
                }
                if (i == o82Var.A0 || i == o82Var.H0 || i == o82Var.L0 || i == o82Var.D0) {
                    return 0;
                }
                if (i == o82Var.G0) {
                    return 1;
                }
                if (i == o82Var.K0 || i == o82Var.M0 || i == o82Var.F0 || i == o82Var.Z0) {
                    return 2;
                }
                if (i == o82Var.J0 || i == o82Var.X0 || i == o82Var.a1) {
                    return 3;
                }
                if (i == o82Var.B0) {
                    return 4;
                }
                if (i == o82Var.C0) {
                    return 11;
                }
                if (i == o82Var.E0) {
                    return 7;
                }
                if (i == o82Var.N0 || i == o82Var.O0 || i == o82Var.Y0) {
                    return 6;
                }
                if (i == o82Var.P0) {
                    return 8;
                }
                return i == 0 ? 9 : 5;
            case 1:
                dc2 dc2Var = (dc2) obj;
                if (i == 0) {
                    return 3;
                }
                if (i == dc2Var.J || i == dc2Var.M) {
                    return 2;
                }
                if (i < dc2Var.K || i >= dc2Var.L) {
                    return i == dc2Var.O ? 4 : 1;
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
                return vs8.F(((up4) ((cq4) obj).I.get(i)).b);
            case 8:
                rj5 rj5Var = (rj5) obj;
                if (i != rj5Var.n && i != rj5Var.s && i != rj5Var.r) {
                    if (i == rj5Var.w || i == rj5Var.h) {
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
                so6 so6Var = (so6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == so6Var.c || i == so6Var.d || i == so6Var.e || i == so6Var.f || i == so6Var.h) {
                    return 1;
                }
                if (i == so6Var.n) {
                    return 2;
                }
                return i != so6Var.r ? 4 : 3;
            case 11:
                xq6 xq6Var = (xq6) obj;
                if (i == xq6Var.r) {
                    return 0;
                }
                if (i != xq6Var.s && i != xq6Var.P && i != xq6Var.W && i != xq6Var.T) {
                    if (i == xq6Var.w) {
                        return 2;
                    }
                    if (i == xq6Var.y) {
                        return 3;
                    }
                    if (i == xq6Var.x || i == xq6Var.N || i == xq6Var.Q || i == xq6Var.V || i == xq6Var.X) {
                        return 4;
                    }
                    if ((i >= xq6Var.H && i < xq6Var.I) || (i >= xq6Var.L && i < xq6Var.M)) {
                        return 5;
                    }
                    if (i == xq6Var.J) {
                        return 6;
                    }
                    if (i == xq6Var.O) {
                        return 7;
                    }
                    if (i == xq6Var.R) {
                        return 8;
                    }
                    if (i == xq6Var.S) {
                        return 9;
                    }
                    if (i == xq6Var.U) {
                        return 10;
                    }
                    if (i >= xq6Var.Y && i < xq6Var.Z) {
                        return 10;
                    }
                    if (i == xq6Var.K) {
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
                kh8 kh8Var = (kh8) obj;
                return (i == kh8Var.H || i == kh8Var.I) ? 1 : 0;
            case 16:
                sh8 sh8Var = (sh8) obj;
                ArrayList arrayList = sh8Var.f;
                if (sh8Var.c0) {
                    return 2;
                }
                if (sh8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        return i == sh8Var.n.size() ? 4 : 3;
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
                gw8 gw8Var = (gw8) obj;
                if (i == gw8Var.x) {
                    return 4;
                }
                if (i == gw8Var.n) {
                    return 3;
                }
                if (i == gw8Var.f) {
                    return 2;
                }
                return (i == gw8Var.h || i == gw8Var.w) ? 1 : 0;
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
                zc9 zc9Var = (zc9) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == zc9Var.c) {
                    return 2;
                }
                if (i != zc9Var.e) {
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        String G;
        int i2;
        int i3;
        int i4;
        int i5;
        String M0;
        int i6;
        zt3 o;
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
        zt3 o2;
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
        tfe tfeVar;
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
                o82 o82Var = (o82) obj2;
                boolean z6 = o82Var.t0;
                q8f q8fVar = o82Var.b1;
                q8f q8fVar2 = o82Var.c1;
                wie wieVar = o82Var.c;
                boolean z7 = o82Var.M;
                int i35 = kg9Var.f;
                View view = kg9Var.a;
                if (i35 == 0) {
                    zl5 zl5Var = (zl5) view;
                    if (i != o82Var.A0) {
                        if (i != o82Var.D0) {
                            zl5Var.getTextView().setGravity((ki6.a0 ? 5 : 3) | 16);
                            if (i != o82Var.H0) {
                                if (i == o82Var.L0) {
                                    zl5Var.setText(ki6.M0(2131745051, null));
                                    break;
                                }
                            } else if (!z6) {
                                zl5Var.setText(ki6.M0(z7 ? 2131743519 : 2131754199, null));
                                break;
                            } else {
                                zl5Var.setText(ki6.M0(2131746011, null));
                                break;
                            }
                        } else {
                            zl5Var.getTextView().setGravity(19);
                            zl5Var.setText(ki6.M0(2131754466, null));
                            break;
                        }
                    } else {
                        zl5Var.getTextView().setGravity(19);
                        zl5Var.setText(ki6.M0(z7 ? 2131743501 : 2131746729, null));
                        break;
                    }
                } else if (i35 == 6) {
                    xfe xfeVar = (xfe) view;
                    if (i != o82Var.N0) {
                        if (i != o82Var.O0) {
                            if (i == o82Var.Y0) {
                                xfeVar.f(ki6.M0(2131746703, null), o82Var.o0, false);
                                xfeVar.e(null, true);
                                break;
                            }
                        } else {
                            xfeVar.f(ki6.M0(2131743539, null), o82Var.v0, false);
                            xfeVar.e(null, true);
                            break;
                        }
                    } else {
                        xfeVar.f(ki6.M0(2131743540, null), o82Var.u0, o82Var.O0 != -1);
                        xfeVar.e(null, true);
                        break;
                    }
                } else if (i35 == 2) {
                    jge jgeVar = (jge) view;
                    jgeVar.setFixedSize(0);
                    new vo2(new ColorDrawable(aje.u0(aje.U6, wieVar)), aje.Y0(context, R.drawable.greydivider_bottom, aje.V6)).x = true;
                    if (i != o82Var.F0) {
                        if (i != o82Var.M0) {
                            int i36 = o82Var.b0 - o82Var.e0;
                            if (i36 > 0) {
                                if (!z7) {
                                    if (i != o82Var.Z0) {
                                        jgeVar.setText(ki6.a0(null, null, 2131754463, ki6.G(i36, "Option", new Object[0])));
                                        break;
                                    } else {
                                        jgeVar.setText(ki6.M0(2131746702, null));
                                        break;
                                    }
                                } else {
                                    jgeVar.setText(ki6.H(',', "TodoNewTaskInfo", i36));
                                    break;
                                }
                            } else {
                                jgeVar.setText(ki6.M0(z7 ? 2131743555 : 2131754462, null));
                                break;
                            }
                        } else {
                            jgeVar.setFixedSize(12);
                            jgeVar.setText(null);
                            break;
                        }
                    } else {
                        jgeVar.setText(ki6.M0(2131754465, null));
                        break;
                    }
                } else if (i35 == 3) {
                    tfe tfeVar2 = (tfe) view;
                    if (i != o82Var.a1) {
                        if (i != o82Var.X0) {
                            tfeVar2.g(-1, aje.Rl);
                            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                            int u0 = aje.u0(aje.H6, wieVar);
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                            drawable2.setColorFilter(new PorterDuffColorFilter(aje.u0(aje.e7, wieVar), mode));
                            o82Var.D1 = drawable;
                            o82Var.E1 = drawable2;
                            tfeVar2.p(ki6.M0(z7 ? 2131743515 : 2131754464, null), new vo2(drawable, drawable2), false);
                            tfeVar2.y = 20;
                            tfeVar2.s = 58;
                            break;
                        } else {
                            o82Var.j0(tfeVar2, false);
                            break;
                        }
                    } else {
                        String M04 = ki6.M0(2131746709, null);
                        ArrayList arrayList = o82Var.e1;
                        if (arrayList.isEmpty()) {
                            G = ki6.M0(2131745373, null);
                            z = false;
                        } else if (arrayList.size() == 1) {
                            z = false;
                            G = ki6.i0(2131750439, (String) arrayList.get(0));
                        } else {
                            z = false;
                            G = ki6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                        }
                        tfeVar2.q(M04, G, z, true);
                        break;
                    }
                } else if (i35 == 9) {
                    view.requestLayout();
                    break;
                } else if (i35 == 10) {
                    jq8 jq8Var = (jq8) view;
                    jq8Var.setDivider(false);
                    if (i == o82Var.Q0) {
                        jq8Var.a(ki6.M0(2131746688, null), ki6.M0(2131746687, null), cs5.c, R.drawable.filled_poll_view_24, !o82Var.p0);
                    } else if (i == o82Var.U0) {
                        jq8Var.a(ki6.M0(2131746713, null), ki6.M0(2131746712, null), cs5.f, R.drawable.filled_poll_multiple_24, o82Var.q0);
                    } else if (i == o82Var.S0) {
                        jq8Var.a(ki6.M0(2131746711, null), ki6.M0(2131746710, null), cs5.w, R.drawable.filled_poll_revote_24, o82Var.j0);
                    } else if (i == o82Var.R0) {
                        jq8Var.a(ki6.M0(2131746715, null), ki6.M0(2131746714, null), cs5.s, R.drawable.filled_poll_add_24, o82Var.l0);
                    } else if (i == o82Var.T0) {
                        jq8Var.a(ki6.M0(2131746686, null), ki6.M0(2131746685, null), cs5.h, R.drawable.filled_poll_shuffle_24, o82Var.k0);
                    } else if (i == o82Var.V0) {
                        jq8Var.a(ki6.M0(2131746690, null), ki6.M0(2131746689, null), cs5.n, R.drawable.filled_poll_correct_24, o82Var.r0);
                    } else if (i == q8fVar2.b) {
                        jq8Var.a(ki6.M0(2131746701, null), ki6.M0(2131746700, null), cs5.e, R.drawable.filled_location, q8fVar2.a);
                    } else if (i == q8fVar.b) {
                        jq8Var.a(ki6.M0(2131746693, null), ki6.M0(2131746692, null), cs5.d, R.drawable.msg_folders_groups, q8fVar.a);
                    } else if (i == o82Var.W0) {
                        jq8Var.a(ki6.M0(2131746699, null), ki6.M0(2131746698, null), cs5.r, R.drawable.filled_poll_deadline_24, (o82Var.m0 == 0 && o82Var.n0 == 0) ? false : true);
                        jq8Var.setDivider((o82Var.m0 == 0 && o82Var.n0 == 0) ? false : true);
                    }
                    if (i != o82Var.V0) {
                        if (i != o82Var.R0) {
                            jq8Var.getCheckBox().a.a(false, false);
                            break;
                        } else {
                            Switch checkBox = jq8Var.getCheckBox();
                            if (!o82Var.r0 && !o82Var.p0) {
                                r12 = false;
                            }
                            checkBox.a.a(r12, false);
                            break;
                        }
                    } else {
                        jq8Var.getCheckBox().a.a(z6, false);
                        break;
                    }
                }
                break;
            case 1:
                dc2 dc2Var = (dc2) obj2;
                boolean z8 = dc2Var.s;
                int i37 = kg9Var.f;
                View view2 = kg9Var.a;
                if (i37 == 0) {
                    kq6 kq6Var = (kq6) view2;
                    kq6Var.setTag(Integer.valueOf(i));
                    tub tubVar = (tub) dc2Var.w.get(i - dc2Var.K);
                    String K = pe2.K(tubVar, false);
                    String i38 = TextUtils.isEmpty(K) ? null : h50.i("@", K);
                    if (i == dc2Var.L - 1 && dc2Var.h.linked_chat_id == 0) {
                        r12 = false;
                    }
                    kq6Var.c(tubVar, null, i38, r12);
                    break;
                } else if (i37 == 1) {
                    jge jgeVar2 = (jge) view2;
                    if (i != dc2Var.P) {
                        if (i == dc2Var.N) {
                            if (!z8) {
                                jgeVar2.setText(ki6.M0(2131751306, null));
                                break;
                            } else {
                                jgeVar2.setText(ki6.M0(2131751310, null));
                                break;
                            }
                        }
                    } else {
                        jgeVar2.setText(ki6.M0(2131752228, null));
                        break;
                    }
                } else if (i37 == 2) {
                    gq6 gq6Var = (gq6) view2;
                    if (!z8) {
                        int i39 = aje.j7;
                        gq6Var.a(i39, i39);
                        gq6Var.b(R.drawable.msg_remove, 5, ki6.M0(2131751296, null), false);
                        break;
                    } else if (dc2Var.h.linked_chat_id == 0) {
                        gq6Var.a(aje.p6, aje.o6);
                        gq6Var.b(R.drawable.msg_groups, 5, ki6.M0(2131751308, null), true);
                        break;
                    } else {
                        int i40 = aje.j7;
                        gq6Var.a(i40, i40);
                        gq6Var.b(R.drawable.msg_remove, 5, ki6.M0(2131751294, null), false);
                        break;
                    }
                }
                break;
            case 2:
                ly2 ly2Var = (ly2) kg9Var.a;
                rrc rrcVar = (rrc) ((ArrayList) obj).get(i);
                cg0 cg0Var = ly2Var.a;
                ly2Var.d = rrcVar;
                boolean z9 = rrcVar instanceof vrc;
                hua huaVar = ly2Var.b;
                if (!z9) {
                    huaVar.l(rrcVar.set.title, false);
                    TLRPC.Document document = rrcVar.cover;
                    if (document == null) {
                        cg0Var.k(null, null, null, null, null, 0);
                        break;
                    } else {
                        TLRPC.PhotoSize y = og4.y(document.thumbs, 90, false, null, false);
                        lob f = at3.f(rrcVar.cover, aje.U6, 1.0f, ly2Var.c);
                        TLRPC.Document document2 = rrcVar.cover;
                        if (f == null) {
                            cg0Var.o(yt5.c(y, document2), null, "webp", null, rrcVar);
                            break;
                        } else if (y == null) {
                            cg0Var.o(yt5.b(document2), null, "webp", f, rrcVar);
                            break;
                        } else {
                            cg0Var.o(yt5.c(y, document2), null, "webp", f, rrcVar);
                            break;
                        }
                    }
                } else {
                    huaVar.l(ki6.M0(2131747896, null), false);
                    cg0Var.setImageResource(R.drawable.msg_addbot);
                    break;
                }
            case 3:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i41 = dataAutoDownloadActivity.f;
                zt3 zt3Var = dataAutoDownloadActivity.K;
                int i42 = kg9Var.f;
                View view3 = kg9Var.a;
                if (i42 == 0) {
                    xfe xfeVar2 = (xfe) view3;
                    i2 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i2) {
                        xfeVar2.setDrawCheckRipple(true);
                        xfeVar2.f(ki6.M0(2131753784, null), zt3Var.g, false);
                        xfeVar2.setTag(Integer.valueOf(zt3Var.g ? aje.Z5 : aje.Y5));
                        cke.h(zt3Var.g ? aje.Z5 : aje.Y5, null, xfeVar2);
                        break;
                    }
                } else if (i42 == 2) {
                    zl5 zl5Var2 = (zl5) view3;
                    if (i != dataAutoDownloadActivity.r) {
                        if (i == dataAutoDownloadActivity.w) {
                            zl5Var2.setText(ki6.M0(2131753762, null));
                            break;
                        }
                    } else {
                        zl5Var2.setText(ki6.M0(2131753793, null));
                        break;
                    }
                } else if (i42 == 3) {
                    dataAutoDownloadActivity.z0((cva) view3);
                    break;
                } else if (i42 == 4) {
                    kx7 kx7Var = (kx7) view3;
                    kx7Var.setDrawLine(true);
                    i3 = dataAutoDownloadActivity.photosRow;
                    if (i == i3) {
                        M0 = ki6.M0(2131753771, null);
                        r15 = 1;
                    } else {
                        i4 = dataAutoDownloadActivity.videosRow;
                        if (i == i4) {
                            M0 = ki6.M0(2131753760, null);
                            r15 = 4;
                        } else {
                            i5 = dataAutoDownloadActivity.storiesRow;
                            if (i == i5) {
                                String M05 = ki6.M0(2131753763, null);
                                kx7Var.setDrawLine(false);
                                M0 = M05;
                            } else {
                                M0 = ki6.M0(2131753792, null);
                                r15 = 8;
                            }
                        }
                    }
                    if (i41 == 0) {
                        i13 = ((e) dataAutoDownloadActivity).currentAccount;
                        o = au3.q(i13).n();
                    } else if (i41 == 1) {
                        i7 = ((e) dataAutoDownloadActivity).currentAccount;
                        o = au3.q(i7).p();
                    } else {
                        i6 = ((e) dataAutoDownloadActivity).currentAccount;
                        o = au3.q(i6).o();
                    }
                    int i43 = r15;
                    long j = o.b[au3.x(r15)];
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
                                        sb2.append(ki6.M0(2131753795, null));
                                    } else if (i44 == 1) {
                                        sb2.append(ki6.M0(2131753768, null));
                                    } else if (i44 == 2) {
                                        sb2.append(ki6.M0(2131753789, null));
                                    } else if (i44 == 3) {
                                        sb2.append(ki6.M0(2131753796, null));
                                    }
                                    i9++;
                                }
                                i44++;
                            } else {
                                if (i9 == 4) {
                                    sb2.setLength(0);
                                    i11 = dataAutoDownloadActivity.photosRow;
                                    if (i == i11) {
                                        sb2.append(ki6.M0(2131753780, null));
                                    } else {
                                        sb2.append(ki6.a0("AutoDownloadUpToOnAllChats", null, 2131753761, nm.j0(j, false, false)));
                                    }
                                } else if (i9 == 0) {
                                    sb2.append(ki6.M0(2131753782, null));
                                } else {
                                    i10 = dataAutoDownloadActivity.photosRow;
                                    sb = i == i10 ? new StringBuilder(ki6.a0("AutoDownloadOnFor", null, 2131753779, sb2.toString())) : new StringBuilder(ki6.a0("AutoDownloadOnUpToFor", null, 2131753774, nm.j0(j, false, false), sb2.toString()));
                                }
                                sb = sb2;
                            }
                        }
                    } else if (o.e) {
                        sb = new StringBuilder(ki6.a0("AutoDownloadOn", null, 2131753781, sb2.toString()));
                        i9 = 1;
                    } else {
                        sb = new StringBuilder(ki6.a0("AutoDownloadOff", null, 2131753782, sb2.toString()));
                        i9 = 0;
                    }
                    if (dataAutoDownloadActivity.h) {
                        kx7Var.setChecked(i9 != 0);
                    }
                    boolean z10 = i9 != 0;
                    i12 = dataAutoDownloadActivity.storiesRow;
                    kx7Var.b(M0, sb, 0, z10, 0, true, i != i12, false);
                    break;
                } else if (i42 == 5) {
                    jge jgeVar3 = (jge) view3;
                    if (i != dataAutoDownloadActivity.x) {
                        if (i == dataAutoDownloadActivity.n) {
                            if (dataAutoDownloadActivity.r != -1) {
                                jgeVar3.setText(null);
                                jgeVar3.setFixedSize(12);
                                jgeVar3.setImportantForAccessibility(4);
                                break;
                            } else {
                                if (i41 == 0) {
                                    jgeVar3.setText(ki6.M0(2131753777, null));
                                } else if (i41 == 1) {
                                    jgeVar3.setText(ki6.M0(2131753772, null));
                                } else if (i41 == 2) {
                                    jgeVar3.setText(ki6.M0(2131753775, null));
                                }
                                jgeVar3.setImportantForAccessibility(1);
                                break;
                            }
                        }
                    } else {
                        jgeVar3.setText(ki6.M0(2131753797, null));
                        jgeVar3.setFixedSize(0);
                        jgeVar3.setImportantForAccessibility(1);
                        break;
                    }
                }
                break;
            case 4:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i45 = kg9Var.f;
                View view4 = kg9Var.a;
                switch (i45) {
                    case 1:
                        rhe rheVar = (rhe) view4;
                        rheVar.setCanDisable(false);
                        cke.X(rheVar.getTextView(), aje.A6, null);
                        i14 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i != i14) {
                            i15 = dataSettingsActivity.proxyRow;
                            if (i != i15) {
                                i16 = dataSettingsActivity.resetDownloadRow;
                                if (i != i16) {
                                    i17 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i17) {
                                        rheVar.setIcon(0);
                                        rheVar.b(ki6.M0(2131746407, null), false);
                                        break;
                                    }
                                } else {
                                    rheVar.setIcon(0);
                                    rheVar.setCanDisable(true);
                                    cke.X(rheVar.getTextView(), aje.j7, null);
                                    rheVar.b(ki6.M0(2131745672, null), false);
                                    break;
                                }
                            } else {
                                rheVar.setIcon(0);
                                rheVar.b(ki6.M0(2131746165, null), false);
                                break;
                            }
                        } else {
                            rheVar.setIcon(0);
                            int i46 = gj7.g1().getInt("VoipDataSaving", yhf.c());
                            rheVar.c(ki6.M0(2131742674, null), i46 != 0 ? i46 != 1 ? i46 != 2 ? i46 != 3 ? null : ki6.M0(2131743242, null) : ki6.M0(2131743245, null) : ki6.M0(2131743243, null) : ki6.M0(2131743244, null), dataSettingsActivity.Y, true);
                            dataSettingsActivity.Y = false;
                            break;
                        }
                        break;
                    case 2:
                        zl5 zl5Var3 = (zl5) view4;
                        if (i != dataSettingsActivity.d) {
                            if (i != 0) {
                                if (i != dataSettingsActivity.Q) {
                                    if (i != dataSettingsActivity.S) {
                                        if (i != dataSettingsActivity.y) {
                                            if (i != dataSettingsActivity.M) {
                                                if (i == dataSettingsActivity.V) {
                                                    zl5Var3.setText(ki6.M0(2131745480, null));
                                                    break;
                                                }
                                            } else {
                                                zl5Var3.setText(ki6.M0(2131753718, null));
                                                break;
                                            }
                                        } else {
                                            zl5Var3.setText(ki6.M0(2131743887, null));
                                            break;
                                        }
                                    } else {
                                        zl5Var3.setText(ki6.M0(2131746175, null));
                                        break;
                                    }
                                } else {
                                    zl5Var3.setText(ki6.M0(2131752539, null));
                                    break;
                                }
                            } else {
                                zl5Var3.setText(ki6.M0(2131751599, null));
                                break;
                            }
                        } else {
                            zl5Var3.setText(ki6.M0(2131753721, null));
                            break;
                        }
                        break;
                    case 3:
                        xfe xfeVar3 = (xfe) view4;
                        if (i != dataSettingsActivity.H) {
                            if (i != dataSettingsActivity.I) {
                                if (i != dataSettingsActivity.K) {
                                    if (i != dataSettingsActivity.J) {
                                        if (i != dataSettingsActivity.N) {
                                            if (i == dataSettingsActivity.O) {
                                                String M06 = ki6.M0(2131753717, null);
                                                boolean z11 = fna.a;
                                                xfeVar3.f(M06, crh.e(1024), false);
                                                break;
                                            }
                                        } else {
                                            String M07 = ki6.M0(2131753719, null);
                                            boolean z12 = fna.a;
                                            xfeVar3.f(M07, crh.e(2048), true);
                                            break;
                                        }
                                    } else {
                                        xfeVar3.f("(beta only) Stream All Videos", fna.w0, false);
                                        break;
                                    }
                                } else {
                                    xfeVar3.f("(beta only) Show MKV as Video", fna.x0, true);
                                    break;
                                }
                            }
                        } else {
                            xfeVar3.f(ki6.M0(2131751067, null), fna.v0, dataSettingsActivity.J != -1);
                            break;
                        }
                        break;
                    case 4:
                        jge jgeVar4 = (jge) view4;
                        if (i == dataSettingsActivity.L) {
                            jgeVar4.setText(ki6.M0(2131751081, null));
                            break;
                        }
                        break;
                    case 5:
                        kx7 kx7Var2 = (kx7) view4;
                        i18 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i18) {
                            M03 = ki6.M0(2131745481, null);
                            o1a o1aVar = ywh.a;
                            i30 = ((e) dataSettingsActivity).currentAccount;
                            c = o1aVar.c(i30);
                            a = ywh.a.a();
                        } else {
                            i19 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i19) {
                                M03 = ki6.M0(2131745488, null);
                                o1a o1aVar2 = ywh.b;
                                i29 = ((e) dataSettingsActivity).currentAccount;
                                c = o1aVar2.c(i29);
                                a = ywh.b.a();
                            } else {
                                i20 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i20) {
                                    M03 = ki6.M0(2131745490, null);
                                    o1a o1aVar3 = ywh.c;
                                    i28 = ((e) dataSettingsActivity).currentAccount;
                                    c = o1aVar3.c(i28);
                                    z3 = ywh.c.a();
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
                                                    sb3.append(ki6.M0(2131747766, null));
                                                } else {
                                                    if (z13) {
                                                        sb3.append(ki6.M0(2131753770, null));
                                                    }
                                                    if (z14) {
                                                        if (sb3.length() > 0) {
                                                            sb3.append(", ");
                                                        }
                                                        sb3.append(ki6.M0(2131753759, null));
                                                        sb3.append(String.format(" (%1$s)", nm.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb3.length() > 0) {
                                                            sb3.append(", ");
                                                        }
                                                        sb3.append(ki6.M0(2131753791, null));
                                                        sb3.append(String.format(" (%1$s)", nm.j0(jArr[au3.x(8)], true, false)));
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
                                    kx7Var2.setAnimationsEnabled(true);
                                    kx7Var2.b(str, charSequence2, 0, z5, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = ki6.M0(2131742230, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = au3.q(i26).Q.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = au3.q(i27).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = ki6.M0(2131742232, null);
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = au3.q(i24).R.g;
                                        i25 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = au3.q(i25).p();
                                    } else {
                                        M02 = ki6.M0(2131742231, null);
                                        i21 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z16 = au3.q(i21).S.g;
                                        i22 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = au3.q(i22).o();
                                        i23 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i23 >= 0;
                                        z3 = z16;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        kx7Var2.setAnimationsEnabled(true);
                                        kx7Var2.b(str, charSequence2, 0, z5, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    kx7Var2.setAnimationsEnabled(true);
                                    kx7Var2.b(str, charSequence2, 0, z5, 0, true, z2, false);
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
                        kx7Var2.setAnimationsEnabled(true);
                        kx7Var2.b(str, charSequence2, 0, z5, 0, true, z2, false);
                        break;
                    case 6:
                        tfe tfeVar3 = (tfe) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.a0) {
                                tfeVar3.r(ki6.M0(2131744269, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                tfeVar = tfeVar3;
                                tfeVar.h(45, true, dataSettingsActivity.Z);
                            } else {
                                tfeVar = tfeVar3;
                                String M08 = ki6.M0(2131744269, null);
                                long j2 = dataSettingsActivity.b0;
                                tfeVar.r(M08, j2 <= 0 ? "" : nm.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                tfeVar.h(45, false, dataSettingsActivity.Z);
                            }
                            dataSettingsActivity.Z = false;
                        } else {
                            tfeVar = tfeVar3;
                            if (i == dataSettingsActivity.w) {
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                bab c2 = bab.c(i31);
                                tfeVar.r(ki6.M0(2131747932, null), nm.j0(c2.e(2, 6) + c2.e(1, 6) + c2.e(0, 6) + c2.d(2, 6) + c2.d(1, 6) + c2.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(fna.c0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i34 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i34)).getAbsolutePath();
                                                if (absolutePath2.startsWith(fna.c0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    tfeVar.r(ki6.M0(2131744273, null), ki6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748830 : 2131745402, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                tfeVar = tfeVar;
                            }
                        }
                        tfeVar.setOffsetFromImage(64);
                        break;
                }
            case 5:
                yk4 yk4Var = (yk4) kg9Var.a;
                r15 = yk4Var.b != null ? yk4Var.getId() : -1;
                wk4 wk4Var = (wk4) ((bl4) obj2).h.get(i);
                yk4Var.b = wk4Var;
                yk4Var.e = i;
                yk4Var.setContentDescription(wk4Var.b);
                yk4Var.requestLayout();
                boolean z17 = yk4Var.n;
                wk4 wk4Var2 = yk4Var.b;
                if (z17 != (wk4Var2 != null && wk4Var2.g)) {
                    nn.release(yk4Var, yk4Var.r);
                    nn.release(yk4Var, yk4Var.S);
                    nn.release(yk4Var, yk4Var.U);
                    nn.release(yk4Var, yk4Var.W);
                    if (yk4Var.p0) {
                        yk4Var.r = nn.update(yk4Var.b.g ? 26 : 0, yk4Var, yk4Var.r, yk4Var.s);
                        yk4Var.S = nn.update(yk4Var.b.g ? 26 : 0, yk4Var, yk4Var.S, yk4Var.T);
                        yk4Var.U = nn.update(yk4Var.b.g ? 26 : 0, yk4Var, yk4Var.U, yk4Var.V);
                        yk4Var.W = nn.update(yk4Var.b.g ? 26 : 0, yk4Var, yk4Var.W, yk4Var.a0);
                    }
                    yk4Var.n = yk4Var.b.g;
                }
                if (r15 != yk4Var.getId()) {
                    yk4Var.o0 = yk4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 6:
                G(kg9Var, i);
                break;
            case 7:
                View view5 = kg9Var.a;
                up4 up4Var = (up4) ((cq4) obj2).I.get(i);
                int i49 = up4Var.b;
                ep epVar = up4Var.f;
                String str2 = up4Var.a;
                int F = vs8.F(i49);
                if (F == 0) {
                    ke keVar = (ke) view5;
                    keVar.setTextColor(aje.v0(null, aje.d5, false));
                    keVar.a(0, str2);
                    break;
                } else if (F == 1) {
                    zl5 zl5Var4 = (zl5) view5;
                    zl5Var4.setTextColor(aje.v0(null, aje.F6, false));
                    zl5Var4.setText(str2);
                    break;
                } else if (F == 2) {
                    bq4 bq4Var = (bq4) view5;
                    bq4Var.f = str2.toString();
                    bq4Var.d = ((Float) epVar.get(null)).floatValue();
                    bq4Var.b = up4Var.d;
                    bq4Var.c = up4Var.e;
                    bq4Var.e = epVar;
                    bq4Var.invalidate();
                    break;
                }
                break;
            case 8:
                H(kg9Var, i);
                break;
            case 9:
                I(kg9Var, i);
                break;
            case 10:
                J(kg9Var, i);
                break;
            case 11:
                K(kg9Var, i);
                break;
            case 12:
                L(kg9Var, i);
                break;
            case 13:
                M(kg9Var, i);
                break;
            case 14:
                vh8 vh8Var = (vh8) kg9Var.a;
                eg8 eg8Var = (eg8) obj2;
                vh8Var.setAlbumsCount(eg8Var.n);
                while (true) {
                    byte b2 = eg8Var.n;
                    if (i34 >= b2) {
                        vh8Var.requestLayout();
                        break;
                    } else {
                        int i50 = (b2 * i) + i34;
                        if (i50 < eg8Var.d.size()) {
                            vh8Var.a(i34, (lu6) eg8Var.d.get(i50));
                        } else {
                            vh8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 15:
                N(kg9Var, i);
                break;
            case 16:
                O(kg9Var, i);
                break;
            case 17:
                P(kg9Var, i);
                break;
            case 18:
                Q(kg9Var, i);
                break;
            case 19:
                R(kg9Var, i);
                break;
            case 20:
                S(kg9Var, i);
                break;
            case 21:
                T(kg9Var, i);
                break;
            case 22:
                U(kg9Var, i);
                break;
            case 23:
                V(kg9Var, i);
                break;
            case 24:
                W(kg9Var, i);
                break;
            case 25:
                X(kg9Var, i);
                break;
            case 26:
                Y(kg9Var, i);
                break;
            case 27:
                Z(kg9Var, i);
                break;
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj2;
                int i51 = kg9Var.f;
                View view6 = kg9Var.a;
                if (i51 == 0) {
                    rhe rheVar2 = (rhe) view6;
                    if (i == twoStepVerificationActivity.W || i == twoStepVerificationActivity.X) {
                        cke.X(rheVar2.getTextView(), aje.k6, null);
                    } else {
                        cke.X(rheVar2.getTextView(), aje.A6, null);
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
                                                rheVar2.b(ki6.M0(2131752514, null), false);
                                                break;
                                            }
                                        } else {
                                            rheVar2.b(ki6.M0(twoStepVerificationActivity.H.pending_reset_date == 0 ? 2131750509 : 2131745654, null), false);
                                            break;
                                        }
                                    } else {
                                        rheVar2.b(ki6.M0(2131745071, null), false);
                                        break;
                                    }
                                } else {
                                    rheVar2.b(ki6.M0(2131752474, null), false);
                                    break;
                                }
                            } else {
                                rheVar2.b(ki6.M0(2131743391, null), true);
                                break;
                            }
                        } else {
                            rheVar2.b(ki6.M0(2131745105, null), true);
                            break;
                        }
                    } else {
                        rheVar2.b(ki6.M0(2131752484, null), true);
                        break;
                    }
                } else if (i51 == 1) {
                    jge jgeVar5 = (jge) view6;
                    if (i != twoStepVerificationActivity.O) {
                        if (i != twoStepVerificationActivity.R) {
                            if (i == twoStepVerificationActivity.Y) {
                                int max = Math.max(1, twoStepVerificationActivity.H.pending_reset_date - twoStepVerificationActivity.getConnectionsManager().getCurrentTime());
                                jgeVar5.setText(ki6.a0("RestorePasswordResetIn", null, 2131745630, max > 86400 ? ki6.G(max / 86400, "Days", new Object[0]) : max >= 3600 ? ki6.G(max / 3600, "Hours", new Object[0]) : String.format(Locale.US, "%02d:%02d", Integer.valueOf(max / 60), Integer.valueOf(max % 60))));
                                break;
                            }
                        } else {
                            jgeVar5.setText(ki6.M0(2131751065, null));
                            break;
                        }
                    } else {
                        jgeVar5.setText(ki6.M0(2131745104, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // of9
    public final void w(kg9 kg9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 21:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i3 = kg9Var.f;
                View view = kg9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    w59 w59Var = (w59) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != w59Var.h) {
                        w59Var.h = contains;
                        w59Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        w59Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (kg9Var.f != 3 || !list.contains(0)) {
                    t(kg9Var, i);
                    break;
                } else {
                    xfe xfeVar = (xfe) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            xfeVar.setChecked(fna.W0);
                            break;
                        }
                    } else {
                        xfeVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(kg9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [h82] */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View zl5Var;
        FrameLayout kq6Var;
        View view;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        View qj5Var;
        View view2;
        wie wieVar;
        View view3;
        View view4;
        wie wieVar2;
        View zl5Var2;
        wie wieVar3;
        wie wieVar4;
        wie wieVar5;
        wie wieVar6;
        wie wieVar7;
        View xfeVar;
        tg8 tg8Var;
        ViewGroup viewGroup2;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        View ykaVar;
        jr5 jr5Var;
        View view5;
        FrameLayout frameLayout5;
        View rheVar;
        byte b = this.c;
        byte b2 = 13;
        Object obj = this.e;
        final byte b3 = 2;
        final byte b4 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                o82 o82Var = (o82) obj;
                boolean z = o82Var.M;
                wie wieVar8 = o82Var.c;
                switch (i) {
                    case 0:
                        zl5Var = new zl5((Context) obj2, aje.F6, 21, 15, false, o82Var.c);
                        break;
                    case 1:
                        View ykaVar2 = new yka(context, (g59) null);
                        new vo2(new ColorDrawable(aje.u0(aje.U6, wieVar8)), aje.Y0(context, R.drawable.greydivider, aje.V6)).x = true;
                        zl5Var = ykaVar2;
                        break;
                    case 2:
                        zl5Var = new jge(context, wieVar8);
                        break;
                    case 3:
                        zl5Var = new tfe(context, wieVar8);
                        break;
                    case 4:
                    case 11:
                        i82 i82Var = new i82(this, (Context) obj2, o82Var.a0 ? 1 : 0, o82Var.c, i);
                        if (i == 11 && !z) {
                            i82Var.setTextRight(98);
                            kp8 b5 = i82Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b5.setOnClickListener(new View.OnClickListener(this) { // from class: h82
                                public final /* synthetic */ m82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view6) {
                                    byte b6 = z2;
                                    m82 m82Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            ((o82) m82Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((o82) m82Var.e).t0(-3);
                                            break;
                                        default:
                                            ((o82) m82Var.e).m0(view6, (lq8) view6.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        i82Var.e();
                        i82Var.setIconsColor(aje.i7);
                        i82Var.d(new j82(this, i82Var, i));
                        zl5Var = i82Var;
                        break;
                    case 5:
                    default:
                        l82 l82Var = new l82(this, (Context) obj2, o82Var.a0 ? 1 : 0, new View.OnClickListener(this) { // from class: h82
                            public final /* synthetic */ m82 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view6) {
                                byte b6 = b3;
                                m82 m82Var = this.b;
                                switch (b6) {
                                    case 0:
                                        ((o82) m82Var.e).t0(-2);
                                        break;
                                    case 1:
                                        ((o82) m82Var.e).t0(-3);
                                        break;
                                    default:
                                        ((o82) m82Var.e).m0(view6, (lq8) view6.getParent(), true);
                                        break;
                                }
                            }
                        }, o82Var.c);
                        if (!z) {
                            l82Var.setTextRight(yv7.V1);
                            l82Var.b().setOnClickListener(new gd1((Object) this, (Object) l82Var, (byte) 12));
                        }
                        int i2 = aje.i7;
                        l82Var.setIconsColor(i2);
                        ji2 ji2Var = l82Var.r;
                        if (ji2Var != null) {
                            ji2Var.getCheckBoxBase().i(nm.M(6.0f));
                            CheckBoxBase checkBoxBase = ji2Var.getCheckBoxBase();
                            float f = l82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        l82Var.getCheckBox().b(-1, i2, aje.e7);
                        l82Var.d(new q00(this, l82Var, b3));
                        l82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = l82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new zg(this, l82Var, b3));
                        textView.setOnKeyListener(new x6(l82Var, b3));
                        zl5Var = l82Var;
                        break;
                    case 6:
                        zl5Var = new xfe(context, wieVar8);
                        break;
                    case 7:
                        k82 k82Var = new k82(this, context, o82Var.a0 ? 1 : 0);
                        k82Var.e();
                        if (!z) {
                            k82Var.setTextRight(98);
                            k82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: h82
                                public final /* synthetic */ m82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view6) {
                                    byte b6 = b4;
                                    m82 m82Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            ((o82) m82Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((o82) m82Var.e).t0(-3);
                                            break;
                                        default:
                                            ((o82) m82Var.e).m0(view6, (lq8) view6.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        k82Var.setIconsColor(aje.i7);
                        k82Var.d(new q00(this, k82Var, b4));
                        zl5Var = k82Var;
                        break;
                    case 8:
                        View g82Var = new g82(context, false ? 1 : 0);
                        g82Var.setTag(-33024);
                        zl5Var = g82Var;
                        break;
                    case 9:
                        View ubVar = new ub((byte) 6, context, this);
                        ubVar.setTag(-33024);
                        zl5Var = ubVar;
                        break;
                    case 10:
                        jq8 jq8Var = new jq8(context, wieVar8);
                        jq8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        zl5Var = jq8Var;
                        break;
                }
                return ss6.i(zl5Var, zl5Var, -1, -2);
            case 1:
                dc2 dc2Var = (dc2) obj;
                boolean z3 = dc2Var.s;
                Context context2 = (Context) obj2;
                if (i == 0) {
                    kq6Var = new kq6(6, 2, null, (Context) obj2, false);
                } else if (i == 1) {
                    kq6Var = new jge(context2);
                } else if (i == 2) {
                    kq6Var = new gq6(context2, null);
                } else if (i != 4) {
                    a6 a6Var = new a6(context2, (byte) 7);
                    ac2 ac2Var = new ac2(context2);
                    ac2Var.c = b6f.w0;
                    ac2Var.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
                    ac2Var.setOrientation(1);
                    cg0 cg0Var = new cg0(context2);
                    ac2Var.a = cg0Var;
                    uh6 uh6Var = new uh6(cg0Var, "M476.1,397.4c25.8-47.2,0.3-105.9-50.9-120c-2.5-6.9-7.8-12.7-15-16.4l0.4-229.4c0-12.3-10-22.4-22.4-22.4H128.5c-12.3,0-22.4,10-22.4,22.4l-0.4,229.8v0c0,6.7,2.9,12.6,7.6,16.7c-51.6,15.9-79.2,77.2-48.1,116.4c-8.7,11.7-13.4,27.5-14,47.2c-1.7,34.5,21.6,45.8,55.9,45.8c52.3,0,99.1,4.6,105.1-36.2c16.5,0.9,7.1-37.3-6.5-53.3c18.4-22.4,18.3-52.9,4.9-78.2c-0.7-5.3-3.8-9.8-8.1-12.6c-1.5-2-1.6-2-2.1-2.7c0.2-1,1.2-11.8-3.4-20.9h138.5c-4.8,8.8-4.7,17-2.9,22.1c-5.3,4.8-6.8,12.3-5.2,17c-11.4,24.9-10,53.8,4.3,77.5c-6.8,9.7-11.2,21.7-12.6,31.6c-0.2-0.2-0.4-0.3-0.6-0.5c0.8-3.3,0.4-6.4-1.3-7.8c9.3-12.1-4.5-29.2-17-21.7c-3.8-2.8-10.6-3.2-18.1-0.5c-2.4-10.6-21.1-10.6-28.6-1c-1.3,0.3-2.9,0.8-4.5,1.9c-5.2-0.9-10.9,0.1-14.1,4.4c-6.9,3-9.5,10.4-7.8,17c-0.9,1.8-1.1,4-0.8,6.3c-1.6,1.2-2.3,3.1-2,4.9c0.1,0.6,10.4,56.6,11.2,62c0.3,1.8,1.5,3.2,3.1,3.9c8.7,3.4,12,3.8,30.1,9.4c2.7,0.8,2.4,0.8,6.7-0.1c16.4-3.5,30.2-8.9,30.8-9.2c1.6-0.6,2.7-2,3.1-3.7c0.1-0.4,6.8-36.5,10-53.2c0.9,4.2,3.3,7.3,7.4,7.5c1.2,7.8,4.4,14.5,9.5,19.9c16.4,17.3,44.9,15.7,64.9,16.1c38.3,0.8,74.5,1.5,84.4-24.4C488.9,453.5,491.3,421.3,476.1,397.4z", nm.M(104.0f), nm.M(104.0f));
                    ac2Var.b = uh6Var;
                    cg0Var.setImageDrawable(uh6Var);
                    ac2Var.addView(cg0Var, nqh.t(yv7.o1, yv7.o1, 49, 0, 2, 0, 0));
                    a6Var.addView(ac2Var, nqh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                    TextView textView2 = new TextView(context2);
                    cke.X(textView2, aje.a9, null);
                    textView2.setTextSize(1, 14.0f);
                    textView2.setGravity(17);
                    if (z3) {
                        vub vubVar = dc2Var.h;
                        if (vubVar == null || vubVar.linked_chat_id == 0) {
                            textView2.setText(ki6.M0(2131751309, null));
                        } else {
                            tub O0 = dc2Var.getMessagesController().O0(Long.valueOf(dc2Var.h.linked_chat_id));
                            if (O0 != null) {
                                g59.q("DiscussionChannelGroupSetHelp2", null, 2131751311, new Object[]{O0.title}, textView2);
                            }
                        }
                    } else {
                        tub O02 = dc2Var.getMessagesController().O0(Long.valueOf(dc2Var.h.linked_chat_id));
                        if (O02 != null) {
                            g59.q("DiscussionGroupHelp", null, 2131751307, new Object[]{O02.title}, textView2);
                        }
                    }
                    a6Var.addView(textView2, nqh.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                    a6Var.setTag(-33024);
                    kq6Var = a6Var;
                } else {
                    tub tubVar = z3 ? (tub) dc2Var.w.get(0) : dc2Var.f;
                    kb2 kb2Var = new kb2(this, context2, tubVar, tubVar, (byte) 1);
                    dc2Var.H = kb2Var;
                    kq6Var = kb2Var;
                }
                return new ue9(kq6Var);
            case 2:
                ly2 ly2Var = new ly2(viewGroup.getContext(), ((my2) obj).c0);
                ly2Var.setLayoutParams(new wf9(-2, nm.M(48.0f)));
                return new ue9(ly2Var);
            case 3:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    xfe xfeVar2 = new xfe(context3);
                    xfeVar2.d(aje.a6, aje.I6, aje.J6, aje.K6, aje.L6);
                    xfeVar2.setTypeface(nm.o());
                    xfeVar2.setHeight(56);
                    view = xfeVar2;
                } else if (i == 1) {
                    view = new yka(context3, (g59) null);
                } else if (i == 2) {
                    view = new zl5(context3);
                } else if (i != 3) {
                    view = i != 4 ? new jge(context3) : new kx7(context3);
                } else {
                    cva cvaVar = new cva(context3, null);
                    cvaVar.setCallback(new zn2(this, (byte) 15));
                    view = cvaVar;
                }
                return ss6.i(view, view, -1, -2);
            case 4:
                Context context4 = (Context) obj2;
                View tfeVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new tfe(context4) : new kx7(context4) : new jge(context4) : new xfe(context4) : new zl5(context4, 22) : new rhe(context4) : new yka(context4, (g59) null);
                return ss6.i(tfeVar, tfeVar, -1, -2);
            case 5:
                return new ue9(new yk4((bl4) obj, (Context) obj2));
            case 6:
                xy0 xy0Var = new xy0(0, null, (Activity) obj2);
                xy0Var.setBackground(null);
                xy0Var.setLayoutParams(new wf9(-1, -2));
                return new ue9(xy0Var);
            case 7:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = vs8.F(vs8.G(3)[i]);
                if (F == 1) {
                    frameLayout = new zl5(launchActivity);
                } else if (F != 2) {
                    frameLayout = new ke(launchActivity, null);
                } else {
                    bq4 bq4Var = new bq4(launchActivity);
                    bq4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    bq4Var.h = textPaint;
                    textPaint.setTextSize(nm.M(16.0f));
                    a7a a7aVar = new a7a(launchActivity);
                    bq4Var.a = a7aVar;
                    a7aVar.setReportChanges(true);
                    a7aVar.setDelegate(new yd3((Object) bq4Var, (byte) 8));
                    a7aVar.setImportantForAccessibility(2);
                    bq4Var.addView(a7aVar, nqh.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout = bq4Var;
                }
                frameLayout.setLayoutParams(new wf9(-1, -2));
                return new ue9(frameLayout);
            case 8:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    FrameLayout rheVar2 = new rhe(context5);
                    cke.h(aje.X5, null, rheVar2);
                    frameLayout2 = rheVar2;
                } else if (i != 1) {
                    sfe sfeVar = new sfe(context5);
                    TextView textView3 = new TextView(context5);
                    sfeVar.a = textView3;
                    cke.X(textView3, aje.A6, null);
                    textView3.setTextSize(1, 16.0f);
                    textView3.setGravity((ki6.a0 ? 5 : 3) | 16);
                    sfeVar.addView(textView3, nqh.d(-1, -2.0f, (ki6.a0 ? 5 : 3) | 48, 23.0f, 10.0f, 23.0f, 10.0f));
                    cke.h(aje.X5, null, sfeVar);
                    frameLayout2 = sfeVar;
                } else {
                    frameLayout2 = new jge(context5);
                }
                return new ue9(frameLayout2);
            case 9:
                int i3 = ((y26) obj).u1;
                if (i3 == 0) {
                    qj5Var = new uma(2, null, (Context) obj2);
                    qj5Var.setLayoutParams(new wf9(nm.M(80.0f), nm.M(100.0f)));
                } else {
                    qj5Var = new qj5(2, 0, null, (Context) obj2, false, i3 == 2);
                }
                return new ue9(qj5Var);
            case 10:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    View zl5Var3 = new zl5(context6);
                    cke.h(aje.X5, null, zl5Var3);
                    view2 = zl5Var3;
                } else if (i == 1) {
                    ege egeVar = new ege(context6);
                    egeVar.setMultilineDetail(true);
                    cke.h(aje.X5, null, egeVar);
                    view2 = egeVar;
                } else if (i == 2) {
                    view2 = new yka(context6, (g59) null);
                } else if (i != 3) {
                    view2 = new jge(context6);
                } else {
                    View rheVar3 = new rhe(context6);
                    cke.h(aje.X5, null, rheVar3);
                    view2 = rheVar3;
                }
                return ss6.i(view2, view2, -1, -2);
            case 11:
                xq6 xq6Var = (xq6) obj;
                Context context7 = (Context) obj2;
                switch (i) {
                    case 1:
                        view4 = new zl5(context7, 23);
                        break;
                    case 2:
                        fc6 fc6Var = new fc6((Context) obj2, xq6Var, null, true, xq6Var.h);
                        fc6Var.setPermanent(true);
                        fc6Var.setDelegate(new jf4(this, fc6Var, false ? 1 : 0, (byte) 12));
                        view3 = fc6Var;
                        view4 = view3;
                        break;
                    case 3:
                        wieVar = ((e) xq6Var).resourceProvider;
                        view4 = new a43(64, wieVar, context7);
                        break;
                    case 4:
                        view4 = new yka(context7, (g59) null);
                        break;
                    case 5:
                        view4 = new wq6(xq6Var, context7);
                        break;
                    case 6:
                        kp4 kp4Var = new kp4(context7, null);
                        kp4Var.setIsSingleCell(true);
                        kp4Var.setViewType(9);
                        kp4Var.x = false;
                        view4 = kp4Var;
                        break;
                    case 7:
                        view4 = new yka(context7, (g59) null);
                        break;
                    case 8:
                        rhe rheVar4 = new rhe(context7);
                        rheVar4.b(ki6.M0(2131751498, null), false);
                        cke.X(rheVar4.getTextView(), aje.j7, null);
                        view4 = rheVar4;
                        break;
                    case 9:
                        view4 = new jge(context7);
                        break;
                    case 10:
                        view3 = new kq6(8, 6, null, (Context) obj2, false);
                        view4 = view3;
                        break;
                    case 11:
                        wieVar2 = ((e) xq6Var).resourceProvider;
                        view4 = new jge(context7, wieVar2);
                        break;
                    default:
                        FrameLayout a6Var2 = new a6(context7, (byte) 24);
                        a6Var2.addView(new sq6(context7), nqh.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                        TextView textView4 = new TextView(context7);
                        cke.X(textView4, aje.a9, null);
                        textView4.setTextSize(1, 14.0f);
                        textView4.setGravity(17);
                        textView4.setText(ki6.M0(xq6Var.h ? 2131746436 : 2131746437, null));
                        a6Var2.addView(textView4, nqh.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                        a6Var2.setTag(-33024);
                        view4 = a6Var2;
                        break;
                }
                return ss6.i(view4, view4, -1, -2);
            case 12:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context8 = (Context) obj2;
                if (i == 0) {
                    wieVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    zl5Var2 = new zl5(context8, wieVar3);
                } else if (i == 1) {
                    wieVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    zl5Var2 = new xfe(context8, wieVar4);
                } else if (i == 2) {
                    zl5Var2 = new ege(context8);
                } else if (i == 3) {
                    wieVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    zl5Var2 = new kx7(21, 64, wieVar5, (Context) obj2, true);
                } else if (i == 4) {
                    zl5Var2 = new yka(context8, (g59) null);
                } else if (i != 5) {
                    wieVar7 = ((e) notificationsSettingsActivity).resourceProvider;
                    zl5Var2 = new jge(context8, wieVar7);
                } else {
                    wieVar6 = ((e) notificationsSettingsActivity).resourceProvider;
                    zl5Var2 = new rhe(0, wieVar6, context8);
                }
                return new ue9(zl5Var2);
            case 13:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    xfeVar = new xfe(context9);
                } else if (i == 1) {
                    xfeVar = new rhe(context9);
                } else if (i == 3) {
                    xfeVar = new zl5(context9);
                } else if (i != 4) {
                    xfeVar = new jge(context9);
                } else {
                    xfeVar = new m78(context9);
                    xfeVar.setTag(-33024);
                }
                return new ue9(xfeVar);
            case 14:
                Context context10 = (Context) obj2;
                vh8 vh8Var = new vh8(context10);
                vh8Var.e = new Paint();
                vh8Var.b = new lu6[4];
                vh8Var.a = new th8[4];
                for (int i4 = 0; i4 < 4; i4++) {
                    vh8Var.a[i4] = new th8(vh8Var, context10);
                    vh8Var.addView(vh8Var.a[i4]);
                    vh8Var.a[i4].setVisibility(4);
                    vh8Var.a[i4].setTag(Integer.valueOf(i4));
                    vh8Var.a[i4].setOnClickListener(new hq6(vh8Var, (byte) 21));
                }
                vh8Var.setDelegate(new e58(this, (byte) 7));
                return new ue9(vh8Var);
            case 15:
                Context context11 = (Context) obj2;
                if (i == 0) {
                    wie wieVar9 = ((kh8) obj).M0;
                    ug8 ug8Var = new ug8(context11);
                    ug8Var.e = new bv6(ug8Var, (byte) 12);
                    TextView textView5 = new TextView(context11);
                    ug8Var.a = textView5;
                    textView5.setGravity(5);
                    textView5.setTextColor(-1);
                    textView5.setTextSize(1, 12.0f);
                    textView5.setMaxLines(1);
                    textView5.setSingleLine(true);
                    textView5.setEllipsize(TextUtils.TruncateAt.END);
                    ug8Var.addView(textView5, nqh.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView6 = new TextView(context11);
                    ug8Var.b = textView6;
                    cke.X(textView6, aje.ig, wieVar9);
                    textView6.setTextSize(1, 12.0f);
                    textView6.setGravity(5);
                    textView6.setSingleLine(true);
                    ug8Var.addView(textView6, nqh.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    wg8 wg8Var = new wg8(context11);
                    Paint paint = new Paint();
                    wg8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    wg8Var.b = paint2;
                    wg8Var.c = nm.M(16.0f);
                    wg8Var.d = 0;
                    wg8Var.e = 0.0f;
                    wg8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    ug8Var.c = wg8Var;
                    ug8Var.addView(wg8Var, nqh.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    ug8Var.setSeekBarDelegate(new e58(this, (byte) 8));
                    tg8Var = ug8Var;
                } else {
                    tg8 tg8Var2 = new tg8(context11);
                    tg8Var2.setOnClickListener(new hq6(this, (byte) 19));
                    tg8Var = tg8Var2;
                }
                return new ue9(tg8Var);
            case 16:
                sh8 sh8Var = (sh8) obj;
                boolean z4 = sh8Var.v0;
                Context context12 = (Context) obj2;
                if (i == 0) {
                    lg8 lg8Var = new lg8(context12, null);
                    lg8Var.setDelegate(new ph8((Object) this, (byte) (false ? 1 : 0)));
                    lg8Var.getCheckFrame().setVisibility(sh8Var.X != 0 ? 8 : 0);
                    viewGroup2 = lg8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout6 = new FrameLayout(context12);
                    frameLayout6.setLayoutParams(new wf9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context12, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout6.addView(radialProgressView, nqh.c(-1.0f, -1));
                    viewGroup2 = frameLayout6;
                } else if (i == 2) {
                    viewGroup2 = new hna(1, null, context12);
                } else if (i != 3) {
                    ws3 ws3Var = new ws3(context12, null);
                    ws3Var.setForceDarkTheme(z4);
                    viewGroup2 = ws3Var;
                } else {
                    tfe tfeVar2 = new tfe(23, context12, true);
                    tfeVar2.setLayoutParams(new wf9(-1, -2));
                    viewGroup2 = tfeVar2;
                    if (z4) {
                        cke.W(tfeVar2.a, sh8Var.z0, null);
                        cke.s(tfeVar2.e, aje.ah, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = tfeVar2;
                    }
                }
                return new ue9(viewGroup2);
            case 17:
                Context context13 = (Context) obj2;
                xh8 xh8Var = new xh8(context13);
                xh8Var.setWillNotDraw(false);
                cg0 cg0Var2 = new cg0(context13);
                xh8Var.a = cg0Var2;
                cg0Var2.setRoundRadius(nm.M(4.0f));
                xh8Var.addView(cg0Var2, nqh.c(-1.0f, -1));
                FrameLayout frameLayout7 = new FrameLayout(context13);
                xh8Var.b = frameLayout7;
                xh8Var.addView(frameLayout7, nqh.e(42, 42, 53));
                wh8 wh8Var = new wh8(context13);
                xh8Var.e = wh8Var;
                wh8Var.setWillNotDraw(false);
                wh8Var.setPadding(nm.M(3.0f), 0, nm.M(3.0f), 0);
                xh8Var.addView(wh8Var, nqh.e(-1, 16, 83));
                wh8Var.addView(rh4.l(context13, R.drawable.ic_video), nqh.e(-2, -2, 19));
                TextView textView7 = new TextView(context13);
                xh8Var.d = textView7;
                textView7.setTextColor(-1);
                textView7.setTextSize(1, 12.0f);
                textView7.setImportantForAccessibility(2);
                wh8Var.addView(textView7, nqh.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                ji2 ji2Var2 = new ji2(24, null, context13);
                xh8Var.c = ji2Var2;
                ji2Var2.setDrawBackgroundAsArc(11);
                ji2Var2.b(aje.Q9, aje.R9, aje.P9);
                xh8Var.addView(ji2Var2, nqh.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                ji2Var2.setVisibility(0);
                xh8Var.setFocusable(true);
                frameLayout7.setOnClickListener(new hq6(this, (byte) 23));
                return new ue9(xh8Var);
            case 18:
                eu8 eu8Var = new eu8(this, (Context) obj2);
                eu8Var.setCirclePaintProvider(new ed8(this, eu8Var, b2));
                return new ue9(eu8Var);
            case 19:
                Context context14 = (Context) obj2;
                return new ue9(i != 0 ? i != 1 ? i != 2 ? i != 4 ? i != 5 ? new xfe(context14) : new tfe(context14) : new yka(context14, (g59) null) : new zl5(context14) : new jge(context14) : new rhe(context14));
            case 20:
                Context context15 = (Context) obj2;
                if (i != 0) {
                    if (i == 1) {
                        frameLayout4 = new jge(context15);
                    } else if (i == 2) {
                        frameLayout4 = new gq6(context15, null);
                    } else if (i != 4) {
                        zl5 zl5Var4 = new zl5((Context) obj2, aje.F6, 21, 11, false, null);
                        zl5Var4.setHeight(43);
                        frameLayout3 = zl5Var4;
                    } else {
                        tfe tfeVar3 = new tfe(viewGroup.getContext());
                        tfeVar3.k(ki6.M0(2131747480, null), false);
                        tfeVar3.g(-1, aje.j7);
                        frameLayout3 = tfeVar3;
                    }
                    frameLayout3 = frameLayout4;
                } else {
                    kq6 kq6Var2 = new kq6(7, 6, null, (Context) obj2, true);
                    kq6Var2.setDelegate(new e58(this, (byte) 20));
                    frameLayout3 = kq6Var2;
                }
                return new ue9(frameLayout3);
            case 21:
                Context context16 = (Context) obj2;
                if (i == 0) {
                    ykaVar = new yka(context16, (g59) null);
                } else if (i == 1) {
                    ykaVar = new rhe(context16);
                    cke.h(aje.X5, null, ykaVar);
                } else if (i == 2) {
                    ykaVar = new zl5(context16);
                    cke.h(aje.X5, null, ykaVar);
                } else if (i == 3) {
                    ykaVar = new xfe(context16);
                    cke.h(aje.X5, null, ykaVar);
                } else if (i == 4) {
                    ykaVar = new jge(context16);
                } else if (i != 6) {
                    ykaVar = new w59((ProxyListActivity) obj, context16);
                    cke.h(aje.X5, null, ykaVar);
                } else {
                    ykaVar = new cva(context16, null);
                    cke.h(aje.X5, null, ykaVar);
                }
                return ss6.i(ykaVar, ykaVar, -1, -2);
            case 22:
                zc9 zc9Var = (zc9) obj;
                Context context17 = (Context) obj2;
                if (i == 0) {
                    jr5Var = ((e) zc9Var).parentLayout;
                    ule uleVar = new ule(context17, jr5Var, 2);
                    uleVar.setImportantForAccessibility(4);
                    uleVar.y = zc9Var;
                    view5 = uleVar;
                } else if (i == 2) {
                    jge jgeVar = new jge(context17);
                    jgeVar.setText(ki6.M0(2131751275, null));
                    view5 = jgeVar;
                } else if (i == 3) {
                    yc9 yc9Var = new yc9(zc9Var, context17);
                    yc9Var.a(false);
                    view5 = yc9Var;
                } else if (i != 4) {
                    view5 = new zc0(context17, true, true);
                } else {
                    View g82Var2 = new g82(context17, (byte) 23);
                    g82Var2.setTag(-33024);
                    view5 = g82Var2;
                }
                return new ue9(view5);
            case 23:
                return a0(viewGroup, i);
            case 24:
                Context context18 = (Context) obj2;
                rra rraVar = (rra) obj;
                if (i != 0) {
                    FrameLayout am8Var = new am8(context18, (byte) 13);
                    am8Var.setWillNotDraw(false);
                    TextView textView8 = new TextView(context18);
                    rraVar.n1 = textView8;
                    cke.X(textView8, aje.D5, rraVar.K0);
                    rraVar.n1.setTextSize(1, 14.0f);
                    rraVar.n1.setGravity(17);
                    rraVar.n1.setPadding(0, 0, 0, nm.M(8.0f));
                    am8Var.addView(rraVar.n1, nqh.c(40.0f, -1));
                    frameLayout5 = am8Var;
                } else {
                    frameLayout5 = new ora(54, rraVar.K0, context18, false);
                }
                return new ue9(frameLayout5);
            case 25:
                pt ptVar = new pt((Activity) obj2, false);
                ptVar.setLayoutParams(new wf9(-1, nm.M(82.0f)));
                return new ue9(ptVar);
            case 26:
                return new ue9(new dnb((enb) obj, ((enb) obj2).getContext()));
            case 27:
                Context context19 = (Context) obj2;
                View xi3Var = i == 0 ? new xi3(context19, false) : new ph6(context19);
                xi3Var.setLayoutParams(new wf9(-1, -2));
                return new ue9(xi3Var);
            default:
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj;
                Context context20 = (Context) obj2;
                if (i == 0) {
                    rheVar = new rhe(context20);
                } else if (i == 2) {
                    rheVar = twoStepVerificationActivity.d;
                    nm.F2(rheVar);
                } else if (i != 3) {
                    rheVar = i != 4 ? new jge(context20) : new yka(context20, (g59) null);
                } else {
                    rheVar = twoStepVerificationActivity.n;
                    nm.F2(rheVar);
                }
                ue9 ue9Var = new ue9(rheVar);
                if (i == 2 || i == 3) {
                    ue9Var.q(false);
                }
                return ue9Var;
        }
    }

    @Override // of9
    public final void y(kg9 kg9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                o82 o82Var = (o82) obj;
                up8 up8Var = o82Var.C1;
                boolean z = o82Var.M;
                int i2 = kg9Var.f;
                View view = kg9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                lq8 lq8Var = (lq8) view;
                                lq8Var.setTag(1);
                                CharSequence charSequence = o82Var.h0;
                                lq8Var.o(charSequence != null ? charSequence : "", ki6.M0(2131754467, null), false);
                                lq8Var.setTag(null);
                                if (!z) {
                                    lq8Var.e.a(up8Var.b(-3), false);
                                }
                                o82Var.x0(kg9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = kg9Var.b();
                            lq8 lq8Var2 = (lq8) view;
                            lq8Var2.setTag(1);
                            lq8Var2.a.a(o82Var.q0, false);
                            int i3 = b2 - o82Var.I0;
                            lq8Var2.o(o82Var.c0[i3], ki6.M0(z ? 2131743502 : 2131747339, null), true);
                            lq8Var2.setTag(null);
                            if (o82Var.z0 == b2) {
                                EditTextBoldCursor textView = lq8Var2.getTextView();
                                textView.requestFocus();
                                o82Var.d.v(textView);
                                o82Var.z0 = -1;
                            }
                            if (!z) {
                                lq8Var2.e.a(up8Var.b(i3), false);
                            }
                            o82Var.x0(b2, view);
                            break;
                        }
                    } else {
                        lq8 lq8Var3 = (lq8) view;
                        lq8Var3.setTag(1);
                        CharSequence charSequence2 = o82Var.g0;
                        lq8Var3.o(charSequence2 != null ? charSequence2 : "", ki6.M0(2131746013, null), false);
                        lq8Var3.setTag(null);
                        lq8Var3.e.a(up8Var.b(-2), false);
                        o82Var.x0(kg9Var.b(), view);
                        break;
                    }
                } else {
                    lq8 lq8Var4 = (lq8) view;
                    lq8Var4.setTag(1);
                    CharSequence charSequence3 = o82Var.f0;
                    lq8Var4.o(charSequence3 != null ? charSequence3 : "", ki6.M0(z ? 2131743500 : 2131746012, null), true);
                    lq8Var4.setTag(null);
                    o82Var.x0(kg9Var.b(), view);
                    break;
                }
                break;
            case 4:
                if (kg9Var.f == 3) {
                    xfe xfeVar = (xfe) kg9Var.a;
                    int b3 = kg9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.I) {
                        if (b3 != dataSettingsActivity.H) {
                            if (b3 != dataSettingsActivity.J) {
                                if (b3 != dataSettingsActivity.K) {
                                    if (b3 != dataSettingsActivity.N) {
                                        if (b3 == dataSettingsActivity.O) {
                                            boolean z2 = fna.a;
                                            xfeVar.setChecked(crh.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = fna.a;
                                        xfeVar.setChecked(crh.e(2048));
                                        break;
                                    }
                                } else {
                                    xfeVar.setChecked(fna.x0);
                                    break;
                                }
                            } else {
                                xfeVar.setChecked(fna.w0);
                                break;
                            }
                        } else {
                            xfeVar.setChecked(fna.v0);
                            break;
                        }
                    } else {
                        xfeVar.setChecked(fna.y0);
                        break;
                    }
                }
                break;
            case 9:
                kg9Var.b();
                long G1 = xa7.G1(((y26) obj).v1);
                View view2 = kg9Var.a;
                if (!(view2 instanceof qj5)) {
                    uma umaVar = (uma) view2;
                    umaVar.b(G1 == umaVar.getCurrentDialog(), false);
                    break;
                } else {
                    qj5 qj5Var = (qj5) view2;
                    Object object = qj5Var.getObject();
                    qj5Var.c(G1 == (object != null ? object instanceof tub ? -((tub) object).id : ((qzc) object).id : 0L), false);
                    break;
                }
            case 21:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (kg9Var.f == 3) {
                    xfe xfeVar2 = (xfe) kg9Var.a;
                    int b4 = kg9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            xfeVar2.setChecked(fna.W0);
                            break;
                        }
                    } else {
                        xfeVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // of9
    public final void z(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                o82 o82Var = (o82) this.e;
                int i = kg9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((lq8) kg9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (o82Var.a0) {
                            f82 f82Var = o82Var.R;
                            if (f82Var != null) {
                                f82Var.f();
                            }
                            o82Var.o0(true);
                        }
                        o82Var.v1 = null;
                        textView.clearFocus();
                        o82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ m82(Object obj, Object obj2, boolean z, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public /* synthetic */ m82(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public m82(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 21;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }

    public m82(SessionsActivity sessionsActivity, Context context) {
        this.c = (byte) 23;
        this.e = sessionsActivity;
        this.d = context;
        C(true);
    }
}
