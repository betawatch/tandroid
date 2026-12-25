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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ra2 extends tn9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public ra2(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        vl3 vl3Var = new vl3();
        vl3Var.a = uo6.M0(2131743620, null);
        vl3Var.b = uo6.M0(2131743612, null);
        vl3Var.c = (byte) 0;
        vl3Var.d = (byte) 0;
        vl3Var.e = true;
        vl3Var.f = false;
        vl3Var.g = (byte) 0;
        vl3Var.h = currentTimeMillis;
        vl3Var.i = false;
        vl3Var.j = false;
        vl3Var.k = 2;
        arrayList.add(vl3Var);
        vl3 vl3Var2 = new vl3();
        vl3Var2.a = uo6.M0(2131743619, null);
        vl3Var2.b = uo6.M0(2131743611, null);
        vl3Var2.c = (byte) 1;
        vl3Var2.d = (byte) 2;
        vl3Var2.e = false;
        vl3Var2.f = false;
        vl3Var2.g = (byte) 0;
        vl3Var2.h = currentTimeMillis - 3600;
        vl3Var2.i = false;
        vl3Var2.j = false;
        vl3Var2.k = -1;
        arrayList.add(vl3Var2);
        vl3 vl3Var3 = new vl3();
        vl3Var3.a = uo6.M0(2131743618, null);
        vl3Var3.b = uo6.M0(2131743610, null);
        vl3Var3.c = (byte) 2;
        vl3Var3.d = (byte) 3;
        vl3Var3.e = false;
        vl3Var3.f = true;
        vl3Var3.g = (byte) 0;
        vl3Var3.h = currentTimeMillis - 7200;
        vl3Var3.i = false;
        vl3Var3.j = true;
        vl3Var3.k = -1;
        arrayList.add(vl3Var3);
        vl3 vl3Var4 = new vl3();
        vl3Var4.a = uo6.M0(2131743617, null);
        vl3Var4.b = uo6.M0(2131743609, null);
        vl3Var4.c = (byte) 3;
        vl3Var4.d = (byte) 0;
        vl3Var4.e = false;
        vl3Var4.f = false;
        vl3Var4.g = (byte) 2;
        vl3Var4.h = currentTimeMillis - 10800;
        vl3Var4.i = false;
        vl3Var4.j = false;
        vl3Var4.k = -1;
        arrayList.add(vl3Var4);
        vl3 vl3Var5 = new vl3();
        vl3Var5.a = uo6.M0(2131743616, null);
        vl3Var5.b = uo6.M0(2131743608, null);
        vl3Var5.c = (byte) 4;
        vl3Var5.d = (byte) 0;
        vl3Var5.e = false;
        vl3Var5.f = false;
        vl3Var5.g = (byte) 1;
        vl3Var5.h = currentTimeMillis - 14400;
        vl3Var5.i = false;
        vl3Var5.j = false;
        vl3Var5.k = 2;
        arrayList.add(vl3Var5);
        vl3 vl3Var6 = new vl3();
        vl3Var6.a = uo6.M0(2131743615, null);
        vl3Var6.b = uo6.M0(2131743607, null);
        vl3Var6.c = (byte) 5;
        vl3Var6.d = (byte) 0;
        vl3Var6.e = false;
        vl3Var6.f = false;
        vl3Var6.g = (byte) 0;
        vl3Var6.h = currentTimeMillis - 18000;
        vl3Var6.i = false;
        vl3Var6.j = false;
        vl3Var6.k = -1;
        arrayList.add(vl3Var6);
        vl3 vl3Var7 = new vl3();
        vl3Var7.a = uo6.M0(2131743614, null);
        vl3Var7.b = uo6.M0(2131743606, null);
        vl3Var7.c = (byte) 6;
        vl3Var7.d = (byte) 0;
        vl3Var7.e = false;
        vl3Var7.f = false;
        vl3Var7.g = (byte) 0;
        vl3Var7.h = currentTimeMillis - 21600;
        vl3Var7.i = true;
        vl3Var7.j = false;
        vl3Var7.k = -1;
        arrayList.add(vl3Var7);
        vl3 vl3Var8 = new vl3();
        vl3Var8.a = uo6.M0(2131743613, null);
        vl3Var8.b = uo6.M0(2131743605, null);
        vl3Var8.c = (byte) 0;
        vl3Var8.d = (byte) 0;
        vl3Var8.e = false;
        vl3Var8.f = false;
        vl3Var8.g = (byte) 0;
        vl3Var8.h = currentTimeMillis - 25200;
        vl3Var8.i = true;
        vl3Var8.j = false;
        vl3Var8.k = -1;
        arrayList.add(vl3Var8);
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
    private final void G(vo9 vo9Var, int i) {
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
        int i31 = vo9Var.f;
        if (i31 == 0) {
            tr5 tr5Var = (tr5) vo9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                tr5Var.setText(uo6.M0(2131747474, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.I) {
                tr5Var.setText(uo6.M0(2131748861, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.O) {
                tr5Var.setText(uo6.M0(2131750808, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.Q) {
                tr5Var.setText(uo6.M0(2131747456, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.W) {
                tr5Var.setText(uo6.M0(2131745679, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.K) {
                tr5Var.setText(uo6.M0(2131742724, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.R) {
                tr5Var.setText(uo6.M0(2131753687, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    tr5Var.setText(uo6.M0(2131744892, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            a4c a4cVar = (a4c) vo9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = cq7.w1(i2).c4;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                a4cVar.f(uo6.M0(2131748857, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                a4cVar.f(uo6.M0(2131748856, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                a4cVar.f(uo6.M0(2131748858, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                a4cVar.g(uo6.M0(2131748860, null), uo6.M0(2131748859, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                a4cVar.f(uo6.M0(2131751713, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                a4cVar.f(uo6.M0(2131746792, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.T) {
                a4cVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                a4cVar.g(uo6.M0(2131747441, "NotificationsService"), uo6.M0(2131747438, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.N3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                a4cVar.g(uo6.M0(2131747440, "NotificationsServiceConnection"), uo6.M0(2131747439, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().r4.O3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                a4cVar.f(uo6.M0(2131753685, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().V, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                a4cVar.f(uo6.M0(2131753686, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().W, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                a4cVar.f(uo6.M0(2131753684, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().X, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                a4cVar.f(uo6.M0(2131748855, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.L) {
                a4cVar.f(uo6.M0(2131743063, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                a4cVar.f(uo6.M0(2131754255, "AllAccounts"), cq7.h1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            h4c h4cVar = (h4c) vo9Var.a;
            h4cVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                h4cVar.a(uo6.M0(2131745673, "ResetAllNotifications"), uo6.M0(2131743335, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    m4c m4cVar = (m4c) vo9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        m4cVar.setText(uo6.M0(2131744891, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            u5c u5cVar = (u5c) vo9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = cq7.w1(i30).c4;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.M) {
                String string = sharedPreferences2.getString("CallsRingtone", uo6.M0(2131751522, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = uo6.M0(2131747720, "NoSound");
                }
                u5cVar.c(uo6.M0(2131742686, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).a0, false);
                ((NotificationsSettingsActivity) this.e).a0 = false;
                return;
            }
            if (i != notificationsSettingsActivity4.L) {
                if (i == notificationsSettingsActivity4.U) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    u5cVar.c(uo6.M0(2131745837, "RepeatNotifications"), i32 == 0 ? uo6.M0(2131745836, "RepeatNotificationsNever") : i32 < 60 ? uo6.G(i32, "Minutes", new Object[0]) : uo6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).b0, false);
                    ((NotificationsSettingsActivity) this.e).b0 = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                u5cVar.c(uo6.M0(2131743063, "Vibrate"), uo6.M0(2131743062, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 1) {
                u5cVar.c(uo6.M0(2131743063, "Vibrate"), uo6.M0(2131744922, "Short"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 2) {
                u5cVar.c(uo6.M0(2131743063, "Vibrate"), uo6.M0(2131743061, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 3) {
                u5cVar.c(uo6.M0(2131743063, "Vibrate"), uo6.M0(2131748362, "Long"), ((NotificationsSettingsActivity) this.e).Z, true);
            } else if (i33 == 4) {
                u5cVar.c(uo6.M0(2131743063, "Vibrate"), uo6.M0(2131747386, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).Z, true);
            }
            ((NotificationsSettingsActivity) this.e).Z = false;
            return;
        }
        g48 g48Var = (g48) vo9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = cq7.w1(i15).c4;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = uo6.M0(2131747443, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = uo6.M0(2131747497, null);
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
                        M0 = uo6.M0(2131747501, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = uo6.M0(2131747486, null);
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
                            sb.append(uo6.M0(2131747457, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(uo6.M0(2131747459, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = uo6.e1(i21);
                            sb.append(uo6.a0("NotificationsOffUntil", null, 2131747458, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(uo6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(uo6.M0(2131743710, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(uo6.M0(2131747459, "NotificationsOff"));
                        } else {
                            sb.append(uo6.M0(2131747457, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(uo6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(uo6.M0(2131747459, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(uo6.M0(2131747500, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(uo6.M0(2131747499, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                g48Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = uo6.M0(2131747472, null);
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
        g48Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.F(r7).X() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(vo9 vo9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = vo9Var.f;
        View view = vo9Var.a;
        boolean z = true;
        if (i9 == 0) {
            a4c a4cVar = (a4c) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                a4cVar.f(uo6.M0(2131743322, null), xwa.B, false);
                return;
            }
            if (i == passcodeActivity.R) {
                a4cVar.f(uo6.M0(2131745403, null), xwa.y, false);
                return;
            }
            if (i != passcodeActivity.O) {
                if (i == passcodeActivity.N) {
                    String M0 = uo6.M0(2131742608, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    a4cVar.f(M0, c.F(i3).Y(), false);
                    return;
                }
                return;
            }
            String M02 = uo6.M0(2131742609, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.F(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            a4cVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            u5c u5cVar = (u5c) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                u5cVar.b(uo6.M0(2131752487, null), true);
                if (xwa.q.isEmpty()) {
                    int i10 = d7c.y6;
                    u5cVar.setTag(Integer.valueOf(i10));
                    f8c.X(u5cVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = d7c.A6;
                    u5cVar.setTag(Integer.valueOf(i11));
                    f8c.X(u5cVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = xwa.w;
                u5cVar.c(uo6.M0(2131753754, null), i12 == 0 ? uo6.a0("AutoLockDisabled", null, 2131753753, new Object[0]) : i12 < 3600 ? uo6.a0("AutoLockInTime", null, 2131753752, uo6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? uo6.a0("AutoLockInTime", null, 2131753752, uo6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : uo6.a0("AutoLockInTime", null, 2131753752, uo6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = d7c.A6;
                u5cVar.setTag(Integer.valueOf(i13));
                f8c.X(u5cVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                u5cVar.b(uo6.M0(2131751356, null), false);
                int i14 = d7c.k7;
                u5cVar.setTag(Integer.valueOf(i14));
                f8c.X(u5cVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    me8 me8Var = (me8) view;
                    me8Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    me8Var.a.d();
                    return;
                }
                return;
            }
            tr5 tr5Var = (tr5) view;
            tr5Var.setHeight(46);
            if (i == passcodeActivity.Q) {
                tr5Var.setText(uo6.M0(2131745405, null));
                return;
            } else {
                if (i == passcodeActivity.M) {
                    tr5Var.setText(uo6.M0(2131742521, null));
                    return;
                }
                return;
            }
        }
        m4c m4cVar = (m4c) view;
        if (i == passcodeActivity.K) {
            m4cVar.setText(uo6.M0(2131747220, null));
            m4cVar.setBackground(null);
            m4cVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.L) {
            m4cVar.setText(uo6.M0(2131753751, null));
            m4cVar.getTextView().setGravity(uo6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            m4cVar.setText(uo6.M0(2131742520, null));
            m4cVar.getTextView().setGravity(uo6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.S) {
            m4cVar.setText(uo6.M0(2131745404, null));
            m4cVar.getTextView().setGravity(uo6.a0 ? 5 : 3);
        }
    }

    private final void I(vo9 vo9Var, int i) {
        xo8 xo8Var = (xo8) this.e;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                go8 go8Var = (go8) view;
                go8Var.setTag(Integer.valueOf(i));
                if (i == xo8Var.H) {
                    go8Var.a(xo8Var.R, uo6.M0(2131743561, null));
                    return;
                } else {
                    if (i == xo8Var.I) {
                        go8Var.a(xo8Var.S, uo6.M0(2131743562, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        ho8 ho8Var = (ho8) view;
        ho8Var.setTag(Integer.valueOf(i));
        if (i == xo8Var.b) {
            ho8Var.a(uo6.M0(2131751049, null), 0, xo8Var.K);
            return;
        }
        if (i == xo8Var.r) {
            ho8Var.a(uo6.M0(2131748944, null), -100, xo8Var.T);
            return;
        }
        if (i == xo8Var.d) {
            ho8Var.a(uo6.M0(2131751692, null), -100, xo8Var.M);
            return;
        }
        if (i == xo8Var.c) {
            ho8Var.a(uo6.M0(2131750780, null), -100, xo8Var.L);
            return;
        }
        if (i == xo8Var.f) {
            ho8Var.a(uo6.M0(2131742295, null), -100, xo8Var.N);
            return;
        }
        if (i == xo8Var.e) {
            ho8Var.a(uo6.M0(2131745509, null), -100, xo8Var.O);
            return;
        }
        if (i == xo8Var.w) {
            ho8Var.a(uo6.M0(2131742970, null), 0, xo8Var.V);
            return;
        }
        if (i == xo8Var.s) {
            ho8Var.a(uo6.M0(2131745021, null), -100, xo8Var.U);
            return;
        }
        if (i == xo8Var.x) {
            ho8Var.a(uo6.M0(2131749183, null), 0, xo8Var.W);
            return;
        }
        if (i == xo8Var.y) {
            ho8Var.a(uo6.M0(2131744923, null), 0, xo8Var.b0);
        } else if (i == xo8Var.h) {
            ho8Var.a(uo6.M0(2131750769, null), 0, xo8Var.P);
        } else if (i == xo8Var.n) {
            ho8Var.a(uo6.M0(2131744820, null), 0, xo8Var.Q);
        }
    }

    private final void J(vo9 vo9Var, int i) {
        boolean R0;
        gp8 gp8Var = (gp8) this.e;
        b17 b17Var = gp8Var.N;
        ArrayList arrayList = gp8Var.n;
        ArrayList arrayList2 = gp8Var.c;
        HashMap hashMap = gp8Var.b;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 == 0) {
            yn8 yn8Var = (yn8) view;
            yn8Var.setItemSize(gp8Var.V);
            yn8Var.setUnderColor(d7c.v0(null, gp8Var.y0, false));
            yg0 imageView = yn8Var.getImageView();
            yn8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (b17Var != null) {
                l17 l17Var = (l17) b17Var.e.get(i);
                yn8Var.h(l17Var, arrayList2.size() > 1, true, false, false);
                int i3 = l17Var.C;
                yn8Var.e(gp8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                R0 = PhotoViewer.R0(l17Var.I);
            } else {
                p17 p17Var = (p17) gp8Var.f.get(i);
                yn8Var.i(p17Var);
                yn8Var.getVideoInfoContainer().setVisibility(4);
                yn8Var.e(gp8Var.e ? arrayList2.indexOf(p17Var.B) : -1, hashMap.containsKey(p17Var.B), false);
                R0 = PhotoViewer.R0(p17Var.g());
            }
            imageView.getImageReceiver().u0(!R0, true);
            yn8Var.getCheckBox().setVisibility((gp8Var.X != 0 || R0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = gp8Var.V;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            l17 l17Var2 = (l17) b17Var.e.get(i);
            zwa zwaVar = (zwa) view;
            zwaVar.setPhotoEntry(l17Var2);
            zwaVar.b(hashMap.containsKey(Integer.valueOf(l17Var2.C)), false);
            zwaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            w3c w3cVar = (w3c) view;
            if (i < arrayList.size()) {
                w3cVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                w3cVar.o(R.drawable.msg_clear_recent, uo6.M0(2131751990, null), false);
            }
        }
    }

    private final void K(vo9 vo9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        lp8 lp8Var = (lp8) vo9Var.a;
        int M = cn.M(85.0f);
        int M2 = i != 0 ? cn.M(6.0f) : 0;
        lp8Var.f = M;
        dl2 dl2Var = lp8Var.c;
        yg0 yg0Var = lp8Var.a;
        kp8 kp8Var = lp8Var.e;
        lp8Var.h = M2;
        ((FrameLayout.LayoutParams) lp8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) yg0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) kp8Var.getLayoutParams()).rightMargin = M2;
        yg0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof l17)) {
            if (obj instanceof p17) {
                p17 p17Var = (p17) obj;
                lp8Var.setTag(p17Var);
                lp8Var.setImage(p17Var);
                kp8Var.setVisibility(4);
                dl2Var.a.f(-1, true, false);
                dl2Var.setVisibility(0);
                return;
            }
            return;
        }
        l17 l17Var = (l17) obj;
        int i2 = l17Var.C;
        lp8Var.setTag(l17Var);
        kp8Var.setVisibility(4);
        String str = l17Var.c;
        if (str != null) {
            yg0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (l17Var.I != null) {
            yg0Var.s(l17Var.J, l17Var.K, true);
            if (!l17Var.b || l17Var.d()) {
                StringBuilder l = bxb.l(i2, "thumb://", ":");
                l.append(l17Var.I);
                yg0Var.p(l.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                kp8Var.setVisibility(0);
                lp8Var.d.setText(cn.h0(l17Var.E, false, false));
                yg0Var.p("vthumb://" + i2 + ":" + l17Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            yg0Var.setImageResource(R.drawable.nophotos);
        }
        dl2Var.a.f(-1, true, false);
        dl2Var.setVisibility(0);
    }

    private final void L(vo9 vo9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.I;
        ArrayList arrayList2 = proxyListActivity.J;
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        switch (i4) {
            case 1:
                u5c u5cVar = (u5c) view;
                f8c.X(u5cVar.getTextView(), d7c.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    u5cVar.b(uo6.M0(2131754384, null), proxyListActivity.H != -1);
                    break;
                } else if (i == proxyListActivity.H) {
                    f8c.X(u5cVar.getTextView(), d7c.j7, null);
                    u5cVar.b(uo6.M0(2131751503, null), false);
                    break;
                }
                break;
            case 2:
                tr5 tr5Var = (tr5) view;
                if (i == proxyListActivity.h) {
                    tr5Var.setText(uo6.M0(2131746169, null));
                    break;
                }
                break;
            case 3:
                a4c a4cVar = (a4c) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    a4cVar.f(uo6.M0(2131743232, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    a4cVar.f(uo6.M0(2131743234, null), xwa.W0, true);
                    break;
                }
                break;
            case 4:
                m4c m4cVar = (m4c) view;
                if (i == proxyListActivity.y) {
                    m4cVar.setText(uo6.M0(2131746167, null));
                    break;
                }
                break;
            case 5:
                ae9 ae9Var = (ae9) view;
                wwa wwaVar = (wwa) arrayList2.get(i - proxyListActivity.n);
                ae9Var.setProxy(wwaVar);
                ae9Var.setChecked(xwa.x1 == wwaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                ae9Var.h = contains;
                ae9Var.f.a(contains, false);
                ae9Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    m5b m5bVar = (m5b) view;
                    ArrayList arrayList3 = new ArrayList(be9.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = uo6.a0(null, null, 2131746166, arrayList3.get(i5));
                    }
                    m5bVar.setCallback(new qe8((byte) 19));
                    m5bVar.b(xwa.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(vo9 vo9Var, int i) {
        byb bybVar = (byb) vo9Var.a;
        cyb cybVar = (cyb) this.d;
        ArrayList arrayList = cybVar.x;
        String str = arrayList == null ? null : ((e57) arrayList.get(i)).a;
        int direction = cybVar.getDirection();
        int i2 = byb.h;
        bybVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            bybVar.setImageDrawable(s24.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = bybVar.b;
                if (!(drawable instanceof rn) || ((rn) drawable).h() != parseLong) {
                    bybVar.setImageDrawable(rn.m(yuc.w0, parseLong, null, bybVar.f.d()));
                }
            } catch (Exception unused) {
                bybVar.setImageDrawable(null);
            }
        }
        if (bybVar.d != direction) {
            bybVar.d = direction;
            bybVar.requestLayout();
        }
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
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
                int b2 = vo9Var.b();
                ta2 ta2Var = (ta2) obj;
                if (b2 == ta2Var.J0 || b2 == ta2Var.V0 || b2 == ta2Var.Q0 || b2 == ta2Var.U0 || b2 == ta2Var.R0 || b2 == ta2Var.W0 || b2 == ta2Var.S0 || b2 == ta2Var.T0 || b2 == ta2Var.X0 || b2 == ta2Var.Y0 || b2 == ta2Var.c1.b || b2 == ta2Var.b1.b || b2 == ta2Var.a1) {
                    break;
                }
                break;
            case 1:
                int b3 = vo9Var.b();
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
                int b4 = vo9Var.b();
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
                if (k09.G(3)[vo9Var.f] == 1) {
                    break;
                }
                break;
            case 6:
                int b5 = vo9Var.b();
                ev6 ev6Var = (ev6) obj;
                if (b5 == ev6Var.c || b5 == ev6Var.d || b5 == ev6Var.e || b5 == ev6Var.f || b5 == ev6Var.h || b5 == ev6Var.r) {
                    break;
                }
                break;
            case 7:
                int b6 = vo9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 != notificationsSettingsActivity.y && b6 != notificationsSettingsActivity.H && b6 != notificationsSettingsActivity.I && b6 != notificationsSettingsActivity.O && b6 != notificationsSettingsActivity.Q && b6 != notificationsSettingsActivity.W && b6 != notificationsSettingsActivity.R && b6 != notificationsSettingsActivity.P && b6 != notificationsSettingsActivity.V && b6 != notificationsSettingsActivity.J && b6 != notificationsSettingsActivity.K && b6 != notificationsSettingsActivity.S && b6 != notificationsSettingsActivity.r && b6 != notificationsSettingsActivity.s && b6 != notificationsSettingsActivity.X && b6 != notificationsSettingsActivity.N) {
                    break;
                }
                break;
            case 8:
                int b7 = vo9Var.b();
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
                gp8 gp8Var = (gp8) obj;
                if (gp8Var.N == null) {
                    if (TextUtils.isEmpty(gp8Var.w)) {
                        if (vo9Var.f != 3) {
                        }
                    } else if (vo9Var.b() >= gp8Var.f.size()) {
                    }
                }
                break;
            case 13:
                int b8 = vo9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i16 = proxyListActivity.useProxyRow;
                if (b8 != i16 && b8 != proxyListActivity.w) {
                    i17 = proxyListActivity.proxyAddRow;
                    if (b8 != i17 && b8 != proxyListActivity.H && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 14:
                if (vo9Var.f == 0) {
                    break;
                }
                break;
            case 16:
                if (vo9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        v3b v3bVar;
        v3b v3bVar2;
        v3b v3bVar3;
        v3b v3bVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.I.size();
        v3bVar = ((e) proxyListActivity).simpleActionBar;
        boolean N = v3bVar.N();
        if (size <= 0) {
            if (N) {
                v3bVar2 = ((e) proxyListActivity).simpleActionBar;
                v3bVar2.M();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        v3bVar3 = ((e) proxyListActivity).simpleActionBar;
        v3bVar3.Z(size, N);
        if (N) {
            return;
        }
        v3bVar4 = ((e) proxyListActivity).simpleActionBar;
        v3bVar4.g0();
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
        wwa wwaVar = (wwa) proxyListActivity.J.get(i - i2);
        if (arrayList.contains(wwaVar)) {
            arrayList.remove(wwaVar);
        } else {
            arrayList.add(wwaVar);
        }
        h(i, 1);
        E();
    }

    @Override // zn9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ta2) obj).f1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).X;
            case 3:
                return ((ap4) obj).h.size();
            case 4:
                int size = ((xp4) obj).t1.size();
                return size < 10 ? size + 1 : size;
            case 5:
                return ((fu4) obj).I.size();
            case 6:
                return ((ev6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).Y;
            case 8:
                return ((PasscodeActivity) obj).T;
            case 9:
                if (((rn8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 10:
                return ((xo8) obj).J;
            case 11:
                gp8 gp8Var = (gp8) obj;
                ArrayList arrayList = gp8Var.n;
                ArrayList arrayList2 = gp8Var.f;
                b17 b17Var = gp8Var.N;
                if (b17Var != null) {
                    return b17Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!gp8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(gp8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                ct8 ct8Var = photoViewer.d;
                if (ct8Var == null || ct8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return pq6.g() + 1;
            case 15:
                ArrayList arrayList3 = ((cyb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((n4d) obj).h.size();
        }
    }

    @Override // zn9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((ap4) obj).p0.get(i);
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
                return ((wwa) proxyListActivity.J.get(i - r2)).hashCode();
            case 15:
                if (((cyb) this.d).x == null) {
                    return 0L;
                }
                return ((e57) r2.get(i)).a.hashCode();
            case 17:
                i2 = ((k4d) ((n4d) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // zn9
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
                ta2 ta2Var = (ta2) obj;
                if (i == ta2Var.Q0 || i == ta2Var.U0 || i == ta2Var.V0 || i == ta2Var.R0 || i == ta2Var.S0 || i == ta2Var.T0 || i == ta2Var.W0 || i == ta2Var.b1.b || i == ta2Var.c1.b) {
                    return 10;
                }
                if (i == ta2Var.A0 || i == ta2Var.H0 || i == ta2Var.L0 || i == ta2Var.D0) {
                    return 0;
                }
                if (i == ta2Var.G0) {
                    return 1;
                }
                if (i == ta2Var.K0 || i == ta2Var.M0 || i == ta2Var.F0 || i == ta2Var.Z0) {
                    return 2;
                }
                if (i == ta2Var.J0 || i == ta2Var.X0 || i == ta2Var.a1) {
                    return 3;
                }
                if (i == ta2Var.B0) {
                    return 4;
                }
                if (i == ta2Var.C0) {
                    return 11;
                }
                if (i == ta2Var.E0) {
                    return 7;
                }
                if (i == ta2Var.N0 || i == ta2Var.O0 || i == ta2Var.Y0) {
                    return 6;
                }
                if (i == ta2Var.P0) {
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
                return k09.F(((xt4) ((fu4) obj).I.get(i)).b);
            case 6:
                ev6 ev6Var = (ev6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == ev6Var.c || i == ev6Var.d || i == ev6Var.e || i == ev6Var.f || i == ev6Var.h) {
                    return 1;
                }
                if (i == ev6Var.n) {
                    return 2;
                }
                return i != ev6Var.r ? 4 : 3;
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
                xo8 xo8Var = (xo8) obj;
                return (i == xo8Var.H || i == xo8Var.I) ? 1 : 0;
            case 11:
                gp8 gp8Var = (gp8) obj;
                ArrayList arrayList = gp8Var.f;
                if (gp8Var.c0) {
                    return 2;
                }
                if (gp8Var.N == null) {
                    if (arrayList.isEmpty()) {
                        return i == gp8Var.n.size() ? 4 : 3;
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        String i0;
        int i2;
        int i3;
        int i4;
        int i5;
        String M0;
        int i6;
        int i7;
        fx3 o;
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
        fx3 o2;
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
        w3c w3cVar;
        int i32;
        TextView textView;
        m4d m4dVar;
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
                ta2 ta2Var = (ta2) obj2;
                boolean z8 = ta2Var.t0;
                pxc pxcVar = ta2Var.b1;
                pxc pxcVar2 = ta2Var.c1;
                z6c z6cVar = ta2Var.c;
                boolean z9 = ta2Var.M;
                int i35 = vo9Var.f;
                View view = vo9Var.a;
                if (i35 != 0) {
                    if (i35 != 6) {
                        if (i35 != 2) {
                            if (i35 != 3) {
                                if (i35 != 9) {
                                    if (i35 == 10) {
                                        yx8 yx8Var = (yx8) view;
                                        yx8Var.setDivider(false);
                                        if (i == ta2Var.Q0) {
                                            yx8Var.a(uo6.M0(2131746688, null), uo6.M0(2131746687, null), wx5.c, R.drawable.filled_poll_view_24, !ta2Var.p0);
                                        } else {
                                            if (i == ta2Var.U0) {
                                                yx8Var.a(uo6.M0(2131746713, null), uo6.M0(2131746712, null), wx5.f, R.drawable.filled_poll_multiple_24, ta2Var.q0);
                                            } else if (i == ta2Var.S0) {
                                                yx8Var.a(uo6.M0(2131746711, null), uo6.M0(2131746710, null), wx5.w, R.drawable.filled_poll_revote_24, ta2Var.j0);
                                            } else if (i == ta2Var.R0) {
                                                yx8Var.a(uo6.M0(2131746715, null), uo6.M0(2131746714, null), wx5.s, R.drawable.filled_poll_add_24, ta2Var.l0);
                                            } else if (i == ta2Var.T0) {
                                                yx8Var.a(uo6.M0(2131746686, null), uo6.M0(2131746685, null), wx5.h, R.drawable.filled_poll_shuffle_24, ta2Var.k0);
                                            } else if (i == ta2Var.V0) {
                                                yx8Var.a(uo6.M0(2131746690, null), uo6.M0(2131746689, null), wx5.n, R.drawable.filled_poll_correct_24, ta2Var.r0);
                                            } else if (i == pxcVar2.b) {
                                                yx8Var.a(uo6.M0(2131746701, null), uo6.M0(2131746700, null), wx5.e, R.drawable.filled_location, pxcVar2.a);
                                            } else if (i == pxcVar.b) {
                                                yx8Var.a(uo6.M0(2131746693, null), uo6.M0(2131746692, null), wx5.d, R.drawable.msg_folders_groups, pxcVar.a);
                                            } else if (i == ta2Var.W0) {
                                                yx8Var.a(uo6.M0(2131746699, null), uo6.M0(2131746698, null), wx5.r, R.drawable.filled_poll_deadline_24, (ta2Var.m0 == 0 && ta2Var.n0 == 0) ? false : true);
                                                yx8Var = yx8Var;
                                                yx8Var.setDivider((ta2Var.m0 == 0 && ta2Var.n0 == 0) ? false : true);
                                            }
                                            yx8Var = yx8Var;
                                        }
                                        if (i == ta2Var.V0) {
                                            yx8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == ta2Var.R0) {
                                            Switch checkBox = yx8Var.getCheckBox();
                                            if (!ta2Var.r0 && !ta2Var.p0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            yx8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view.requestLayout();
                                    break;
                                }
                            } else {
                                w3c w3cVar2 = (w3c) view;
                                if (i == ta2Var.a1) {
                                    String M04 = uo6.M0(2131746709, null);
                                    ArrayList arrayList = ta2Var.e1;
                                    if (arrayList.isEmpty()) {
                                        i0 = uo6.M0(2131745373, null);
                                        z = false;
                                    } else {
                                        z = false;
                                        i0 = arrayList.size() == 1 ? uo6.i0(2131750439, (String) arrayList.get(0)) : uo6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    w3cVar2.q(M04, i0, z, true);
                                    break;
                                } else if (i == ta2Var.X0) {
                                    ta2Var.i0(w3cVar2, false);
                                    break;
                                } else {
                                    w3cVar2.g(-1, d7c.Rl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int u0 = d7c.u0(d7c.H6, z6cVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.e7, z6cVar), mode));
                                    ta2Var.D1 = drawable;
                                    ta2Var.E1 = drawable2;
                                    w3cVar2.p(uo6.M0(z9 ? 2131743515 : 2131754464, null), new qr2(drawable, drawable2), false);
                                    w3cVar2.y = 20;
                                    w3cVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            m4c m4cVar = (m4c) view;
                            m4cVar.setFixedSize(0);
                            new qr2(new ColorDrawable(d7c.u0(d7c.U6, z6cVar)), d7c.Y0(context, R.drawable.greydivider_bottom, d7c.V6)).x = true;
                            if (i == ta2Var.F0) {
                                m4cVar.setText(uo6.M0(2131754465, null));
                                break;
                            } else if (i == ta2Var.M0) {
                                m4cVar.setFixedSize(12);
                                m4cVar.setText(null);
                                break;
                            } else {
                                int i36 = ta2Var.b0 - ta2Var.e0;
                                if (i36 <= 0) {
                                    m4cVar.setText(uo6.M0(z9 ? 2131743555 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    m4cVar.setText(uo6.H(',', "TodoNewTaskInfo", i36));
                                    break;
                                } else if (i == ta2Var.Z0) {
                                    m4cVar.setText(uo6.M0(2131746702, null));
                                    break;
                                } else {
                                    m4cVar.setText(uo6.a0(null, null, 2131754463, uo6.G(i36, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        a4c a4cVar = (a4c) view;
                        if (i == ta2Var.N0) {
                            a4cVar.f(uo6.M0(2131743540, null), ta2Var.u0, ta2Var.O0 != -1);
                            a4cVar.e(null, true);
                            break;
                        } else if (i == ta2Var.O0) {
                            a4cVar.f(uo6.M0(2131743539, null), ta2Var.v0, false);
                            a4cVar.e(null, true);
                            break;
                        } else if (i == ta2Var.Y0) {
                            a4cVar.f(uo6.M0(2131746703, null), ta2Var.o0, false);
                            a4cVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    tr5 tr5Var = (tr5) view;
                    if (i == ta2Var.A0) {
                        tr5Var.getTextView().setGravity(19);
                        tr5Var.setText(uo6.M0(z9 ? 2131743501 : 2131746729, null));
                        break;
                    } else if (i == ta2Var.D0) {
                        tr5Var.getTextView().setGravity(19);
                        tr5Var.setText(uo6.M0(2131754466, null));
                        break;
                    } else {
                        tr5Var.getTextView().setGravity((uo6.a0 ? 5 : 3) | 16);
                        if (i == ta2Var.H0) {
                            if (z8) {
                                tr5Var.setText(uo6.M0(2131746011, null));
                                break;
                            } else {
                                tr5Var.setText(uo6.M0(z9 ? 2131743519 : 2131754199, null));
                                break;
                            }
                        } else if (i == ta2Var.L0) {
                            tr5Var.setText(uo6.M0(2131745051, null));
                            break;
                        }
                    }
                }
                break;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i37 = dataAutoDownloadActivity.f;
                fx3 fx3Var = dataAutoDownloadActivity.K;
                int i38 = vo9Var.f;
                View view2 = vo9Var.a;
                if (i38 != 0) {
                    if (i38 != 2) {
                        if (i38 != 3) {
                            if (i38 != 4) {
                                if (i38 == 5) {
                                    m4c m4cVar2 = (m4c) view2;
                                    if (i == dataAutoDownloadActivity.x) {
                                        m4cVar2.setText(uo6.M0(2131753797, null));
                                        m4cVar2.setFixedSize(0);
                                        m4cVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i37 == 0) {
                                                m4cVar2.setText(uo6.M0(2131753777, null));
                                            } else if (i37 == 1) {
                                                m4cVar2.setText(uo6.M0(2131753772, null));
                                            } else if (i37 == 2) {
                                                m4cVar2.setText(uo6.M0(2131753775, null));
                                            }
                                            m4cVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            m4cVar2.setText(null);
                                            m4cVar2.setFixedSize(12);
                                            m4cVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                g48 g48Var = (g48) view2;
                                g48Var.setDrawLine(true);
                                i3 = dataAutoDownloadActivity.photosRow;
                                if (i == i3) {
                                    M0 = uo6.M0(2131753771, null);
                                    i6 = 1;
                                } else {
                                    i4 = dataAutoDownloadActivity.videosRow;
                                    if (i == i4) {
                                        M0 = uo6.M0(2131753760, null);
                                        i6 = 4;
                                    } else {
                                        i5 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i5) {
                                            M0 = uo6.M0(2131753763, null);
                                            g48Var.setDrawLine(false);
                                            i6 = -1;
                                        } else {
                                            M0 = uo6.M0(2131753792, null);
                                            i6 = 8;
                                        }
                                    }
                                }
                                if (i37 == 0) {
                                    i14 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = gx3.q(i14).n();
                                } else if (i37 == 1) {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = gx3.q(i8).p();
                                } else {
                                    i7 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = gx3.q(i7).o();
                                }
                                long j = o.b[gx3.x(i6)];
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
                                                    sb.append(uo6.M0(2131753795, null));
                                                } else if (i39 == 1) {
                                                    sb.append(uo6.M0(2131753768, null));
                                                } else if (i39 == 2) {
                                                    sb.append(uo6.M0(2131753789, null));
                                                } else if (i39 == 3) {
                                                    sb.append(uo6.M0(2131753796, null));
                                                }
                                                i10++;
                                            }
                                            i39++;
                                        } else if (i10 == 4) {
                                            sb.setLength(0);
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            if (i == i12) {
                                                sb.append(uo6.M0(2131753780, null));
                                            } else {
                                                sb.append(uo6.a0("AutoDownloadUpToOnAllChats", null, 2131753761, cn.j0(j, false, false)));
                                            }
                                        } else if (i10 == 0) {
                                            sb.append(uo6.M0(2131753782, null));
                                        } else {
                                            i11 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i11 ? new StringBuilder(uo6.a0("AutoDownloadOnFor", null, 2131753779, sb.toString())) : new StringBuilder(uo6.a0("AutoDownloadOnUpToFor", null, 2131753774, cn.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(uo6.a0("AutoDownloadOn", null, 2131753781, sb.toString()));
                                    i10 = 1;
                                } else {
                                    sb = new StringBuilder(uo6.a0("AutoDownloadOff", null, 2131753782, sb.toString()));
                                    i10 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    g48Var.setChecked(i10 != 0);
                                }
                                boolean z10 = i10 != 0;
                                i13 = dataAutoDownloadActivity.storiesRow;
                                g48Var.b(M0, sb, 0, z10, 0, true, i != i13, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.z0((m5b) view2);
                            break;
                        }
                    } else {
                        tr5 tr5Var2 = (tr5) view2;
                        if (i == dataAutoDownloadActivity.r) {
                            tr5Var2.setText(uo6.M0(2131753793, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            tr5Var2.setText(uo6.M0(2131753762, null));
                            break;
                        }
                    }
                } else {
                    a4c a4cVar2 = (a4c) view2;
                    i2 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i2) {
                        a4cVar2.setDrawCheckRipple(true);
                        a4cVar2.f(uo6.M0(2131753784, null), fx3Var.g, false);
                        a4cVar2.setTag(Integer.valueOf(fx3Var.g ? d7c.Z5 : d7c.Y5));
                        f8c.h(fx3Var.g ? d7c.Z5 : d7c.Y5, null, a4cVar2);
                        break;
                    }
                }
                break;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i40 = vo9Var.f;
                View view3 = vo9Var.a;
                switch (i40) {
                    case 1:
                        u5c u5cVar = (u5c) view3;
                        u5cVar.setCanDisable(false);
                        f8c.X(u5cVar.getTextView(), d7c.A6, null);
                        i15 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i15) {
                            u5cVar.setIcon(0);
                            int i41 = cq7.g1().getInt("VoipDataSaving", t6d.c());
                            u5cVar.c(uo6.M0(2131742674, null), i41 != 0 ? i41 != 1 ? i41 != 2 ? i41 != 3 ? null : uo6.M0(2131743242, null) : uo6.M0(2131743245, null) : uo6.M0(2131743243, null) : uo6.M0(2131743244, null), dataSettingsActivity.Y, true);
                            dataSettingsActivity.Y = false;
                            break;
                        } else {
                            i16 = dataSettingsActivity.proxyRow;
                            if (i == i16) {
                                u5cVar.setIcon(0);
                                u5cVar.b(uo6.M0(2131746165, null), false);
                                break;
                            } else {
                                i17 = dataSettingsActivity.resetDownloadRow;
                                if (i == i17) {
                                    u5cVar.setIcon(0);
                                    u5cVar.setCanDisable(true);
                                    f8c.X(u5cVar.getTextView(), d7c.j7, null);
                                    u5cVar.b(uo6.M0(2131745672, null), false);
                                    break;
                                } else {
                                    i18 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i18) {
                                        u5cVar.setIcon(0);
                                        u5cVar.b(uo6.M0(2131746407, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        tr5 tr5Var3 = (tr5) view3;
                        if (i == dataSettingsActivity.d) {
                            tr5Var3.setText(uo6.M0(2131753721, null));
                            break;
                        } else if (i == 0) {
                            tr5Var3.setText(uo6.M0(2131751599, null));
                            break;
                        } else if (i == dataSettingsActivity.Q) {
                            tr5Var3.setText(uo6.M0(2131752539, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            tr5Var3.setText(uo6.M0(2131746175, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            tr5Var3.setText(uo6.M0(2131743887, null));
                            break;
                        } else if (i == dataSettingsActivity.M) {
                            tr5Var3.setText(uo6.M0(2131753718, null));
                            break;
                        } else if (i == dataSettingsActivity.V) {
                            tr5Var3.setText(uo6.M0(2131745480, null));
                            break;
                        }
                        break;
                    case 3:
                        a4c a4cVar3 = (a4c) view3;
                        if (i == dataSettingsActivity.H) {
                            a4cVar3.f(uo6.M0(2131751067, null), xwa.v0, dataSettingsActivity.J != -1);
                            break;
                        } else if (i != dataSettingsActivity.I) {
                            if (i == dataSettingsActivity.K) {
                                a4cVar3.f("(beta only) Show MKV as Video", xwa.x0, true);
                                break;
                            } else if (i == dataSettingsActivity.J) {
                                a4cVar3.f("(beta only) Stream All Videos", xwa.w0, false);
                                break;
                            } else if (i == dataSettingsActivity.N) {
                                String M05 = uo6.M0(2131753719, null);
                                boolean z11 = xwa.a;
                                a4cVar3.f(M05, ml6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.O) {
                                String M06 = uo6.M0(2131753717, null);
                                boolean z12 = xwa.a;
                                a4cVar3.f(M06, ml6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        m4c m4cVar3 = (m4c) view3;
                        if (i == dataSettingsActivity.L) {
                            m4cVar3.setText(uo6.M0(2131751081, null));
                            break;
                        }
                        break;
                    case 5:
                        g48 g48Var2 = (g48) view3;
                        i19 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i19) {
                            M03 = uo6.M0(2131745481, null);
                            maa maaVar = plf.a;
                            i31 = ((e) dataSettingsActivity).currentAccount;
                            c = maaVar.c(i31);
                            a = plf.a.a();
                        } else {
                            i20 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i20) {
                                M03 = uo6.M0(2131745488, null);
                                maa maaVar2 = plf.b;
                                i30 = ((e) dataSettingsActivity).currentAccount;
                                c = maaVar2.c(i30);
                                a = plf.b.a();
                            } else {
                                i21 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i21) {
                                    M03 = uo6.M0(2131745490, null);
                                    maa maaVar3 = plf.c;
                                    i29 = ((e) dataSettingsActivity).currentAccount;
                                    c = maaVar3.c(i29);
                                    z3 = plf.c.a();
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
                                                    sb2.append(uo6.M0(2131747766, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(uo6.M0(2131753770, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(uo6.M0(2131753759, null));
                                                        sb2.append(String.format(" (%1$s)", cn.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(uo6.M0(2131753791, null));
                                                        sb2.append(String.format(" (%1$s)", cn.j0(jArr[gx3.x(8)], true, false)));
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
                                    g48Var2.setAnimationsEnabled(true);
                                    g48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = uo6.M0(2131742230, null);
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = gx3.q(i27).Q.g;
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = gx3.q(i28).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = uo6.M0(2131742232, null);
                                        i25 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = gx3.q(i25).R.g;
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = gx3.q(i26).p();
                                    } else {
                                        M02 = uo6.M0(2131742231, null);
                                        i22 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = gx3.q(i22).S.g;
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = gx3.q(i23).o();
                                        i24 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i24 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        g48Var2.setAnimationsEnabled(true);
                                        g48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    g48Var2.setAnimationsEnabled(true);
                                    g48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        g48Var2.setAnimationsEnabled(true);
                        g48Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        w3c w3cVar3 = (w3c) view3;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.a0) {
                                w3cVar3.r(uo6.M0(2131744269, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                w3cVar = w3cVar3;
                                w3cVar.h(45, true, dataSettingsActivity.Z);
                            } else {
                                w3cVar = w3cVar3;
                                String M07 = uo6.M0(2131744269, null);
                                long j2 = dataSettingsActivity.b0;
                                w3cVar.r(M07, j2 <= 0 ? "" : cn.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                w3cVar.h(45, false, dataSettingsActivity.Z);
                            }
                            dataSettingsActivity.Z = false;
                        } else {
                            w3cVar = w3cVar3;
                            if (i == dataSettingsActivity.w) {
                                i32 = ((e) dataSettingsActivity).currentAccount;
                                qkb c4 = qkb.c(i32);
                                w3cVar.r(uo6.M0(2131747932, null), cn.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(xwa.c0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i34 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i34)).getAbsolutePath();
                                                if (absolutePath2.startsWith(xwa.c0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    w3cVar.r(uo6.M0(2131744273, null), uo6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748830 : 2131745402, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                w3cVar = w3cVar;
                            }
                        }
                        w3cVar.setOffsetFromImage(64);
                        break;
                }
            case 3:
                xo4 xo4Var = (xo4) vo9Var.a;
                int id = xo4Var.b != null ? xo4Var.getId() : -1;
                vo4 vo4Var = (vo4) ((ap4) obj2).h.get(i);
                xo4Var.b = vo4Var;
                xo4Var.e = i;
                xo4Var.setContentDescription(vo4Var.b);
                xo4Var.requestLayout();
                boolean z18 = xo4Var.n;
                vo4 vo4Var2 = xo4Var.b;
                if (z18 != (vo4Var2 != null && vo4Var2.g)) {
                    co.release(xo4Var, xo4Var.r);
                    co.release(xo4Var, xo4Var.S);
                    co.release(xo4Var, xo4Var.U);
                    co.release(xo4Var, xo4Var.W);
                    if (xo4Var.p0) {
                        xo4Var.r = co.update(xo4Var.b.g ? 26 : 0, xo4Var, xo4Var.r, xo4Var.s);
                        xo4Var.S = co.update(xo4Var.b.g ? 26 : 0, xo4Var, xo4Var.S, xo4Var.T);
                        xo4Var.U = co.update(xo4Var.b.g ? 26 : 0, xo4Var, xo4Var.U, xo4Var.V);
                        xo4Var.W = co.update(xo4Var.b.g ? 26 : 0, xo4Var, xo4Var.W, xo4Var.a0);
                    }
                    xo4Var.n = xo4Var.b.g;
                }
                if (id != xo4Var.getId()) {
                    xo4Var.o0 = xo4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj;
                b01 b01Var = (b01) vo9Var.a;
                xp4 xp4Var = (xp4) obj2;
                ArrayList arrayList2 = xp4Var.u1;
                ArrayList arrayList3 = xp4Var.t1;
                if (i < arrayList3.size()) {
                    f8c.s(b01Var.getImageView(), d7c.D5, null, PorterDuff.Mode.MULTIPLY);
                    ip7 ip7Var = (ip7) arrayList3.get(i);
                    f8c.X(b01Var.getTextView(), d7c.d5, null);
                    int i44 = ip7Var.g;
                    int i45 = cq7.B5;
                    int i46 = i44 & 31;
                    b01Var.a(qh7.O5(s24.m(ip7Var.b, b01Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), ip7Var.c, b01Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new mw4(xp4Var.getContext(), i46 == 3 ? R.drawable.msg_openprofile : ((i44 & 64) == 0 || i46 != 31) ? i46 == 8 ? R.drawable.msg_channel : i46 == 4 ? R.drawable.msg_groups : i46 == 1 ? R.drawable.msg_contacts : i46 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, ip7Var.m), false);
                    b01Var.getTextView().setEmojiColor(d7c.u0(d7c.xi, xp4Var.K0));
                    for (int i47 = 0; i47 < arrayList2.size(); i47++) {
                        if (!ip7Var.a(k5.a(xp4Var.a), ((Long) arrayList2.get(i47)).longValue())) {
                            z7 = false;
                        }
                    }
                    b01Var.setChecked(z7);
                    break;
                } else {
                    b01Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = b01Var.getImageView();
                    int i48 = d7c.H6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    f8c.x(imageView, drawable3, i48, null, mode2);
                    f8c.x(b01Var.getImageView(), drawable4, d7c.e7, null, mode2);
                    qr2 qr2Var = new qr2(drawable3, drawable4);
                    f8c.X(b01Var.getTextView(), d7c.k6, null);
                    b01Var.a(uo6.M0(2131751639, null), 0, qr2Var, false);
                    break;
                }
                break;
            case 5:
                View view4 = vo9Var.a;
                xt4 xt4Var = (xt4) ((fu4) obj2).I.get(i);
                int i49 = xt4Var.b;
                tp tpVar = xt4Var.f;
                String str2 = xt4Var.a;
                int F = k09.F(i49);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            eu4 eu4Var = (eu4) view4;
                            eu4Var.f = str2.toString();
                            eu4Var.d = ((Float) tpVar.get(null)).floatValue();
                            eu4Var.b = xt4Var.d;
                            eu4Var.c = xt4Var.e;
                            eu4Var.e = tpVar;
                            eu4Var.invalidate();
                            break;
                        }
                    } else {
                        tr5 tr5Var4 = (tr5) view4;
                        tr5Var4.setTextColor(d7c.v0(null, d7c.F6, false));
                        tr5Var4.setText(str2);
                        break;
                    }
                } else {
                    oe oeVar = (oe) view4;
                    oeVar.setTextColor(d7c.v0(null, d7c.d5, false));
                    oeVar.a(0, str2);
                    break;
                }
                break;
            case 6:
                ev6 ev6Var = (ev6) obj2;
                int i50 = vo9Var.f;
                View view5 = vo9Var.a;
                if (i50 != 0) {
                    if (i50 != 1) {
                        if (i50 != 3) {
                            if (i50 == 4) {
                                m4c m4cVar4 = (m4c) view5;
                                if (i == ev6Var.s) {
                                    m4cVar4.setText(uo6.M0(2131748381, null));
                                    break;
                                }
                            }
                        } else {
                            u5c u5cVar2 = (u5c) view5;
                            if (i == ev6Var.r) {
                                f8c.X(u5cVar2.getTextView(), d7c.j7, null);
                                u5cVar2.b(uo6.M0(2131748380, null), false);
                                break;
                            }
                        }
                    } else {
                        h4c h4cVar = (h4c) view5;
                        if (i == ev6Var.c) {
                            h4cVar.b(R.drawable.msg_contact_add, uo6.M0(2131754461, null), uo6.M0(2131754460, null), true);
                            break;
                        } else if (i == ev6Var.d) {
                            h4cVar.b(R.drawable.msg_permissions, uo6.M0(2131745077, null), uo6.M0(2131745076, null), true);
                            break;
                        } else if (i == ev6Var.e) {
                            h4cVar.b(R.drawable.msg_clearcache, uo6.M0(2131752021, null), uo6.M0(2131752017, null), true);
                            break;
                        } else if (i == ev6Var.f) {
                            h4cVar.b(R.drawable.msg_newphone, uo6.M0(2131752480, null), uo6.M0(2131752479, null), true);
                            break;
                        } else if (i == ev6Var.h) {
                            h4cVar.b(R.drawable.msg_help, uo6.M0(2131751706, null), uo6.M0(2131751705, null), false);
                            break;
                        }
                    }
                } else {
                    tr5 tr5Var5 = (tr5) view5;
                    if (i == 0) {
                        tr5Var5.setText(uo6.M0(2131754223, null));
                        break;
                    }
                }
                break;
            case 7:
                G(vo9Var, i);
                break;
            case 8:
                H(vo9Var, i);
                break;
            case 9:
                jp8 jp8Var = (jp8) vo9Var.a;
                rn8 rn8Var = (rn8) obj2;
                jp8Var.setAlbumsCount(rn8Var.n);
                while (true) {
                    byte b2 = rn8Var.n;
                    if (i33 >= b2) {
                        jp8Var.requestLayout();
                        break;
                    } else {
                        int i51 = (b2 * i) + i33;
                        if (i51 < rn8Var.d.size()) {
                            jp8Var.a(i33, (b17) rn8Var.d.get(i51));
                        } else {
                            jp8Var.a(i33, null);
                        }
                        i33++;
                    }
                }
            case 10:
                I(vo9Var, i);
                break;
            case 11:
                J(vo9Var, i);
                break;
            case 12:
                K(vo9Var, i);
                break;
            case 13:
                L(vo9Var, i);
                break;
            case 14:
                x1b x1bVar = (x1b) obj2;
                int i52 = vo9Var.f;
                if (i52 == 0) {
                    ((u1b) vo9Var.a).setDialog(x1b.z0(i - 1));
                    break;
                } else if (i52 == 1 && (textView = x1bVar.n1) != null) {
                    textView.setText(uo6.a0("SharingLiveLocationTitle", null, 2131744948, uo6.G(pq6.g(), "Chats", new Object[0])));
                    break;
                }
                break;
            case 15:
                M(vo9Var, i);
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) obj2;
                if (vo9Var.f == 0) {
                    am3 am3Var = (am3) vo9Var.a;
                    am3Var.v2 = i != arrayList4.size() - 1;
                    am3Var.setDialog((vl3) arrayList4.get(i));
                    break;
                }
                break;
            default:
                l4d l4dVar = (l4d) vo9Var.a;
                n4d n4dVar = (n4d) obj2;
                k4d k4dVar = (k4d) n4dVar.h.get(i);
                l4dVar.a = k4dVar;
                l4dVar.setContentDescription(k4dVar.b);
                l4dVar.setAlpha(1.0f);
                l4dVar.requestLayout();
                if (n4dVar.q0 && (m4dVar = n4dVar.H) != null && m4dVar.j(i)) {
                    z5 = true;
                }
                l4dVar.setReordering(z5);
                break;
        }
    }

    @Override // zn9
    public final void w(vo9 vo9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.I;
                int i3 = vo9Var.f;
                View view = vo9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    ae9 ae9Var = (ae9) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.J.get(i - proxyListActivity.n))) != ae9Var.h) {
                        ae9Var.h = contains;
                        ae9Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        ae9Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (vo9Var.f != 3 || !list.contains(0)) {
                    t(vo9Var, i);
                    break;
                } else {
                    a4c a4cVar = (a4c) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            a4cVar.setChecked(xwa.W0);
                            break;
                        }
                    } else {
                        a4cVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(vo9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [ma2] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        int i2;
        View tr5Var;
        int i3;
        View view;
        View view2;
        FrameLayout frameLayout;
        View view3;
        View tr5Var2;
        z6c z6cVar;
        z6c z6cVar2;
        z6c z6cVar3;
        z6c z6cVar4;
        z6c z6cVar5;
        View a4cVar;
        go8 go8Var;
        ViewGroup viewGroup2;
        View quaVar;
        FrameLayout frameLayout2;
        byte b = this.c;
        byte b2 = 6;
        byte b3 = 7;
        Object obj = this.e;
        final byte b4 = 0;
        final byte b5 = 2;
        final byte b6 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                ta2 ta2Var = (ta2) obj;
                boolean z = ta2Var.M;
                z6c z6cVar6 = ta2Var.c;
                switch (i) {
                    case 0:
                        i2 = -1;
                        tr5Var = new tr5((Context) obj2, d7c.F6, 21, 15, false, ta2Var.c);
                        break;
                    case 1:
                        i2 = -1;
                        View quaVar2 = new qua(context, (hd9) null);
                        new qr2(new ColorDrawable(d7c.u0(d7c.U6, z6cVar6)), d7c.Y0(context, R.drawable.greydivider, d7c.V6)).x = true;
                        tr5Var = quaVar2;
                        break;
                    case 2:
                        i2 = -1;
                        tr5Var = new m4c(context, z6cVar6);
                        break;
                    case 3:
                        i2 = -1;
                        tr5Var = new w3c(context, z6cVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -1;
                        na2 na2Var = new na2(this, (Context) obj2, ta2Var.a0 ? 1 : 0, ta2Var.c, i);
                        if (i == 11 && !z) {
                            na2Var.setTextRight(98);
                            na2Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: ma2
                                public final /* synthetic */ ra2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b7 = b4;
                                    ra2 ra2Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((ta2) ra2Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((ta2) ra2Var.e).s0(-3);
                                            break;
                                        default:
                                            ((ta2) ra2Var.e).l0(view4, (ay8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        na2Var.e();
                        na2Var.setIconsColor(d7c.i7);
                        na2Var.d(new oa2(this, na2Var, i));
                        tr5Var = na2Var;
                        break;
                    case 5:
                    default:
                        i3 = -1;
                        qa2 qa2Var = new qa2(this, (Context) obj2, ta2Var.a0 ? 1 : 0, new View.OnClickListener(this) { // from class: ma2
                            public final /* synthetic */ ra2 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                byte b7 = b5;
                                ra2 ra2Var = this.b;
                                switch (b7) {
                                    case 0:
                                        ((ta2) ra2Var.e).s0(-2);
                                        break;
                                    case 1:
                                        ((ta2) ra2Var.e).s0(-3);
                                        break;
                                    default:
                                        ((ta2) ra2Var.e).l0(view4, (ay8) view4.getParent(), true);
                                        break;
                                }
                            }
                        }, ta2Var.c);
                        if (!z) {
                            qa2Var.setTextRight(v28.V1);
                            qa2Var.b().setOnClickListener(new te1((Object) this, (Object) qa2Var, (byte) 12));
                        }
                        int i4 = d7c.i7;
                        qa2Var.setIconsColor(i4);
                        dl2 dl2Var = qa2Var.r;
                        if (dl2Var != null) {
                            dl2Var.getCheckBoxBase().i(cn.M(6.0f));
                            CheckBoxBase checkBoxBase = dl2Var.getCheckBoxBase();
                            float f = qa2Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        qa2Var.getCheckBox().b(-1, i4, d7c.e7);
                        qa2Var.d(new h10(this, qa2Var, b5));
                        qa2Var.setShowNextButton(true);
                        EditTextBoldCursor textView = qa2Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new dh(this, qa2Var, b5));
                        textView.setOnKeyListener(new y6(qa2Var, b5));
                        view = qa2Var;
                        i2 = i3;
                        tr5Var = view;
                        break;
                    case 6:
                        i3 = -1;
                        view = new a4c(context, z6cVar6);
                        i2 = i3;
                        tr5Var = view;
                        break;
                    case 7:
                        i3 = -1;
                        pa2 pa2Var = new pa2(this, context, ta2Var.a0 ? 1 : 0);
                        pa2Var.e();
                        if (!z) {
                            pa2Var.setTextRight(98);
                            pa2Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: ma2
                                public final /* synthetic */ ra2 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b7 = b6;
                                    ra2 ra2Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((ta2) ra2Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((ta2) ra2Var.e).s0(-3);
                                            break;
                                        default:
                                            ((ta2) ra2Var.e).l0(view4, (ay8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        pa2Var.setIconsColor(d7c.i7);
                        pa2Var.d(new h10(this, pa2Var, b6));
                        view = pa2Var;
                        i2 = i3;
                        tr5Var = view;
                        break;
                    case 8:
                        i3 = -1;
                        View la2Var = new la2(context, b4);
                        la2Var.setTag(-33024);
                        view = la2Var;
                        i2 = i3;
                        tr5Var = view;
                        break;
                    case 9:
                        i3 = -1;
                        View wbVar = new wb(b2, context, this);
                        wbVar.setTag(-33024);
                        view = wbVar;
                        i2 = i3;
                        tr5Var = view;
                        break;
                    case 10:
                        i3 = -1;
                        yx8 yx8Var = new yx8(context, z6cVar6);
                        yx8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = yx8Var;
                        i2 = i3;
                        tr5Var = view;
                        break;
                }
                return jz6.h(tr5Var, tr5Var, i2, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i == 0) {
                    a4c a4cVar2 = new a4c(context2);
                    a4cVar2.d(d7c.a6, d7c.I6, d7c.J6, d7c.K6, d7c.L6);
                    a4cVar2.setTypeface(cn.o());
                    a4cVar2.setHeight(56);
                    view2 = a4cVar2;
                } else if (i == 1) {
                    view2 = new qua(context2, (hd9) null);
                } else if (i == 2) {
                    view2 = new tr5(context2);
                } else if (i != 3) {
                    view2 = i != 4 ? new m4c(context2) : new g48(context2);
                } else {
                    m5b m5bVar = new m5b(context2, null);
                    m5bVar.setCallback(new uq2(this, (byte) 15));
                    view2 = m5bVar;
                }
                return jz6.h(view2, view2, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                View w3cVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new w3c(context3) : new g48(context3) : new m4c(context3) : new a4c(context3) : new tr5(context3, 22) : new u5c(context3) : new qua(context3, (hd9) null);
                return jz6.h(w3cVar, w3cVar, -1, -2);
            case 3:
                return new en9(new xo4((ap4) obj, (Context) obj2));
            case 4:
                b01 b01Var = new b01(0, null, (Activity) obj2);
                b01Var.setBackground(null);
                b01Var.setLayoutParams(new ho9(-1, -2));
                return new en9(b01Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = k09.F(k09.G(3)[i]);
                if (F == 1) {
                    frameLayout = new tr5(launchActivity);
                } else if (F != 2) {
                    frameLayout = new oe(launchActivity, null);
                } else {
                    eu4 eu4Var = new eu4(launchActivity);
                    eu4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    eu4Var.h = textPaint;
                    textPaint.setTextSize(cn.M(16.0f));
                    dga dgaVar = new dga(launchActivity);
                    eu4Var.a = dgaVar;
                    dgaVar.setReportChanges(true);
                    dgaVar.setDelegate(new mo4(eu4Var, b5));
                    dgaVar.setImportantForAccessibility(2);
                    eu4Var.addView(dgaVar, eff.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout = eu4Var;
                }
                frameLayout.setLayoutParams(new ho9(-1, -2));
                return new en9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    View tr5Var3 = new tr5(context4);
                    f8c.h(d7c.X5, null, tr5Var3);
                    view3 = tr5Var3;
                } else if (i == 1) {
                    h4c h4cVar = new h4c(context4);
                    h4cVar.setMultilineDetail(true);
                    f8c.h(d7c.X5, null, h4cVar);
                    view3 = h4cVar;
                } else if (i == 2) {
                    view3 = new qua(context4, (hd9) null);
                } else if (i != 3) {
                    view3 = new m4c(context4);
                } else {
                    View u5cVar = new u5c(context4);
                    f8c.h(d7c.X5, null, u5cVar);
                    view3 = u5cVar;
                }
                return jz6.h(view3, view3, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    z6cVar = ((e) notificationsSettingsActivity).resourceProvider;
                    tr5Var2 = new tr5(context5, z6cVar);
                } else if (i == 1) {
                    z6cVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    tr5Var2 = new a4c(context5, z6cVar2);
                } else if (i == 2) {
                    tr5Var2 = new h4c(context5);
                } else if (i == 3) {
                    z6cVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    tr5Var2 = new g48(21, 64, z6cVar3, (Context) obj2, true);
                } else if (i == 4) {
                    tr5Var2 = new qua(context5, (hd9) null);
                } else if (i != 5) {
                    z6cVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    tr5Var2 = new m4c(context5, z6cVar5);
                } else {
                    z6cVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    tr5Var2 = new u5c(0, z6cVar4, context5);
                }
                return new en9(tr5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    a4cVar = new a4c(context6);
                } else if (i == 1) {
                    a4cVar = new u5c(context6);
                } else if (i == 3) {
                    a4cVar = new tr5(context6);
                } else if (i != 4) {
                    a4cVar = new m4c(context6);
                } else {
                    a4cVar = new me8(context6);
                    a4cVar.setTag(-33024);
                }
                return new en9(a4cVar);
            case 9:
                Context context7 = (Context) obj2;
                jp8 jp8Var = new jp8(context7);
                jp8Var.e = new Paint();
                jp8Var.b = new b17[4];
                jp8Var.a = new hp8[4];
                while (b4 < 4) {
                    jp8Var.a[b4] = new hp8(jp8Var, context7);
                    jp8Var.addView(jp8Var.a[b4]);
                    jp8Var.a[b4].setVisibility(4);
                    jp8Var.a[b4].setTag(Integer.valueOf(b4));
                    jp8Var.a[b4].setOnClickListener(new tw6(jp8Var, (byte) 21));
                    b4++;
                }
                jp8Var.setDelegate(new dc8(this, b3));
                return new en9(jp8Var);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    z6c z6cVar7 = ((xo8) obj).M0;
                    ho8 ho8Var = new ho8(context8);
                    ho8Var.e = new vj7(ho8Var, (byte) 8);
                    TextView textView2 = new TextView(context8);
                    ho8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    ho8Var.addView(textView2, eff.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    ho8Var.b = textView3;
                    f8c.X(textView3, d7c.ig, z6cVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    ho8Var.addView(textView3, eff.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    jo8 jo8Var = new jo8(context8);
                    Paint paint = new Paint();
                    jo8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    jo8Var.b = paint2;
                    jo8Var.c = cn.M(16.0f);
                    jo8Var.d = 0;
                    jo8Var.e = 0.0f;
                    jo8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    ho8Var.c = jo8Var;
                    ho8Var.addView(jo8Var, eff.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    ho8Var.setSeekBarDelegate(new dc8(this, (byte) 8));
                    go8Var = ho8Var;
                } else {
                    go8 go8Var2 = new go8(context8);
                    go8Var2.setOnClickListener(new tw6(this, (byte) 19));
                    go8Var = go8Var2;
                }
                return new en9(go8Var);
            case 11:
                gp8 gp8Var = (gp8) obj;
                boolean z2 = gp8Var.v0;
                Context context9 = (Context) obj2;
                if (i == 0) {
                    yn8 yn8Var = new yn8(context9, null);
                    yn8Var.setDelegate(new dp8(this));
                    yn8Var.getCheckFrame().setVisibility(gp8Var.X != 0 ? 8 : 0);
                    viewGroup2 = yn8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout3 = new FrameLayout(context9);
                    frameLayout3.setLayoutParams(new ho9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout3.addView(radialProgressView, eff.c(-1.0f, -1));
                    viewGroup2 = frameLayout3;
                } else if (i == 2) {
                    viewGroup2 = new zwa(1, null, context9);
                } else if (i != 3) {
                    bw3 bw3Var = new bw3(context9, null);
                    bw3Var.setForceDarkTheme(z2);
                    viewGroup2 = bw3Var;
                } else {
                    w3c w3cVar2 = new w3c(23, context9, true);
                    w3cVar2.setLayoutParams(new ho9(-1, -2));
                    viewGroup2 = w3cVar2;
                    if (z2) {
                        f8c.W(w3cVar2.a, gp8Var.z0, null);
                        f8c.s(w3cVar2.e, d7c.ah, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = w3cVar2;
                    }
                }
                return new en9(viewGroup2);
            case 12:
                Context context10 = (Context) obj2;
                lp8 lp8Var = new lp8(context10);
                lp8Var.setWillNotDraw(false);
                yg0 yg0Var = new yg0(context10);
                lp8Var.a = yg0Var;
                yg0Var.setRoundRadius(cn.M(4.0f));
                lp8Var.addView(yg0Var, eff.c(-1.0f, -1));
                FrameLayout frameLayout4 = new FrameLayout(context10);
                lp8Var.b = frameLayout4;
                lp8Var.addView(frameLayout4, eff.e(42, 42, 53));
                kp8 kp8Var = new kp8(context10);
                lp8Var.e = kp8Var;
                kp8Var.setWillNotDraw(false);
                kp8Var.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
                lp8Var.addView(kp8Var, eff.e(-1, 16, 83));
                kp8Var.addView(pl4.l(context10, R.drawable.ic_video), eff.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                lp8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                kp8Var.addView(textView4, eff.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                dl2 dl2Var2 = new dl2(24, null, context10);
                lp8Var.c = dl2Var2;
                dl2Var2.setDrawBackgroundAsArc(11);
                dl2Var2.b(d7c.Q9, d7c.R9, d7c.P9);
                lp8Var.addView(dl2Var2, eff.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                dl2Var2.setVisibility(0);
                lp8Var.setFocusable(true);
                frameLayout4.setOnClickListener(new tw6(this, (byte) 23));
                return new en9(lp8Var);
            case 13:
                Context context11 = (Context) obj2;
                if (i == 0) {
                    quaVar = new qua(context11, (hd9) null);
                } else if (i == 1) {
                    quaVar = new u5c(context11);
                    f8c.h(d7c.X5, null, quaVar);
                } else if (i == 2) {
                    quaVar = new tr5(context11);
                    f8c.h(d7c.X5, null, quaVar);
                } else if (i == 3) {
                    quaVar = new a4c(context11);
                    f8c.h(d7c.X5, null, quaVar);
                } else if (i == 4) {
                    quaVar = new m4c(context11);
                } else if (i != 6) {
                    quaVar = new ae9((ProxyListActivity) obj, context11);
                    f8c.h(d7c.X5, null, quaVar);
                } else {
                    quaVar = new m5b(context11, null);
                    f8c.h(d7c.X5, null, quaVar);
                }
                return jz6.h(quaVar, quaVar, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                x1b x1bVar = (x1b) obj;
                if (i != 0) {
                    FrameLayout s79Var = new s79(context12, (byte) 7);
                    s79Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    x1bVar.n1 = textView5;
                    f8c.X(textView5, d7c.D5, x1bVar.K0);
                    x1bVar.n1.setTextSize(1, 14.0f);
                    x1bVar.n1.setGravity(17);
                    x1bVar.n1.setPadding(0, 0, 0, cn.M(8.0f));
                    s79Var.addView(x1bVar.n1, eff.c(40.0f, -1));
                    frameLayout2 = s79Var;
                } else {
                    frameLayout2 = new u1b(54, x1bVar.K0, context12, false);
                }
                return new en9(frameLayout2);
            case 15:
                return new en9(new byb((cyb) obj, ((cyb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                View am3Var = i == 0 ? new am3(context13, false) : new zn6(context13);
                am3Var.setLayoutParams(new ho9(-1, -2));
                return new en9(am3Var);
            default:
                return new en9(new l4d((n4d) obj, (Context) obj2));
        }
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                ta2 ta2Var = (ta2) obj;
                jx8 jx8Var = ta2Var.C1;
                boolean z = ta2Var.M;
                int i2 = vo9Var.f;
                View view = vo9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                ay8 ay8Var = (ay8) view;
                                ay8Var.setTag(1);
                                CharSequence charSequence = ta2Var.h0;
                                ay8Var.o(charSequence != null ? charSequence : "", uo6.M0(2131754467, null), false);
                                ay8Var.setTag(null);
                                if (!z) {
                                    ay8Var.e.a(jx8Var.b(-3), false);
                                }
                                ta2Var.x0(vo9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = vo9Var.b();
                            ay8 ay8Var2 = (ay8) view;
                            ay8Var2.setTag(1);
                            ay8Var2.a.a(ta2Var.q0, false);
                            int i3 = b2 - ta2Var.I0;
                            ay8Var2.o(ta2Var.c0[i3], uo6.M0(z ? 2131743502 : 2131747339, null), true);
                            ay8Var2.setTag(null);
                            if (ta2Var.z0 == b2) {
                                EditTextBoldCursor textView = ay8Var2.getTextView();
                                textView.requestFocus();
                                ta2Var.d.v(textView);
                                ta2Var.z0 = -1;
                            }
                            if (!z) {
                                ay8Var2.e.a(jx8Var.b(i3), false);
                            }
                            ta2Var.x0(b2, view);
                            break;
                        }
                    } else {
                        ay8 ay8Var3 = (ay8) view;
                        ay8Var3.setTag(1);
                        CharSequence charSequence2 = ta2Var.g0;
                        ay8Var3.o(charSequence2 != null ? charSequence2 : "", uo6.M0(2131746013, null), false);
                        ay8Var3.setTag(null);
                        ay8Var3.e.a(jx8Var.b(-2), false);
                        ta2Var.x0(vo9Var.b(), view);
                        break;
                    }
                } else {
                    ay8 ay8Var4 = (ay8) view;
                    ay8Var4.setTag(1);
                    CharSequence charSequence3 = ta2Var.f0;
                    ay8Var4.o(charSequence3 != null ? charSequence3 : "", uo6.M0(z ? 2131743500 : 2131746012, null), true);
                    ay8Var4.setTag(null);
                    ta2Var.x0(vo9Var.b(), view);
                    break;
                }
                break;
            case 2:
                if (vo9Var.f == 3) {
                    a4c a4cVar = (a4c) vo9Var.a;
                    int b3 = vo9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.I) {
                        if (b3 != dataSettingsActivity.H) {
                            if (b3 != dataSettingsActivity.J) {
                                if (b3 != dataSettingsActivity.K) {
                                    if (b3 != dataSettingsActivity.N) {
                                        if (b3 == dataSettingsActivity.O) {
                                            boolean z2 = xwa.a;
                                            a4cVar.setChecked(ml6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = xwa.a;
                                        a4cVar.setChecked(ml6.e(2048));
                                        break;
                                    }
                                } else {
                                    a4cVar.setChecked(xwa.x0);
                                    break;
                                }
                            } else {
                                a4cVar.setChecked(xwa.w0);
                                break;
                            }
                        } else {
                            a4cVar.setChecked(xwa.v0);
                            break;
                        }
                    } else {
                        a4cVar.setChecked(xwa.y0);
                        break;
                    }
                }
                break;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (vo9Var.f == 3) {
                    a4c a4cVar2 = (a4c) vo9Var.a;
                    int b4 = vo9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            a4cVar2.setChecked(xwa.W0);
                            break;
                        }
                    } else {
                        a4cVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // zn9
    public final void z(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                ta2 ta2Var = (ta2) this.e;
                int i = vo9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((ay8) vo9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (ta2Var.a0) {
                            ka2 ka2Var = ta2Var.R;
                            if (ka2Var != null) {
                                ka2Var.f();
                            }
                            ta2Var.n0(true);
                        }
                        ta2Var.v1 = null;
                        textView.clearFocus();
                        ta2Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public ra2(fu4 fu4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = fu4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ ra2(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public ra2(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
