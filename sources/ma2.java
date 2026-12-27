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
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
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
import org.telegram.ui.ProxyListActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ma2 extends no9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public ma2(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        ql3 ql3Var = new ql3();
        ql3Var.a = qo6.M0(2131743620, null);
        ql3Var.b = qo6.M0(2131743612, null);
        ql3Var.c = (byte) 0;
        ql3Var.d = (byte) 0;
        ql3Var.e = true;
        ql3Var.f = false;
        ql3Var.g = (byte) 0;
        ql3Var.h = currentTimeMillis;
        ql3Var.i = false;
        ql3Var.j = false;
        ql3Var.k = 2;
        arrayList.add(ql3Var);
        ql3 ql3Var2 = new ql3();
        ql3Var2.a = qo6.M0(2131743619, null);
        ql3Var2.b = qo6.M0(2131743611, null);
        ql3Var2.c = (byte) 1;
        ql3Var2.d = (byte) 2;
        ql3Var2.e = false;
        ql3Var2.f = false;
        ql3Var2.g = (byte) 0;
        ql3Var2.h = currentTimeMillis - 3600;
        ql3Var2.i = false;
        ql3Var2.j = false;
        ql3Var2.k = -1;
        arrayList.add(ql3Var2);
        ql3 ql3Var3 = new ql3();
        ql3Var3.a = qo6.M0(2131743618, null);
        ql3Var3.b = qo6.M0(2131743610, null);
        ql3Var3.c = (byte) 2;
        ql3Var3.d = (byte) 3;
        ql3Var3.e = false;
        ql3Var3.f = true;
        ql3Var3.g = (byte) 0;
        ql3Var3.h = currentTimeMillis - 7200;
        ql3Var3.i = false;
        ql3Var3.j = true;
        ql3Var3.k = -1;
        arrayList.add(ql3Var3);
        ql3 ql3Var4 = new ql3();
        ql3Var4.a = qo6.M0(2131743617, null);
        ql3Var4.b = qo6.M0(2131743609, null);
        ql3Var4.c = (byte) 3;
        ql3Var4.d = (byte) 0;
        ql3Var4.e = false;
        ql3Var4.f = false;
        ql3Var4.g = (byte) 2;
        ql3Var4.h = currentTimeMillis - 10800;
        ql3Var4.i = false;
        ql3Var4.j = false;
        ql3Var4.k = -1;
        arrayList.add(ql3Var4);
        ql3 ql3Var5 = new ql3();
        ql3Var5.a = qo6.M0(2131743616, null);
        ql3Var5.b = qo6.M0(2131743608, null);
        ql3Var5.c = (byte) 4;
        ql3Var5.d = (byte) 0;
        ql3Var5.e = false;
        ql3Var5.f = false;
        ql3Var5.g = (byte) 1;
        ql3Var5.h = currentTimeMillis - 14400;
        ql3Var5.i = false;
        ql3Var5.j = false;
        ql3Var5.k = 2;
        arrayList.add(ql3Var5);
        ql3 ql3Var6 = new ql3();
        ql3Var6.a = qo6.M0(2131743615, null);
        ql3Var6.b = qo6.M0(2131743607, null);
        ql3Var6.c = (byte) 5;
        ql3Var6.d = (byte) 0;
        ql3Var6.e = false;
        ql3Var6.f = false;
        ql3Var6.g = (byte) 0;
        ql3Var6.h = currentTimeMillis - 18000;
        ql3Var6.i = false;
        ql3Var6.j = false;
        ql3Var6.k = -1;
        arrayList.add(ql3Var6);
        ql3 ql3Var7 = new ql3();
        ql3Var7.a = qo6.M0(2131743614, null);
        ql3Var7.b = qo6.M0(2131743606, null);
        ql3Var7.c = (byte) 6;
        ql3Var7.d = (byte) 0;
        ql3Var7.e = false;
        ql3Var7.f = false;
        ql3Var7.g = (byte) 0;
        ql3Var7.h = currentTimeMillis - 21600;
        ql3Var7.i = true;
        ql3Var7.j = false;
        ql3Var7.k = -1;
        arrayList.add(ql3Var7);
        ql3 ql3Var8 = new ql3();
        ql3Var8.a = qo6.M0(2131743613, null);
        ql3Var8.b = qo6.M0(2131743605, null);
        ql3Var8.c = (byte) 0;
        ql3Var8.d = (byte) 0;
        ql3Var8.e = false;
        ql3Var8.f = false;
        ql3Var8.g = (byte) 0;
        ql3Var8.h = currentTimeMillis - 25200;
        ql3Var8.i = true;
        ql3Var8.j = false;
        ql3Var8.k = -1;
        arrayList.add(ql3Var8);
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
    private final void G(pp9 pp9Var, int i) {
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
        int i31 = pp9Var.f;
        if (i31 == 0) {
            or5 or5Var = (or5) pp9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                or5Var.setText(qo6.M0(2131747474, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.I) {
                or5Var.setText(qo6.M0(2131748861, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.O) {
                or5Var.setText(qo6.M0(2131750808, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.Q) {
                or5Var.setText(qo6.M0(2131747456, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.W) {
                or5Var.setText(qo6.M0(2131745679, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.K) {
                or5Var.setText(qo6.M0(2131742724, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.R) {
                or5Var.setText(qo6.M0(2131753687, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    or5Var.setText(qo6.M0(2131744892, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            lod lodVar = (lod) pp9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = kq7.w1(i2).c4;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                lodVar.f(qo6.M0(2131748857, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                lodVar.f(qo6.M0(2131748856, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                lodVar.f(qo6.M0(2131748858, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                lodVar.g(qo6.M0(2131748860, null), qo6.M0(2131748859, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                lodVar.f(qo6.M0(2131751713, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                lodVar.f(qo6.M0(2131746792, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.T) {
                lodVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                lodVar.g(qo6.M0(2131747441, "NotificationsService"), qo6.M0(2131747438, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.P3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                lodVar.g(qo6.M0(2131747440, "NotificationsServiceConnection"), qo6.M0(2131747439, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.Q3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                lodVar.f(qo6.M0(2131753685, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().V, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                lodVar.f(qo6.M0(2131753686, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().W, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                lodVar.f(qo6.M0(2131753684, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().X, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                lodVar.f(qo6.M0(2131748855, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.L) {
                lodVar.f(qo6.M0(2131743063, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                lodVar.f(qo6.M0(2131754255, "AllAccounts"), kq7.h1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            sod sodVar = (sod) pp9Var.a;
            sodVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                sodVar.a(qo6.M0(2131745673, "ResetAllNotifications"), qo6.M0(2131743335, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    xod xodVar = (xod) pp9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        xodVar.setText(qo6.M0(2131744891, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            fqd fqdVar = (fqd) pp9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = kq7.w1(i30).c4;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.M) {
                String string = sharedPreferences2.getString("CallsRingtone", qo6.M0(2131751522, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = qo6.M0(2131747720, "NoSound");
                }
                fqdVar.c(qo6.M0(2131742686, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).a0, false);
                ((NotificationsSettingsActivity) this.e).a0 = false;
                return;
            }
            if (i != notificationsSettingsActivity4.L) {
                if (i == notificationsSettingsActivity4.U) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    fqdVar.c(qo6.M0(2131745837, "RepeatNotifications"), i32 == 0 ? qo6.M0(2131745836, "RepeatNotificationsNever") : i32 < 60 ? qo6.G(i32, "Minutes", new Object[0]) : qo6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).b0, false);
                    ((NotificationsSettingsActivity) this.e).b0 = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                fqdVar.c(qo6.M0(2131743063, "Vibrate"), qo6.M0(2131743062, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 1) {
                fqdVar.c(qo6.M0(2131743063, "Vibrate"), qo6.M0(2131744922, "Short"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 2) {
                fqdVar.c(qo6.M0(2131743063, "Vibrate"), qo6.M0(2131743061, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 3) {
                fqdVar.c(qo6.M0(2131743063, "Vibrate"), qo6.M0(2131748362, "Long"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 4) {
                fqdVar.c(qo6.M0(2131743063, "Vibrate"), qo6.M0(2131747386, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).Z, true);
            }
            ((NotificationsSettingsActivity) this.e).Z = false;
            return;
        }
        p48 p48Var = (p48) pp9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = kq7.w1(i15).c4;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = qo6.M0(2131747443, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = qo6.M0(2131747497, null);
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
                        M0 = qo6.M0(2131747501, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = qo6.M0(2131747486, null);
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
                            sb.append(qo6.M0(2131747457, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(qo6.M0(2131747459, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = qo6.e1(i21);
                            sb.append(qo6.a0("NotificationsOffUntil", null, 2131747458, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(qo6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(qo6.M0(2131743710, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(qo6.M0(2131747459, "NotificationsOff"));
                        } else {
                            sb.append(qo6.M0(2131747457, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(qo6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(qo6.M0(2131747459, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(qo6.M0(2131747500, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(qo6.M0(2131747499, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                p48Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = qo6.M0(2131747472, null);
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
        p48Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.F(r7).X() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(pp9 pp9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = pp9Var.f;
        View view = pp9Var.a;
        boolean z = true;
        if (i9 == 0) {
            lod lodVar = (lod) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                lodVar.f(qo6.M0(2131743322, null), pxa.B, false);
                return;
            }
            if (i == passcodeActivity.R) {
                lodVar.f(qo6.M0(2131745403, null), pxa.y, false);
                return;
            }
            if (i != passcodeActivity.O) {
                if (i == passcodeActivity.N) {
                    String M0 = qo6.M0(2131742608, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    lodVar.f(M0, c.F(i3).Y(), false);
                    return;
                }
                return;
            }
            String M02 = qo6.M0(2131742609, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.F(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            lodVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            fqd fqdVar = (fqd) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                fqdVar.b(qo6.M0(2131752487, null), true);
                if (pxa.q.isEmpty()) {
                    int i10 = ord.y6;
                    fqdVar.setTag(Integer.valueOf(i10));
                    qsd.X(fqdVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = ord.A6;
                    fqdVar.setTag(Integer.valueOf(i11));
                    qsd.X(fqdVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = pxa.w;
                fqdVar.c(qo6.M0(2131753754, null), i12 == 0 ? qo6.a0("AutoLockDisabled", null, 2131753753, new Object[0]) : i12 < 3600 ? qo6.a0("AutoLockInTime", null, 2131753752, qo6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? qo6.a0("AutoLockInTime", null, 2131753752, qo6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : qo6.a0("AutoLockInTime", null, 2131753752, qo6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = ord.A6;
                fqdVar.setTag(Integer.valueOf(i13));
                qsd.X(fqdVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                fqdVar.b(qo6.M0(2131751356, null), false);
                int i14 = ord.k7;
                fqdVar.setTag(Integer.valueOf(i14));
                qsd.X(fqdVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    hf8 hf8Var = (hf8) view;
                    hf8Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    hf8Var.a.d();
                    return;
                }
                return;
            }
            or5 or5Var = (or5) view;
            or5Var.setHeight(46);
            if (i == passcodeActivity.Q) {
                or5Var.setText(qo6.M0(2131745405, null));
                return;
            } else {
                if (i == passcodeActivity.M) {
                    or5Var.setText(qo6.M0(2131742521, null));
                    return;
                }
                return;
            }
        }
        xod xodVar = (xod) view;
        if (i == passcodeActivity.K) {
            xodVar.setText(qo6.M0(2131747220, null));
            xodVar.setBackground(null);
            xodVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.L) {
            xodVar.setText(qo6.M0(2131753751, null));
            xodVar.getTextView().setGravity(qo6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            xodVar.setText(qo6.M0(2131742520, null));
            xodVar.getTextView().setGravity(qo6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.S) {
            xodVar.setText(qo6.M0(2131745404, null));
            xodVar.getTextView().setGravity(qo6.a0 ? 5 : 3);
        }
    }

    private final void I(pp9 pp9Var, int i) {
        sp8 sp8Var = (sp8) this.e;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                cp8 cp8Var = (cp8) view;
                cp8Var.setTag(Integer.valueOf(i));
                if (i == sp8Var.H) {
                    cp8Var.a(sp8Var.R, qo6.M0(2131743561, null));
                    return;
                } else {
                    if (i == sp8Var.I) {
                        cp8Var.a(sp8Var.S, qo6.M0(2131743562, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        dp8 dp8Var = (dp8) view;
        dp8Var.setTag(Integer.valueOf(i));
        if (i == sp8Var.b) {
            dp8Var.a(qo6.M0(2131751049, null), 0, sp8Var.K);
            return;
        }
        if (i == sp8Var.r) {
            dp8Var.a(qo6.M0(2131748944, null), -100, sp8Var.T);
            return;
        }
        if (i == sp8Var.d) {
            dp8Var.a(qo6.M0(2131751692, null), -100, sp8Var.M);
            return;
        }
        if (i == sp8Var.c) {
            dp8Var.a(qo6.M0(2131750780, null), -100, sp8Var.L);
            return;
        }
        if (i == sp8Var.f) {
            dp8Var.a(qo6.M0(2131742295, null), -100, sp8Var.N);
            return;
        }
        if (i == sp8Var.e) {
            dp8Var.a(qo6.M0(2131745509, null), -100, sp8Var.O);
            return;
        }
        if (i == sp8Var.w) {
            dp8Var.a(qo6.M0(2131742970, null), 0, sp8Var.V);
            return;
        }
        if (i == sp8Var.s) {
            dp8Var.a(qo6.M0(2131745021, null), -100, sp8Var.U);
            return;
        }
        if (i == sp8Var.x) {
            dp8Var.a(qo6.M0(2131749183, null), 0, sp8Var.W);
            return;
        }
        if (i == sp8Var.y) {
            dp8Var.a(qo6.M0(2131744923, null), 0, sp8Var.b0);
        } else if (i == sp8Var.h) {
            dp8Var.a(qo6.M0(2131750769, null), 0, sp8Var.P);
        } else if (i == sp8Var.n) {
            dp8Var.a(qo6.M0(2131744820, null), 0, sp8Var.Q);
        }
    }

    private final void J(pp9 pp9Var, int i) {
        boolean R0;
        bq8 bq8Var = (bq8) this.e;
        j17 j17Var = bq8Var.N;
        ArrayList arrayList = bq8Var.n;
        ArrayList arrayList2 = bq8Var.c;
        HashMap hashMap = bq8Var.b;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            uo8 uo8Var = (uo8) view;
            uo8Var.setItemSize(bq8Var.V);
            uo8Var.setUnderColor(ord.v0(null, bq8Var.y0, false));
            vg0 imageView = uo8Var.getImageView();
            uo8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (j17Var != null) {
                t17 t17Var = (t17) j17Var.e.get(i);
                uo8Var.h(t17Var, arrayList2.size() > 1, true, false, false);
                int i3 = t17Var.C;
                uo8Var.e(bq8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                R0 = PhotoViewer.R0(t17Var.I);
            } else {
                x17 x17Var = (x17) bq8Var.f.get(i);
                uo8Var.i(x17Var);
                uo8Var.getVideoInfoContainer().setVisibility(4);
                uo8Var.e(bq8Var.e ? arrayList2.indexOf(x17Var.B) : -1, hashMap.containsKey(x17Var.B), false);
                R0 = PhotoViewer.R0(x17Var.g());
            }
            imageView.getImageReceiver().u0(!R0, true);
            uo8Var.getCheckBox().setVisibility((bq8Var.X != 0 || R0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = bq8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            t17 t17Var2 = (t17) j17Var.e.get(i);
            rxa rxaVar = (rxa) view;
            rxaVar.setPhotoEntry(t17Var2);
            rxaVar.b(hashMap.containsKey(Integer.valueOf(t17Var2.C)), false);
            rxaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            hod hodVar = (hod) view;
            if (i < arrayList.size()) {
                hodVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                hodVar.o(R.drawable.msg_clear_recent, qo6.M0(2131751990, null), false);
            }
        }
    }

    private final void K(pp9 pp9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        gq8 gq8Var = (gq8) pp9Var.a;
        int M = an.M(85.0f);
        int M2 = i != 0 ? an.M(6.0f) : 0;
        gq8Var.f = M;
        wk2 wk2Var = gq8Var.c;
        vg0 vg0Var = gq8Var.a;
        fq8 fq8Var = gq8Var.e;
        gq8Var.h = M2;
        ((FrameLayout.LayoutParams) gq8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) vg0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) fq8Var.getLayoutParams()).rightMargin = M2;
        vg0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof t17)) {
            if (obj instanceof x17) {
                x17 x17Var = (x17) obj;
                gq8Var.setTag(x17Var);
                gq8Var.setImage(x17Var);
                fq8Var.setVisibility(4);
                wk2Var.a.f(-1, true, false);
                wk2Var.setVisibility(0);
                return;
            }
            return;
        }
        t17 t17Var = (t17) obj;
        int i2 = t17Var.C;
        gq8Var.setTag(t17Var);
        fq8Var.setVisibility(4);
        String str = t17Var.c;
        if (str != null) {
            vg0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (t17Var.I != null) {
            vg0Var.s(t17Var.J, t17Var.K, true);
            if (!t17Var.b || t17Var.d()) {
                StringBuilder l = ayb.l(i2, "thumb://", ":");
                l.append(t17Var.I);
                vg0Var.p(l.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                fq8Var.setVisibility(0);
                gq8Var.d.setText(an.h0(t17Var.E, false, false));
                vg0Var.p("vthumb://" + i2 + ":" + t17Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            vg0Var.setImageResource(R.drawable.nophotos);
        }
        wk2Var.a.f(-1, true, false);
        wk2Var.setVisibility(0);
    }

    private final void L(pp9 pp9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i4 = pp9Var.f;
        View view = pp9Var.a;
        switch (i4) {
            case 1:
                fqd fqdVar = (fqd) view;
                qsd.X(fqdVar.getTextView(), ord.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    fqdVar.b(qo6.M0(2131754384, null), proxyListActivity.H != -1);
                    break;
                } else if (i == proxyListActivity.H) {
                    qsd.X(fqdVar.getTextView(), ord.j7, null);
                    fqdVar.b(qo6.M0(2131751503, null), false);
                    break;
                }
                break;
            case 2:
                or5 or5Var = (or5) view;
                if (i == proxyListActivity.h) {
                    or5Var.setText(qo6.M0(2131746169, null));
                    break;
                }
                break;
            case 3:
                lod lodVar = (lod) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    lodVar.f(qo6.M0(2131743232, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    lodVar.f(qo6.M0(2131743234, null), pxa.W0, true);
                    break;
                }
                break;
            case 4:
                xod xodVar = (xod) view;
                if (i == proxyListActivity.y) {
                    xodVar.setText(qo6.M0(2131746167, null));
                    break;
                }
                break;
            case 5:
                we9 we9Var = (we9) view;
                oxa oxaVar = (oxa) arrayList2.get(i - proxyListActivity.n);
                we9Var.setProxy(oxaVar);
                we9Var.setChecked(pxa.x1 == oxaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                we9Var.h = contains;
                we9Var.f.a(contains, false);
                we9Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    e6b e6bVar = (e6b) view;
                    ArrayList arrayList3 = new ArrayList(xe9.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = qo6.a0(null, null, 2131746166, arrayList3.get(i5));
                    }
                    e6bVar.setCallback(new lf8((byte) 19));
                    e6bVar.b(pxa.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(pp9 pp9Var, int i) {
        bzb bzbVar = (bzb) pp9Var.a;
        czb czbVar = (czb) this.d;
        ArrayList arrayList = czbVar.x;
        String str = arrayList == null ? null : ((m57) arrayList.get(i)).a;
        int direction = czbVar.getDirection();
        int i2 = bzb.h;
        bzbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            bzbVar.setImageDrawable(p24.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = bzbVar.b;
                if (!(drawable instanceof pn) || ((pn) drawable).h() != parseLong) {
                    bzbVar.setImageDrawable(pn.m(mfe.w0, parseLong, null, bzbVar.f.d()));
                }
            } catch (Exception unused) {
                bzbVar.setImageDrawable(null);
            }
        }
        if (bzbVar.d != direction) {
            bzbVar.d = direction;
            bzbVar.requestLayout();
        }
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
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
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = pp9Var.b();
                oa2 oa2Var = (oa2) obj;
                if (b2 == oa2Var.J0 || b2 == oa2Var.V0 || b2 == oa2Var.Q0 || b2 == oa2Var.U0 || b2 == oa2Var.R0 || b2 == oa2Var.W0 || b2 == oa2Var.S0 || b2 == oa2Var.T0 || b2 == oa2Var.X0 || b2 == oa2Var.Y0 || b2 == oa2Var.c1.b || b2 == oa2Var.b1.b || b2 == oa2Var.a1) {
                    break;
                }
                break;
            case 1:
                int b3 = pp9Var.b();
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
            case 2:
                int b4 = pp9Var.b();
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
                if (g19.G(3)[pp9Var.f] == 1) {
                    break;
                }
                break;
            case 6:
                int b5 = pp9Var.b();
                av6 av6Var = (av6) obj;
                if (b5 == av6Var.c || b5 == av6Var.d || b5 == av6Var.e || b5 == av6Var.f || b5 == av6Var.h || b5 == av6Var.r) {
                    break;
                }
                break;
            case 7:
                int b6 = pp9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 != notificationsSettingsActivity.y && b6 != notificationsSettingsActivity.H && b6 != notificationsSettingsActivity.I && b6 != notificationsSettingsActivity.O && b6 != notificationsSettingsActivity.Q && b6 != notificationsSettingsActivity.W && b6 != notificationsSettingsActivity.R && b6 != notificationsSettingsActivity.P && b6 != notificationsSettingsActivity.V && b6 != notificationsSettingsActivity.J && b6 != notificationsSettingsActivity.K && b6 != notificationsSettingsActivity.S && b6 != notificationsSettingsActivity.r && b6 != notificationsSettingsActivity.s && b6 != notificationsSettingsActivity.X && b6 != notificationsSettingsActivity.N) {
                    break;
                }
                break;
            case 8:
                int b7 = pp9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i12 = passcodeActivity.fingerprintRow;
                if (b7 != i12) {
                    i13 = passcodeActivity.autoLockRow;
                    if (b7 != i13 && b7 != passcodeActivity.R) {
                        i14 = passcodeActivity.changePasscodeRow;
                        if (b7 != i14) {
                            i15 = passcodeActivity.disablePasscodeRow;
                            if (b7 != i15 && b7 != passcodeActivity.N && b7 != passcodeActivity.O) {
                            }
                        }
                    }
                }
                break;
            case 11:
                bq8 bq8Var = (bq8) obj;
                if (bq8Var.N == null) {
                    if (TextUtils.isEmpty(bq8Var.w)) {
                        if (pp9Var.f != 3) {
                        }
                    } else if (pp9Var.b() >= bq8Var.f.size()) {
                    }
                }
                break;
            case 13:
                int b8 = pp9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i16 = proxyListActivity.useProxyRow;
                if (b8 != i16 && b8 != proxyListActivity.w) {
                    i17 = proxyListActivity.proxyAddRow;
                    if (b8 != i17 && b8 != proxyListActivity.H && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 14:
                if (pp9Var.f == 0) {
                    break;
                }
                break;
            case 16:
                if (pp9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        n4b n4bVar;
        n4b n4bVar2;
        n4b n4bVar3;
        n4b n4bVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        n4bVar = ((e) proxyListActivity).simpleActionBar;
        boolean M = n4bVar.M();
        if (size <= 0) {
            if (M) {
                n4bVar2 = ((e) proxyListActivity).simpleActionBar;
                n4bVar2.L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        n4bVar3 = ((e) proxyListActivity).simpleActionBar;
        n4bVar3.Z(size, M);
        if (M) {
            return;
        }
        n4bVar4 = ((e) proxyListActivity).simpleActionBar;
        n4bVar4.h0();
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

    public final void N(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        oxa oxaVar = (oxa) proxyListActivity.J.get(i - i2);
        if (arrayList.contains(oxaVar)) {
            arrayList.remove(oxaVar);
        } else {
            arrayList.add(oxaVar);
        }
        h(i, 1);
        E();
    }

    @Override // to9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((oa2) obj).f1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).X;
            case 3:
                return ((so4) obj).h.size();
            case 4:
                int size = ((qp4) obj).t1.size();
                return size < 10 ? size + 1 : size;
            case 5:
                return ((au4) obj).I.size();
            case 6:
                return ((av6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).Y;
            case 8:
                return ((PasscodeActivity) obj).T;
            case 9:
                if (((no8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 10:
                return ((sp8) obj).J;
            case 11:
                bq8 bq8Var = (bq8) obj;
                ArrayList arrayList = bq8Var.n;
                ArrayList arrayList2 = bq8Var.f;
                j17 j17Var = bq8Var.N;
                if (j17Var != null) {
                    return j17Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!bq8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(bq8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                yt8 yt8Var = photoViewer.d;
                if (yt8Var == null || yt8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return lq6.g() + 1;
            case 15:
                ArrayList arrayList3 = ((czb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((epe) obj).h.size();
        }
    }

    @Override // to9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((so4) obj).p0.get(i);
                break;
            case 10:
            case 11:
                return i;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f) {
                    return -1L;
                }
                if (i == proxyListActivity.s) {
                    return -2L;
                }
                i3 = proxyListActivity.proxyAddRow;
                if (i == i3) {
                    return -3L;
                }
                i4 = proxyListActivity.useProxyRow;
                if (i == i4) {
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
                return ((oxa) proxyListActivity.J.get(i - r2)).hashCode();
            case 15:
                if (((czb) this.d).x == null) {
                    return 0L;
                }
                return ((m57) r2.get(i)).a.hashCode();
            case 17:
                i2 = ((bpe) ((epe) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // to9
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
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                oa2 oa2Var = (oa2) obj;
                if (i == oa2Var.Q0 || i == oa2Var.U0 || i == oa2Var.V0 || i == oa2Var.R0 || i == oa2Var.S0 || i == oa2Var.T0 || i == oa2Var.W0 || i == oa2Var.b1.b || i == oa2Var.c1.b) {
                    return 10;
                }
                if (i == oa2Var.A0 || i == oa2Var.H0 || i == oa2Var.L0 || i == oa2Var.D0) {
                    return 0;
                }
                if (i == oa2Var.G0) {
                    return 1;
                }
                if (i == oa2Var.K0 || i == oa2Var.M0 || i == oa2Var.F0 || i == oa2Var.Z0) {
                    return 2;
                }
                if (i == oa2Var.J0 || i == oa2Var.X0 || i == oa2Var.a1) {
                    return 3;
                }
                if (i == oa2Var.B0) {
                    return 4;
                }
                if (i == oa2Var.C0) {
                    return 11;
                }
                if (i == oa2Var.E0) {
                    return 7;
                }
                if (i == oa2Var.N0 || i == oa2Var.O0 || i == oa2Var.Y0) {
                    return 6;
                }
                if (i == oa2Var.P0) {
                    return 8;
                }
                return i == 0 ? 9 : 5;
            case 1:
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
            case 2:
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
            case 3:
            case 4:
                return 0;
            case 5:
                return g19.F(((st4) ((au4) obj).I.get(i)).b);
            case 6:
                av6 av6Var = (av6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == av6Var.c || i == av6Var.d || i == av6Var.e || i == av6Var.f || i == av6Var.h) {
                    return 1;
                }
                if (i == av6Var.n) {
                    return 2;
                }
                return i != av6Var.r ? 4 : 3;
            case 7:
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
            case 8:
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
            case 9:
                return 0;
            case 10:
                sp8 sp8Var = (sp8) obj;
                return (i == sp8Var.H || i == sp8Var.I) ? 1 : 0;
            case 11:
                bq8 bq8Var = (bq8) obj;
                ArrayList arrayList = bq8Var.f;
                if (bq8Var.c0) {
                    return 2;
                }
                if (bq8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        return i == bq8Var.n.size() ? 4 : 3;
                    }
                    if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 12:
                return 0;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (i == proxyListActivity.f || i == proxyListActivity.s) {
                    return 0;
                }
                i32 = proxyListActivity.proxyAddRow;
                if (i == i32 || i == proxyListActivity.H) {
                    return 1;
                }
                i33 = proxyListActivity.useProxyRow;
                if (i == i33 || i == proxyListActivity.w) {
                    return 3;
                }
                if (i == proxyListActivity.h) {
                    return 2;
                }
                if (i != proxyListActivity.x) {
                    return (i < proxyListActivity.n || i >= proxyListActivity.r) ? 4 : 5;
                }
                return 6;
            case 14:
                return i != 0 ? 0 : 1;
            case 15:
            default:
                return super.d(i);
            case 16:
                return i != ((ArrayList) obj).size() ? 0 : 1;
            case 17:
                return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:229:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06a1  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        boolean z;
        String i0;
        int i2;
        int i3;
        int i4;
        int i5;
        String M0;
        int i6;
        int i7;
        bx3 o;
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
        String M02;
        int i22;
        int i23;
        bx3 o2;
        int i24;
        boolean z2;
        boolean z3;
        int i25;
        boolean z4;
        int i26;
        String str;
        CharSequence charSequence;
        int i27;
        int i28;
        String M03;
        int i29;
        CharSequence c;
        int i30;
        boolean a;
        CharSequence charSequence2;
        int i31;
        hod hodVar;
        int i32;
        TextView textView;
        dpe dpeVar;
        byte b = this.c;
        Object obj = this.d;
        char c2 = 4;
        Object obj2 = this.e;
        r8 = false;
        r8 = false;
        boolean z5 = false;
        int i33 = 0;
        int i34 = 0;
        r8 = false;
        boolean z6 = false;
        boolean z7 = true;
        switch (b) {
            case 0:
                Context context = (Context) obj;
                oa2 oa2Var = (oa2) obj2;
                boolean z8 = oa2Var.t0;
                die dieVar = oa2Var.b1;
                die dieVar2 = oa2Var.c1;
                krd krdVar = oa2Var.c;
                boolean z9 = oa2Var.M;
                int i35 = pp9Var.f;
                View view = pp9Var.a;
                if (i35 != 0) {
                    if (i35 != 6) {
                        if (i35 != 2) {
                            if (i35 != 3) {
                                if (i35 != 9) {
                                    if (i35 == 10) {
                                        ty8 ty8Var = (ty8) view;
                                        ty8Var.setDivider(false);
                                        if (i == oa2Var.Q0) {
                                            ty8Var.a(qo6.M0(2131746688, null), qo6.M0(2131746687, null), rx5.c, R.drawable.filled_poll_view_24, !oa2Var.p0);
                                        } else {
                                            if (i == oa2Var.U0) {
                                                ty8Var.a(qo6.M0(2131746713, null), qo6.M0(2131746712, null), rx5.f, R.drawable.filled_poll_multiple_24, oa2Var.q0);
                                            } else if (i == oa2Var.S0) {
                                                ty8Var.a(qo6.M0(2131746711, null), qo6.M0(2131746710, null), rx5.w, R.drawable.filled_poll_revote_24, oa2Var.j0);
                                            } else if (i == oa2Var.R0) {
                                                ty8Var.a(qo6.M0(2131746715, null), qo6.M0(2131746714, null), rx5.s, R.drawable.filled_poll_add_24, oa2Var.l0);
                                            } else if (i == oa2Var.T0) {
                                                ty8Var.a(qo6.M0(2131746686, null), qo6.M0(2131746685, null), rx5.h, R.drawable.filled_poll_shuffle_24, oa2Var.k0);
                                            } else if (i == oa2Var.V0) {
                                                ty8Var.a(qo6.M0(2131746690, null), qo6.M0(2131746689, null), rx5.n, R.drawable.filled_poll_correct_24, oa2Var.r0);
                                            } else if (i == dieVar2.b) {
                                                ty8Var.a(qo6.M0(2131746701, null), qo6.M0(2131746700, null), rx5.e, R.drawable.filled_location, dieVar2.a);
                                            } else if (i == dieVar.b) {
                                                ty8Var.a(qo6.M0(2131746693, null), qo6.M0(2131746692, null), rx5.d, R.drawable.msg_folders_groups, dieVar.a);
                                            } else if (i == oa2Var.W0) {
                                                ty8Var.a(qo6.M0(2131746699, null), qo6.M0(2131746698, null), rx5.r, R.drawable.filled_poll_deadline_24, (oa2Var.m0 == 0 && oa2Var.n0 == 0) ? false : true);
                                                ty8Var = ty8Var;
                                                ty8Var.setDivider((oa2Var.m0 == 0 && oa2Var.n0 == 0) ? false : true);
                                            }
                                            ty8Var = ty8Var;
                                        }
                                        if (i == oa2Var.V0) {
                                            ty8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == oa2Var.R0) {
                                            Switch checkBox = ty8Var.getCheckBox();
                                            if (!oa2Var.r0 && !oa2Var.p0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            ty8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view.requestLayout();
                                    break;
                                }
                            } else {
                                hod hodVar2 = (hod) view;
                                if (i == oa2Var.a1) {
                                    String M04 = qo6.M0(2131746709, null);
                                    ArrayList arrayList = oa2Var.e1;
                                    if (arrayList.isEmpty()) {
                                        i0 = qo6.M0(2131745373, null);
                                        z = false;
                                    } else {
                                        z = false;
                                        i0 = arrayList.size() == 1 ? qo6.i0(2131750439, (String) arrayList.get(0)) : qo6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    hodVar2.q(M04, i0, z, true);
                                    break;
                                } else if (i == oa2Var.X0) {
                                    oa2Var.j0(hodVar2, false);
                                    break;
                                } else {
                                    hodVar2.g(-1, ord.Rl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int u0 = ord.u0(ord.H6, krdVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(ord.u0(ord.e7, krdVar), mode));
                                    oa2Var.D1 = drawable;
                                    oa2Var.E1 = drawable2;
                                    hodVar2.p(qo6.M0(z9 ? 2131743515 : 2131754464, null), new kr2(drawable, drawable2), false);
                                    hodVar2.y = 20;
                                    hodVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            xod xodVar = (xod) view;
                            xodVar.setFixedSize(0);
                            new kr2(new ColorDrawable(ord.u0(ord.U6, krdVar)), ord.Y0(context, R.drawable.greydivider_bottom, ord.V6)).x = true;
                            if (i == oa2Var.F0) {
                                xodVar.setText(qo6.M0(2131754465, null));
                                break;
                            } else if (i == oa2Var.M0) {
                                xodVar.setFixedSize(12);
                                xodVar.setText(null);
                                break;
                            } else {
                                int i36 = oa2Var.b0 - oa2Var.e0;
                                if (i36 <= 0) {
                                    xodVar.setText(qo6.M0(z9 ? 2131743555 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    xodVar.setText(qo6.H(',', "TodoNewTaskInfo", i36));
                                    break;
                                } else if (i == oa2Var.Z0) {
                                    xodVar.setText(qo6.M0(2131746702, null));
                                    break;
                                } else {
                                    xodVar.setText(qo6.a0(null, null, 2131754463, qo6.G(i36, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        lod lodVar = (lod) view;
                        if (i == oa2Var.N0) {
                            lodVar.f(qo6.M0(2131743540, null), oa2Var.u0, oa2Var.O0 != -1);
                            lodVar.e(null, true);
                            break;
                        } else if (i == oa2Var.O0) {
                            lodVar.f(qo6.M0(2131743539, null), oa2Var.v0, false);
                            lodVar.e(null, true);
                            break;
                        } else if (i == oa2Var.Y0) {
                            lodVar.f(qo6.M0(2131746703, null), oa2Var.o0, false);
                            lodVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    or5 or5Var = (or5) view;
                    if (i == oa2Var.A0) {
                        or5Var.getTextView().setGravity(19);
                        or5Var.setText(qo6.M0(z9 ? 2131743501 : 2131746729, null));
                        break;
                    } else if (i == oa2Var.D0) {
                        or5Var.getTextView().setGravity(19);
                        or5Var.setText(qo6.M0(2131754466, null));
                        break;
                    } else {
                        or5Var.getTextView().setGravity((qo6.a0 ? 5 : 3) | 16);
                        if (i == oa2Var.H0) {
                            if (z8) {
                                or5Var.setText(qo6.M0(2131746011, null));
                                break;
                            } else {
                                or5Var.setText(qo6.M0(z9 ? 2131743519 : 2131754199, null));
                                break;
                            }
                        } else if (i == oa2Var.L0) {
                            or5Var.setText(qo6.M0(2131745051, null));
                            break;
                        }
                    }
                }
                break;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i37 = dataAutoDownloadActivity.f;
                bx3 bx3Var = dataAutoDownloadActivity.K;
                int i38 = pp9Var.f;
                View view2 = pp9Var.a;
                if (i38 != 0) {
                    if (i38 != 2) {
                        if (i38 != 3) {
                            if (i38 != 4) {
                                if (i38 == 5) {
                                    xod xodVar2 = (xod) view2;
                                    if (i == dataAutoDownloadActivity.x) {
                                        xodVar2.setText(qo6.M0(2131753797, null));
                                        xodVar2.setFixedSize(0);
                                        xodVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i37 == 0) {
                                                xodVar2.setText(qo6.M0(2131753777, null));
                                            } else if (i37 == 1) {
                                                xodVar2.setText(qo6.M0(2131753772, null));
                                            } else if (i37 == 2) {
                                                xodVar2.setText(qo6.M0(2131753775, null));
                                            }
                                            xodVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            xodVar2.setText(null);
                                            xodVar2.setFixedSize(12);
                                            xodVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                p48 p48Var = (p48) view2;
                                p48Var.setDrawLine(true);
                                i3 = dataAutoDownloadActivity.photosRow;
                                if (i == i3) {
                                    M0 = qo6.M0(2131753771, null);
                                    i6 = 1;
                                } else {
                                    i4 = dataAutoDownloadActivity.videosRow;
                                    if (i == i4) {
                                        M0 = qo6.M0(2131753760, null);
                                        i6 = 4;
                                    } else {
                                        i5 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i5) {
                                            M0 = qo6.M0(2131753763, null);
                                            p48Var.setDrawLine(false);
                                            i6 = -1;
                                        } else {
                                            M0 = qo6.M0(2131753792, null);
                                            i6 = 8;
                                        }
                                    }
                                }
                                if (i37 == 0) {
                                    i14 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = cx3.q(i14).n();
                                } else if (i37 == 1) {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = cx3.q(i8).p();
                                } else {
                                    i7 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = cx3.q(i7).o();
                                }
                                long j = o.b[cx3.x(i6)];
                                StringBuilder sb = new StringBuilder();
                                i9 = dataAutoDownloadActivity.storiesRow;
                                if (i != i9) {
                                    i10 = 0;
                                    int i39 = 0;
                                    while (true) {
                                        int[] iArr = o.a;
                                        if (i39 < iArr.length) {
                                            if ((iArr[i39] & i6) != 0) {
                                                if (sb.length() != 0) {
                                                    sb.append(", ");
                                                }
                                                if (i39 == 0) {
                                                    sb.append(qo6.M0(2131753795, null));
                                                } else if (i39 == 1) {
                                                    sb.append(qo6.M0(2131753768, null));
                                                } else if (i39 == 2) {
                                                    sb.append(qo6.M0(2131753789, null));
                                                } else if (i39 == 3) {
                                                    sb.append(qo6.M0(2131753796, null));
                                                }
                                                i10++;
                                            }
                                            i39++;
                                        } else if (i10 == 4) {
                                            sb.setLength(0);
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            if (i == i12) {
                                                sb.append(qo6.M0(2131753780, null));
                                            } else {
                                                sb.append(qo6.a0("AutoDownloadUpToOnAllChats", null, 2131753761, an.j0(j, false, false)));
                                            }
                                        } else if (i10 == 0) {
                                            sb.append(qo6.M0(2131753782, null));
                                        } else {
                                            i11 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i11 ? new StringBuilder(qo6.a0("AutoDownloadOnFor", null, 2131753779, sb.toString())) : new StringBuilder(qo6.a0("AutoDownloadOnUpToFor", null, 2131753774, an.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(qo6.a0("AutoDownloadOn", null, 2131753781, sb.toString()));
                                    i10 = 1;
                                } else {
                                    sb = new StringBuilder(qo6.a0("AutoDownloadOff", null, 2131753782, sb.toString()));
                                    i10 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    p48Var.setChecked(i10 != 0);
                                }
                                boolean z10 = i10 != 0;
                                i13 = dataAutoDownloadActivity.storiesRow;
                                p48Var.b(M0, sb, 0, z10, 0, true, i != i13, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.z0((e6b) view2);
                            break;
                        }
                    } else {
                        or5 or5Var2 = (or5) view2;
                        if (i == dataAutoDownloadActivity.r) {
                            or5Var2.setText(qo6.M0(2131753793, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            or5Var2.setText(qo6.M0(2131753762, null));
                            break;
                        }
                    }
                } else {
                    lod lodVar2 = (lod) view2;
                    i2 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i2) {
                        lodVar2.setDrawCheckRipple(true);
                        lodVar2.f(qo6.M0(2131753784, null), bx3Var.g, false);
                        lodVar2.setTag(Integer.valueOf(bx3Var.g ? ord.Z5 : ord.Y5));
                        qsd.h(bx3Var.g ? ord.Z5 : ord.Y5, null, lodVar2);
                        break;
                    }
                }
                break;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i40 = pp9Var.f;
                View view3 = pp9Var.a;
                switch (i40) {
                    case 1:
                        fqd fqdVar = (fqd) view3;
                        fqdVar.setCanDisable(false);
                        qsd.X(fqdVar.getTextView(), ord.A6, null);
                        i15 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i15) {
                            fqdVar.setIcon(0);
                            int i41 = kq7.g1().getInt("VoipDataSaving", lre.c());
                            fqdVar.c(qo6.M0(2131742674, null), i41 != 0 ? i41 != 1 ? i41 != 2 ? i41 != 3 ? null : qo6.M0(2131743242, null) : qo6.M0(2131743245, null) : qo6.M0(2131743243, null) : qo6.M0(2131743244, null), dataSettingsActivity.Y, true);
                            dataSettingsActivity.Y = false;
                            break;
                        } else {
                            i16 = dataSettingsActivity.proxyRow;
                            if (i == i16) {
                                fqdVar.setIcon(0);
                                fqdVar.b(qo6.M0(2131746165, null), false);
                                break;
                            } else {
                                i17 = dataSettingsActivity.resetDownloadRow;
                                if (i == i17) {
                                    fqdVar.setIcon(0);
                                    fqdVar.setCanDisable(true);
                                    qsd.X(fqdVar.getTextView(), ord.j7, null);
                                    fqdVar.b(qo6.M0(2131745672, null), false);
                                    break;
                                } else {
                                    i18 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i18) {
                                        fqdVar.setIcon(0);
                                        fqdVar.b(qo6.M0(2131746407, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        or5 or5Var3 = (or5) view3;
                        if (i == dataSettingsActivity.d) {
                            or5Var3.setText(qo6.M0(2131753721, null));
                            break;
                        } else if (i == 0) {
                            or5Var3.setText(qo6.M0(2131751599, null));
                            break;
                        } else if (i == dataSettingsActivity.Q) {
                            or5Var3.setText(qo6.M0(2131752539, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            or5Var3.setText(qo6.M0(2131746175, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            or5Var3.setText(qo6.M0(2131743887, null));
                            break;
                        } else if (i == dataSettingsActivity.M) {
                            or5Var3.setText(qo6.M0(2131753718, null));
                            break;
                        } else if (i == dataSettingsActivity.V) {
                            or5Var3.setText(qo6.M0(2131745480, null));
                            break;
                        }
                        break;
                    case 3:
                        lod lodVar3 = (lod) view3;
                        if (i == dataSettingsActivity.H) {
                            lodVar3.f(qo6.M0(2131751067, null), pxa.v0, dataSettingsActivity.J != -1);
                            break;
                        } else if (i != dataSettingsActivity.I) {
                            if (i == dataSettingsActivity.K) {
                                lodVar3.f("(beta only) Show MKV as Video", pxa.x0, true);
                                break;
                            } else if (i == dataSettingsActivity.J) {
                                lodVar3.f("(beta only) Stream All Videos", pxa.w0, false);
                                break;
                            } else if (i == dataSettingsActivity.N) {
                                String M05 = qo6.M0(2131753719, null);
                                boolean z11 = pxa.a;
                                lodVar3.f(M05, il6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.O) {
                                String M06 = qo6.M0(2131753717, null);
                                boolean z12 = pxa.a;
                                lodVar3.f(M06, il6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        xod xodVar3 = (xod) view3;
                        if (i == dataSettingsActivity.L) {
                            xodVar3.setText(qo6.M0(2131751081, null));
                            break;
                        }
                        break;
                    case 5:
                        p48 p48Var2 = (p48) view3;
                        i19 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i19) {
                            M03 = qo6.M0(2131745481, null);
                            eba ebaVar = i6h.a;
                            i31 = ((e) dataSettingsActivity).currentAccount;
                            c = ebaVar.c(i31);
                            a = i6h.a.a();
                        } else {
                            i20 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i20) {
                                M03 = qo6.M0(2131745488, null);
                                eba ebaVar2 = i6h.b;
                                i30 = ((e) dataSettingsActivity).currentAccount;
                                c = ebaVar2.c(i30);
                                a = i6h.b.a();
                            } else {
                                i21 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i21) {
                                    M03 = qo6.M0(2131745490, null);
                                    eba ebaVar3 = i6h.c;
                                    i29 = ((e) dataSettingsActivity).currentAccount;
                                    c = ebaVar3.c(i29);
                                    z3 = i6h.c.a();
                                    z2 = false;
                                    str = M03;
                                    charSequence = c;
                                    o2 = null;
                                    if (o2 == null) {
                                        long[] jArr = o2.b;
                                        StringBuilder sb2 = new StringBuilder();
                                        int i42 = 0;
                                        boolean z13 = false;
                                        int i43 = 0;
                                        boolean z14 = false;
                                        boolean z15 = false;
                                        while (true) {
                                            int[] iArr2 = o2.a;
                                            char c3 = c2;
                                            boolean z16 = z13;
                                            if (i42 < iArr2.length) {
                                                if (!z13) {
                                                    z16 = z13;
                                                    if ((iArr2[i42] & 1) != 0) {
                                                        i43++;
                                                        z16 = true;
                                                    }
                                                }
                                                if (!z14 && (iArr2[i42] & 4) != 0) {
                                                    i43++;
                                                    z14 = true;
                                                }
                                                if (!z15 && (iArr2[i42] & 8) != 0) {
                                                    i43++;
                                                    z15 = true;
                                                }
                                                i42++;
                                                c2 = c3;
                                                z13 = z16;
                                                z14 = z14;
                                                z15 = z15;
                                            } else {
                                                if (!o2.g || i43 == 0) {
                                                    sb2.append(qo6.M0(2131747766, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(qo6.M0(2131753770, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(qo6.M0(2131753759, null));
                                                        sb2.append(String.format(" (%1$s)", an.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(qo6.M0(2131753791, null));
                                                        sb2.append(String.format(" (%1$s)", an.j0(jArr[cx3.x(8)], true, false)));
                                                    }
                                                }
                                                if ((z13 || z14 || z15) && z3) {
                                                    z6 = true;
                                                }
                                                z3 = z6;
                                                charSequence2 = sb2;
                                            }
                                        }
                                    } else {
                                        charSequence2 = charSequence;
                                    }
                                    p48Var2.setAnimationsEnabled(true);
                                    p48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = qo6.M0(2131742230, null);
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = cx3.q(i27).Q.g;
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = cx3.q(i28).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = qo6.M0(2131742232, null);
                                        i25 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = cx3.q(i25).R.g;
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = cx3.q(i26).p();
                                    } else {
                                        M02 = qo6.M0(2131742231, null);
                                        i22 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = cx3.q(i22).S.g;
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = cx3.q(i23).o();
                                        i24 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i24 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        p48Var2.setAnimationsEnabled(true);
                                        p48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    p48Var2.setAnimationsEnabled(true);
                                    p48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        p48Var2.setAnimationsEnabled(true);
                        p48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        hod hodVar3 = (hod) view3;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.a0) {
                                hodVar3.r(qo6.M0(2131744269, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                hodVar = hodVar3;
                                hodVar.h(45, true, dataSettingsActivity.Z);
                            } else {
                                hodVar = hodVar3;
                                String M07 = qo6.M0(2131744269, null);
                                long j2 = dataSettingsActivity.b0;
                                hodVar.r(M07, j2 <= 0 ? "" : an.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                hodVar.h(45, false, dataSettingsActivity.Z);
                            }
                            dataSettingsActivity.Z = false;
                        } else {
                            hodVar = hodVar3;
                            if (i == dataSettingsActivity.w) {
                                i32 = ((e) dataSettingsActivity).currentAccount;
                                ilb c4 = ilb.c(i32);
                                hodVar.r(qo6.M0(2131747932, null), an.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(pxa.c0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i34 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i34)).getAbsolutePath();
                                                if (absolutePath2.startsWith(pxa.c0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    hodVar.r(qo6.M0(2131744273, null), qo6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748830 : 2131745402, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                hodVar = hodVar;
                            }
                        }
                        hodVar.setOffsetFromImage(64);
                        break;
                }
            case 3:
                qo4 qo4Var = (qo4) pp9Var.a;
                int id = qo4Var.b != null ? qo4Var.getId() : -1;
                oo4 oo4Var = (oo4) ((so4) obj2).h.get(i);
                qo4Var.b = oo4Var;
                qo4Var.e = i;
                qo4Var.setContentDescription(oo4Var.b);
                qo4Var.requestLayout();
                boolean z18 = qo4Var.n;
                oo4 oo4Var2 = qo4Var.b;
                if (z18 != (oo4Var2 != null && oo4Var2.g)) {
                    ao.release(qo4Var, qo4Var.r);
                    ao.release(qo4Var, qo4Var.S);
                    ao.release(qo4Var, qo4Var.U);
                    ao.release(qo4Var, qo4Var.W);
                    if (qo4Var.p0) {
                        qo4Var.r = ao.update(qo4Var.b.g ? 26 : 0, qo4Var, qo4Var.r, qo4Var.s);
                        qo4Var.S = ao.update(qo4Var.b.g ? 26 : 0, qo4Var, qo4Var.S, qo4Var.T);
                        qo4Var.U = ao.update(qo4Var.b.g ? 26 : 0, qo4Var, qo4Var.U, qo4Var.V);
                        qo4Var.W = ao.update(qo4Var.b.g ? 26 : 0, qo4Var, qo4Var.W, qo4Var.a0);
                    }
                    qo4Var.n = qo4Var.b.g;
                }
                if (id != qo4Var.getId()) {
                    qo4Var.o0 = qo4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj;
                xz0 xz0Var = (xz0) pp9Var.a;
                qp4 qp4Var = (qp4) obj2;
                ArrayList arrayList2 = qp4Var.u1;
                ArrayList arrayList3 = qp4Var.t1;
                if (i < arrayList3.size()) {
                    qsd.s(xz0Var.getImageView(), ord.D5, null, PorterDuff.Mode.MULTIPLY);
                    qp7 qp7Var = (qp7) arrayList3.get(i);
                    qsd.X(xz0Var.getTextView(), ord.d5, null);
                    int i44 = qp7Var.g;
                    int i45 = kq7.B5;
                    int i46 = i44 & 31;
                    xz0Var.a(vh7.O5(p24.m(qp7Var.b, xz0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), qp7Var.c, xz0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new iw4(qp4Var.getContext(), i46 == 3 ? R.drawable.msg_openprofile : ((i44 & 64) == 0 || i46 != 31) ? i46 == 8 ? R.drawable.msg_channel : i46 == 4 ? R.drawable.msg_groups : i46 == 1 ? R.drawable.msg_contacts : i46 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, qp7Var.m), false);
                    xz0Var.getTextView().setEmojiColor(ord.u0(ord.xi, qp4Var.K0));
                    for (int i47 = 0; i47 < arrayList2.size(); i47++) {
                        if (!qp7Var.a(k5.a(qp4Var.a), ((Long) arrayList2.get(i47)).longValue())) {
                            z7 = false;
                        }
                    }
                    xz0Var.setChecked(z7);
                    break;
                } else {
                    xz0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = xz0Var.getImageView();
                    int i48 = ord.H6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    qsd.x(imageView, drawable3, i48, null, mode2);
                    qsd.x(xz0Var.getImageView(), drawable4, ord.e7, null, mode2);
                    kr2 kr2Var = new kr2(drawable3, drawable4);
                    qsd.X(xz0Var.getTextView(), ord.k6, null);
                    xz0Var.a(qo6.M0(2131751639, null), 0, kr2Var, false);
                    break;
                }
                break;
            case 5:
                View view4 = pp9Var.a;
                st4 st4Var = (st4) ((au4) obj2).I.get(i);
                int i49 = st4Var.b;
                rp rpVar = st4Var.f;
                String str2 = st4Var.a;
                int F = g19.F(i49);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            zt4 zt4Var = (zt4) view4;
                            zt4Var.f = str2.toString();
                            zt4Var.d = ((Float) rpVar.get(null)).floatValue();
                            zt4Var.b = st4Var.d;
                            zt4Var.c = st4Var.e;
                            zt4Var.e = rpVar;
                            zt4Var.invalidate();
                            break;
                        }
                    } else {
                        or5 or5Var4 = (or5) view4;
                        or5Var4.setTextColor(ord.v0(null, ord.F6, false));
                        or5Var4.setText(str2);
                        break;
                    }
                } else {
                    oe oeVar = (oe) view4;
                    oeVar.setTextColor(ord.v0(null, ord.d5, false));
                    oeVar.a(0, str2);
                    break;
                }
                break;
            case 6:
                av6 av6Var = (av6) obj2;
                int i50 = pp9Var.f;
                View view5 = pp9Var.a;
                if (i50 != 0) {
                    if (i50 != 1) {
                        if (i50 != 3) {
                            if (i50 == 4) {
                                xod xodVar4 = (xod) view5;
                                if (i == av6Var.s) {
                                    xodVar4.setText(qo6.M0(2131748381, null));
                                    break;
                                }
                            }
                        } else {
                            fqd fqdVar2 = (fqd) view5;
                            if (i == av6Var.r) {
                                qsd.X(fqdVar2.getTextView(), ord.j7, null);
                                fqdVar2.b(qo6.M0(2131748380, null), false);
                                break;
                            }
                        }
                    } else {
                        sod sodVar = (sod) view5;
                        if (i == av6Var.c) {
                            sodVar.b(R.drawable.msg_contact_add, qo6.M0(2131754461, null), qo6.M0(2131754460, null), true);
                            break;
                        } else if (i == av6Var.d) {
                            sodVar.b(R.drawable.msg_permissions, qo6.M0(2131745077, null), qo6.M0(2131745076, null), true);
                            break;
                        } else if (i == av6Var.e) {
                            sodVar.b(R.drawable.msg_clearcache, qo6.M0(2131752021, null), qo6.M0(2131752017, null), true);
                            break;
                        } else if (i == av6Var.f) {
                            sodVar.b(R.drawable.msg_newphone, qo6.M0(2131752480, null), qo6.M0(2131752479, null), true);
                            break;
                        } else if (i == av6Var.h) {
                            sodVar.b(R.drawable.msg_help, qo6.M0(2131751706, null), qo6.M0(2131751705, null), false);
                            break;
                        }
                    }
                } else {
                    or5 or5Var5 = (or5) view5;
                    if (i == 0) {
                        or5Var5.setText(qo6.M0(2131754223, null));
                        break;
                    }
                }
                break;
            case 7:
                G(pp9Var, i);
                break;
            case 8:
                H(pp9Var, i);
                break;
            case 9:
                eq8 eq8Var = (eq8) pp9Var.a;
                no8 no8Var = (no8) obj2;
                eq8Var.setAlbumsCount(no8Var.n);
                while (true) {
                    byte b2 = no8Var.n;
                    if (i33 >= b2) {
                        eq8Var.requestLayout();
                        break;
                    } else {
                        int i51 = (b2 * i) + i33;
                        if (i51 < no8Var.d.size()) {
                            eq8Var.a(i33, (j17) no8Var.d.get(i51));
                        } else {
                            eq8Var.a(i33, null);
                        }
                        i33++;
                    }
                }
            case 10:
                I(pp9Var, i);
                break;
            case 11:
                J(pp9Var, i);
                break;
            case 12:
                K(pp9Var, i);
                break;
            case 13:
                L(pp9Var, i);
                break;
            case 14:
                p2b p2bVar = (p2b) obj2;
                int i52 = pp9Var.f;
                if (i52 == 0) {
                    ((m2b) pp9Var.a).setDialog(p2b.z0(i - 1));
                    break;
                } else if (i52 == 1 && (textView = p2bVar.n1) != null) {
                    textView.setText(qo6.a0("SharingLiveLocationTitle", null, 2131744948, qo6.G(lq6.g(), "Chats", new Object[0])));
                    break;
                }
                break;
            case 15:
                M(pp9Var, i);
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) obj2;
                if (pp9Var.f == 0) {
                    vl3 vl3Var = (vl3) pp9Var.a;
                    vl3Var.w2 = i != arrayList4.size() - 1;
                    vl3Var.setDialog((ql3) arrayList4.get(i));
                    break;
                }
                break;
            default:
                cpe cpeVar = (cpe) pp9Var.a;
                epe epeVar = (epe) obj2;
                bpe bpeVar = (bpe) epeVar.h.get(i);
                cpeVar.a = bpeVar;
                cpeVar.setContentDescription(bpeVar.b);
                cpeVar.setAlpha(1.0f);
                cpeVar.requestLayout();
                if (epeVar.q0 && (dpeVar = epeVar.H) != null && dpeVar.S(i)) {
                    z5 = true;
                }
                cpeVar.setReordering(z5);
                break;
        }
    }

    @Override // to9
    public final void w(pp9 pp9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i3 = pp9Var.f;
                View view = pp9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    we9 we9Var = (we9) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != we9Var.h) {
                        we9Var.h = contains;
                        we9Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        we9Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (pp9Var.f != 3 || !list.contains(0)) {
                    t(pp9Var, i);
                    break;
                } else {
                    lod lodVar = (lod) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            lodVar.setChecked(pxa.W0);
                            break;
                        }
                    } else {
                        lodVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(pp9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [ha2] */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View or5Var;
        View view;
        FrameLayout frameLayout;
        View view2;
        View or5Var2;
        krd krdVar;
        krd krdVar2;
        krd krdVar3;
        krd krdVar4;
        krd krdVar5;
        View lodVar;
        cp8 cp8Var;
        ViewGroup viewGroup2;
        View ivaVar;
        FrameLayout frameLayout2;
        byte b = this.c;
        byte b2 = 6;
        byte b3 = 4;
        Object obj = this.e;
        final byte b4 = 2;
        final byte b5 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                oa2 oa2Var = (oa2) obj;
                boolean z = oa2Var.M;
                krd krdVar6 = oa2Var.c;
                switch (i) {
                    case 0:
                        or5Var = new or5((Context) obj2, ord.F6, 21, 15, false, oa2Var.c);
                        break;
                    case 1:
                        View ivaVar2 = new iva(context, (de9) null);
                        new kr2(new ColorDrawable(ord.u0(ord.U6, krdVar6)), ord.Y0(context, R.drawable.greydivider, ord.V6)).x = true;
                        or5Var = ivaVar2;
                        break;
                    case 2:
                        or5Var = new xod(context, krdVar6);
                        break;
                    case 3:
                        or5Var = new hod(context, krdVar6);
                        break;
                    case 4:
                    case 11:
                        ia2 ia2Var = new ia2(this, (Context) obj2, oa2Var.a0 ? 1 : 0, oa2Var.c, i);
                        if (i == 11 && !z) {
                            ia2Var.setTextRight(98);
                            ux8 b6 = ia2Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b6.setOnClickListener(new View.OnClickListener(this) { // from class: ha2
                                public final /* synthetic */ ma2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b7 = z2;
                                    ma2 ma2Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((oa2) ma2Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((oa2) ma2Var.e).t0(-3);
                                            break;
                                        default:
                                            ((oa2) ma2Var.e).m0(view3, (vy8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        ia2Var.e();
                        ia2Var.setIconsColor(ord.i7);
                        ia2Var.d(new ja2(this, ia2Var, i));
                        or5Var = ia2Var;
                        break;
                    case 5:
                    default:
                        la2 la2Var = new la2(this, (Context) obj2, oa2Var.a0 ? 1 : 0, new View.OnClickListener(this) { // from class: ha2
                            public final /* synthetic */ ma2 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                byte b7 = b4;
                                ma2 ma2Var = this.b;
                                switch (b7) {
                                    case 0:
                                        ((oa2) ma2Var.e).t0(-2);
                                        break;
                                    case 1:
                                        ((oa2) ma2Var.e).t0(-3);
                                        break;
                                    default:
                                        ((oa2) ma2Var.e).m0(view3, (vy8) view3.getParent(), true);
                                        break;
                                }
                            }
                        }, oa2Var.c);
                        if (!z) {
                            la2Var.setTextRight(e38.V1);
                            la2Var.b().setOnClickListener(new pe1((Object) this, (Object) la2Var, (byte) 12));
                        }
                        int i2 = ord.i7;
                        la2Var.setIconsColor(i2);
                        wk2 wk2Var = la2Var.r;
                        if (wk2Var != null) {
                            wk2Var.getCheckBoxBase().i(an.M(6.0f));
                            CheckBoxBase checkBoxBase = wk2Var.getCheckBoxBase();
                            float f = la2Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        la2Var.getCheckBox().b(-1, i2, ord.e7);
                        la2Var.d(new f10(this, la2Var, b4));
                        la2Var.setShowNextButton(true);
                        EditTextBoldCursor textView = la2Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new ch(this, la2Var, b4));
                        textView.setOnKeyListener(new y6(la2Var, b4));
                        or5Var = la2Var;
                        break;
                    case 6:
                        or5Var = new lod(context, krdVar6);
                        break;
                    case 7:
                        ka2 ka2Var = new ka2(this, context, oa2Var.a0 ? 1 : 0);
                        ka2Var.e();
                        if (!z) {
                            ka2Var.setTextRight(98);
                            ka2Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: ha2
                                public final /* synthetic */ ma2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b7 = b5;
                                    ma2 ma2Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((oa2) ma2Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((oa2) ma2Var.e).t0(-3);
                                            break;
                                        default:
                                            ((oa2) ma2Var.e).m0(view3, (vy8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        ka2Var.setIconsColor(ord.i7);
                        ka2Var.d(new f10(this, ka2Var, b5));
                        or5Var = ka2Var;
                        break;
                    case 8:
                        View ga2Var = new ga2(context, false ? 1 : 0);
                        ga2Var.setTag(-33024);
                        or5Var = ga2Var;
                        break;
                    case 9:
                        View wbVar = new wb(b2, context, this);
                        wbVar.setTag(-33024);
                        or5Var = wbVar;
                        break;
                    case 10:
                        ty8 ty8Var = new ty8(context, krdVar6);
                        ty8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        or5Var = ty8Var;
                        break;
                }
                return qz6.h(or5Var, or5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i == 0) {
                    lod lodVar2 = new lod(context2);
                    lodVar2.d(ord.a6, ord.I6, ord.J6, ord.K6, ord.L6);
                    lodVar2.setTypeface(an.o());
                    lodVar2.setHeight(56);
                    view = lodVar2;
                } else if (i == 1) {
                    view = new iva(context2, (de9) null);
                } else if (i == 2) {
                    view = new or5(context2);
                } else if (i != 3) {
                    view = i != 4 ? new xod(context2) : new p48(context2);
                } else {
                    e6b e6bVar = new e6b(context2, null);
                    e6bVar.setCallback(new oq2(this, (byte) 15));
                    view = e6bVar;
                }
                return qz6.h(view, view, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                View hodVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new hod(context3) : new p48(context3) : new xod(context3) : new lod(context3) : new or5(context3, 22) : new fqd(context3) : new iva(context3, (de9) null);
                return qz6.h(hodVar, hodVar, -1, -2);
            case 3:
                return new yn9(new qo4((so4) obj, (Context) obj2));
            case 4:
                xz0 xz0Var = new xz0(0, null, (Activity) obj2);
                xz0Var.setBackground(null);
                xz0Var.setLayoutParams(new bp9(-1, -2));
                return new yn9(xz0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = g19.F(g19.G(3)[i]);
                if (F == 1) {
                    frameLayout = new or5(launchActivity);
                } else if (F != 2) {
                    frameLayout = new oe(launchActivity, null);
                } else {
                    zt4 zt4Var = new zt4(launchActivity);
                    zt4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    zt4Var.h = textPaint;
                    textPaint.setTextSize(an.M(16.0f));
                    vga vgaVar = new vga(launchActivity);
                    zt4Var.a = vgaVar;
                    vgaVar.setReportChanges(true);
                    vgaVar.setDelegate(new bl3(zt4Var, b3));
                    vgaVar.setImportantForAccessibility(2);
                    zt4Var.addView(vgaVar, tzg.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout = zt4Var;
                }
                frameLayout.setLayoutParams(new bp9(-1, -2));
                return new yn9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    View or5Var3 = new or5(context4);
                    qsd.h(ord.X5, null, or5Var3);
                    view2 = or5Var3;
                } else if (i == 1) {
                    sod sodVar = new sod(context4);
                    sodVar.setMultilineDetail(true);
                    qsd.h(ord.X5, null, sodVar);
                    view2 = sodVar;
                } else if (i == 2) {
                    view2 = new iva(context4, (de9) null);
                } else if (i != 3) {
                    view2 = new xod(context4);
                } else {
                    View fqdVar = new fqd(context4);
                    qsd.h(ord.X5, null, fqdVar);
                    view2 = fqdVar;
                }
                return qz6.h(view2, view2, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    krdVar = ((e) notificationsSettingsActivity).resourceProvider;
                    or5Var2 = new or5(context5, krdVar);
                } else if (i == 1) {
                    krdVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    or5Var2 = new lod(context5, krdVar2);
                } else if (i == 2) {
                    or5Var2 = new sod(context5);
                } else if (i == 3) {
                    krdVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    or5Var2 = new p48(21, 64, krdVar3, (Context) obj2, true);
                } else if (i == 4) {
                    or5Var2 = new iva(context5, (de9) null);
                } else if (i != 5) {
                    krdVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    or5Var2 = new xod(context5, krdVar5);
                } else {
                    krdVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    or5Var2 = new fqd(0, krdVar4, context5);
                }
                return new yn9(or5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    lodVar = new lod(context6);
                } else if (i == 1) {
                    lodVar = new fqd(context6);
                } else if (i == 3) {
                    lodVar = new or5(context6);
                } else if (i != 4) {
                    lodVar = new xod(context6);
                } else {
                    lodVar = new hf8(context6);
                    lodVar.setTag(-33024);
                }
                return new yn9(lodVar);
            case 9:
                Context context7 = (Context) obj2;
                eq8 eq8Var = new eq8(context7);
                eq8Var.e = new Paint();
                eq8Var.b = new j17[4];
                eq8Var.a = new cq8[4];
                for (int i3 = 0; i3 < 4; i3++) {
                    eq8Var.a[i3] = new cq8(eq8Var, context7);
                    eq8Var.addView(eq8Var.a[i3]);
                    eq8Var.a[i3].setVisibility(4);
                    eq8Var.a[i3].setTag(Integer.valueOf(i3));
                    eq8Var.a[i3].setOnClickListener(new pw6(eq8Var, (byte) 21));
                }
                eq8Var.setDelegate(new ha8(this, (byte) 9));
                return new yn9(eq8Var);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    krd krdVar7 = ((sp8) obj).M0;
                    dp8 dp8Var = new dp8(context8);
                    dp8Var.e = new ak7(dp8Var, r11);
                    TextView textView2 = new TextView(context8);
                    dp8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    dp8Var.addView(textView2, tzg.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    dp8Var.b = textView3;
                    qsd.X(textView3, ord.ig, krdVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    dp8Var.addView(textView3, tzg.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    fp8 fp8Var = new fp8(context8);
                    Paint paint = new Paint();
                    fp8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    fp8Var.b = paint2;
                    fp8Var.c = an.M(16.0f);
                    fp8Var.d = 0;
                    fp8Var.e = 0.0f;
                    fp8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    dp8Var.c = fp8Var;
                    dp8Var.addView(fp8Var, tzg.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    dp8Var.setSeekBarDelegate(new ha8(this, (byte) 10));
                    cp8Var = dp8Var;
                } else {
                    cp8 cp8Var2 = new cp8(context8);
                    cp8Var2.setOnClickListener(new pw6(this, (byte) 19));
                    cp8Var = cp8Var2;
                }
                return new yn9(cp8Var);
            case 11:
                bq8 bq8Var = (bq8) obj;
                boolean z3 = bq8Var.v0;
                Context context9 = (Context) obj2;
                if (i == 0) {
                    uo8 uo8Var = new uo8(context9, null);
                    uo8Var.setDelegate(new yp8(this));
                    uo8Var.getCheckFrame().setVisibility(bq8Var.X == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = uo8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout3 = new FrameLayout(context9);
                    frameLayout3.setLayoutParams(new bp9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout3.addView(radialProgressView, tzg.c(-1.0f, -1));
                    viewGroup2 = frameLayout3;
                } else if (i == 2) {
                    viewGroup2 = new rxa(1, null, context9);
                } else if (i != 3) {
                    xv3 xv3Var = new xv3(context9, null);
                    xv3Var.setForceDarkTheme(z3);
                    viewGroup2 = xv3Var;
                } else {
                    hod hodVar2 = new hod(23, context9, true);
                    hodVar2.setLayoutParams(new bp9(-1, -2));
                    viewGroup2 = hodVar2;
                    if (z3) {
                        qsd.W(hodVar2.a, bq8Var.z0, null);
                        qsd.s(hodVar2.e, ord.ah, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = hodVar2;
                    }
                }
                return new yn9(viewGroup2);
            case 12:
                Context context10 = (Context) obj2;
                gq8 gq8Var = new gq8(context10);
                gq8Var.setWillNotDraw(false);
                vg0 vg0Var = new vg0(context10);
                gq8Var.a = vg0Var;
                vg0Var.setRoundRadius(an.M(4.0f));
                gq8Var.addView(vg0Var, tzg.c(-1.0f, -1));
                FrameLayout frameLayout4 = new FrameLayout(context10);
                gq8Var.b = frameLayout4;
                gq8Var.addView(frameLayout4, tzg.e(42, 42, 53));
                fq8 fq8Var = new fq8(context10);
                gq8Var.e = fq8Var;
                fq8Var.setWillNotDraw(false);
                fq8Var.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
                gq8Var.addView(fq8Var, tzg.e(-1, 16, 83));
                fq8Var.addView(kl4.l(context10, R.drawable.ic_video), tzg.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                gq8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                fq8Var.addView(textView4, tzg.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                wk2 wk2Var2 = new wk2(24, null, context10);
                gq8Var.c = wk2Var2;
                wk2Var2.setDrawBackgroundAsArc(11);
                wk2Var2.b(ord.Q9, ord.R9, ord.P9);
                gq8Var.addView(wk2Var2, tzg.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                wk2Var2.setVisibility(0);
                gq8Var.setFocusable(true);
                frameLayout4.setOnClickListener(new pw6(this, (byte) 23));
                return new yn9(gq8Var);
            case 13:
                Context context11 = (Context) obj2;
                if (i == 0) {
                    ivaVar = new iva(context11, (de9) null);
                } else if (i == 1) {
                    ivaVar = new fqd(context11);
                    qsd.h(ord.X5, null, ivaVar);
                } else if (i == 2) {
                    ivaVar = new or5(context11);
                    qsd.h(ord.X5, null, ivaVar);
                } else if (i == 3) {
                    ivaVar = new lod(context11);
                    qsd.h(ord.X5, null, ivaVar);
                } else if (i == 4) {
                    ivaVar = new xod(context11);
                } else if (i != 6) {
                    ivaVar = new we9((ProxyListActivity) obj, context11);
                    qsd.h(ord.X5, null, ivaVar);
                } else {
                    ivaVar = new e6b(context11, null);
                    qsd.h(ord.X5, null, ivaVar);
                }
                return qz6.h(ivaVar, ivaVar, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                p2b p2bVar = (p2b) obj;
                if (i != 0) {
                    FrameLayout k79Var = new k79(context12, (byte) 8);
                    k79Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    p2bVar.n1 = textView5;
                    qsd.X(textView5, ord.D5, p2bVar.K0);
                    p2bVar.n1.setTextSize(1, 14.0f);
                    p2bVar.n1.setGravity(17);
                    p2bVar.n1.setPadding(0, 0, 0, an.M(8.0f));
                    k79Var.addView(p2bVar.n1, tzg.c(40.0f, -1));
                    frameLayout2 = k79Var;
                } else {
                    frameLayout2 = new m2b(54, p2bVar.K0, context12, false);
                }
                return new yn9(frameLayout2);
            case 15:
                return new yn9(new bzb((czb) obj, ((czb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                View vl3Var = i == 0 ? new vl3(context13, false) : new vn6(context13);
                vl3Var.setLayoutParams(new bp9(-1, -2));
                return new yn9(vl3Var);
            default:
                return new yn9(new cpe((epe) obj, (Context) obj2));
        }
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                oa2 oa2Var = (oa2) obj;
                ey8 ey8Var = oa2Var.C1;
                boolean z = oa2Var.M;
                int i2 = pp9Var.f;
                View view = pp9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                vy8 vy8Var = (vy8) view;
                                vy8Var.setTag(1);
                                CharSequence charSequence = oa2Var.h0;
                                vy8Var.o(charSequence != null ? charSequence : "", qo6.M0(2131754467, null), false);
                                vy8Var.setTag(null);
                                if (!z) {
                                    vy8Var.e.a(ey8Var.b(-3), false);
                                }
                                oa2Var.x0(pp9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = pp9Var.b();
                            vy8 vy8Var2 = (vy8) view;
                            vy8Var2.setTag(1);
                            vy8Var2.a.a(oa2Var.q0, false);
                            int i3 = b2 - oa2Var.I0;
                            vy8Var2.o(oa2Var.c0[i3], qo6.M0(z ? 2131743502 : 2131747339, null), true);
                            vy8Var2.setTag(null);
                            if (oa2Var.z0 == b2) {
                                EditTextBoldCursor textView = vy8Var2.getTextView();
                                textView.requestFocus();
                                oa2Var.d.v(textView);
                                oa2Var.z0 = -1;
                            }
                            if (!z) {
                                vy8Var2.e.a(ey8Var.b(i3), false);
                            }
                            oa2Var.x0(b2, view);
                            break;
                        }
                    } else {
                        vy8 vy8Var3 = (vy8) view;
                        vy8Var3.setTag(1);
                        CharSequence charSequence2 = oa2Var.g0;
                        vy8Var3.o(charSequence2 != null ? charSequence2 : "", qo6.M0(2131746013, null), false);
                        vy8Var3.setTag(null);
                        vy8Var3.e.a(ey8Var.b(-2), false);
                        oa2Var.x0(pp9Var.b(), view);
                        break;
                    }
                } else {
                    vy8 vy8Var4 = (vy8) view;
                    vy8Var4.setTag(1);
                    CharSequence charSequence3 = oa2Var.f0;
                    vy8Var4.o(charSequence3 != null ? charSequence3 : "", qo6.M0(z ? 2131743500 : 2131746012, null), true);
                    vy8Var4.setTag(null);
                    oa2Var.x0(pp9Var.b(), view);
                    break;
                }
                break;
            case 2:
                if (pp9Var.f == 3) {
                    lod lodVar = (lod) pp9Var.a;
                    int b3 = pp9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.I) {
                        if (b3 != dataSettingsActivity.H) {
                            if (b3 != dataSettingsActivity.J) {
                                if (b3 != dataSettingsActivity.K) {
                                    if (b3 != dataSettingsActivity.N) {
                                        if (b3 == dataSettingsActivity.O) {
                                            boolean z2 = pxa.a;
                                            lodVar.setChecked(il6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = pxa.a;
                                        lodVar.setChecked(il6.e(2048));
                                        break;
                                    }
                                } else {
                                    lodVar.setChecked(pxa.x0);
                                    break;
                                }
                            } else {
                                lodVar.setChecked(pxa.w0);
                                break;
                            }
                        } else {
                            lodVar.setChecked(pxa.v0);
                            break;
                        }
                    } else {
                        lodVar.setChecked(pxa.y0);
                        break;
                    }
                }
                break;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (pp9Var.f == 3) {
                    lod lodVar2 = (lod) pp9Var.a;
                    int b4 = pp9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            lodVar2.setChecked(pxa.W0);
                            break;
                        }
                    } else {
                        lodVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // to9
    public final void z(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                oa2 oa2Var = (oa2) this.e;
                int i = pp9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((vy8) pp9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (oa2Var.a0) {
                            fa2 fa2Var = oa2Var.R;
                            if (fa2Var != null) {
                                fa2Var.f();
                            }
                            oa2Var.o0(true);
                        }
                        oa2Var.v1 = null;
                        textView.clearFocus();
                        oa2Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public ma2(au4 au4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = au4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ ma2(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public ma2(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
