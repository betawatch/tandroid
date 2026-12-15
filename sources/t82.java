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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t82 extends fg9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public t82(Context context) {
        this.c = (byte) 16;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        fi3 fi3Var = new fi3();
        fi3Var.a = ki6.M0(2131743727, null);
        fi3Var.b = ki6.M0(2131743719, null);
        fi3Var.c = (byte) 0;
        fi3Var.d = (byte) 0;
        fi3Var.e = true;
        fi3Var.f = false;
        fi3Var.g = (byte) 0;
        fi3Var.h = currentTimeMillis;
        fi3Var.i = false;
        fi3Var.j = false;
        fi3Var.k = 2;
        arrayList.add(fi3Var);
        fi3 fi3Var2 = new fi3();
        fi3Var2.a = ki6.M0(2131743726, null);
        fi3Var2.b = ki6.M0(2131743718, null);
        fi3Var2.c = (byte) 1;
        fi3Var2.d = (byte) 2;
        fi3Var2.e = false;
        fi3Var2.f = false;
        fi3Var2.g = (byte) 0;
        fi3Var2.h = currentTimeMillis - 3600;
        fi3Var2.i = false;
        fi3Var2.j = false;
        fi3Var2.k = -1;
        arrayList.add(fi3Var2);
        fi3 fi3Var3 = new fi3();
        fi3Var3.a = ki6.M0(2131743725, null);
        fi3Var3.b = ki6.M0(2131743717, null);
        fi3Var3.c = (byte) 2;
        fi3Var3.d = (byte) 3;
        fi3Var3.e = false;
        fi3Var3.f = true;
        fi3Var3.g = (byte) 0;
        fi3Var3.h = currentTimeMillis - 7200;
        fi3Var3.i = false;
        fi3Var3.j = true;
        fi3Var3.k = -1;
        arrayList.add(fi3Var3);
        fi3 fi3Var4 = new fi3();
        fi3Var4.a = ki6.M0(2131743724, null);
        fi3Var4.b = ki6.M0(2131743716, null);
        fi3Var4.c = (byte) 3;
        fi3Var4.d = (byte) 0;
        fi3Var4.e = false;
        fi3Var4.f = false;
        fi3Var4.g = (byte) 2;
        fi3Var4.h = currentTimeMillis - 10800;
        fi3Var4.i = false;
        fi3Var4.j = false;
        fi3Var4.k = -1;
        arrayList.add(fi3Var4);
        fi3 fi3Var5 = new fi3();
        fi3Var5.a = ki6.M0(2131743723, null);
        fi3Var5.b = ki6.M0(2131743715, null);
        fi3Var5.c = (byte) 4;
        fi3Var5.d = (byte) 0;
        fi3Var5.e = false;
        fi3Var5.f = false;
        fi3Var5.g = (byte) 1;
        fi3Var5.h = currentTimeMillis - 14400;
        fi3Var5.i = false;
        fi3Var5.j = false;
        fi3Var5.k = 2;
        arrayList.add(fi3Var5);
        fi3 fi3Var6 = new fi3();
        fi3Var6.a = ki6.M0(2131743722, null);
        fi3Var6.b = ki6.M0(2131743714, null);
        fi3Var6.c = (byte) 5;
        fi3Var6.d = (byte) 0;
        fi3Var6.e = false;
        fi3Var6.f = false;
        fi3Var6.g = (byte) 0;
        fi3Var6.h = currentTimeMillis - 18000;
        fi3Var6.i = false;
        fi3Var6.j = false;
        fi3Var6.k = -1;
        arrayList.add(fi3Var6);
        fi3 fi3Var7 = new fi3();
        fi3Var7.a = ki6.M0(2131743721, null);
        fi3Var7.b = ki6.M0(2131743713, null);
        fi3Var7.c = (byte) 6;
        fi3Var7.d = (byte) 0;
        fi3Var7.e = false;
        fi3Var7.f = false;
        fi3Var7.g = (byte) 0;
        fi3Var7.h = currentTimeMillis - 21600;
        fi3Var7.i = true;
        fi3Var7.j = false;
        fi3Var7.k = -1;
        arrayList.add(fi3Var7);
        fi3 fi3Var8 = new fi3();
        fi3Var8.a = ki6.M0(2131743720, null);
        fi3Var8.b = ki6.M0(2131743712, null);
        fi3Var8.c = (byte) 0;
        fi3Var8.d = (byte) 0;
        fi3Var8.e = false;
        fi3Var8.f = false;
        fi3Var8.g = (byte) 0;
        fi3Var8.h = currentTimeMillis - 25200;
        fi3Var8.i = true;
        fi3Var8.j = false;
        fi3Var8.k = -1;
        arrayList.add(fi3Var8);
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
    private final void G(hh9 hh9Var, int i) {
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
        int i31 = hh9Var.f;
        if (i31 == 0) {
            yl5 yl5Var = (yl5) hh9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                yl5Var.setText(ki6.M0(2131747551, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                yl5Var.setText(ki6.M0(2131748940, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                yl5Var.setText(ki6.M0(2131750844, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                yl5Var.setText(ki6.M0(2131747533, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                yl5Var.setText(ki6.M0(2131745757, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                yl5Var.setText(ki6.M0(2131742833, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                yl5Var.setText(ki6.M0(2131753719, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    yl5Var.setText(ki6.M0(2131744970, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            evb evbVar = (evb) hh9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = oj7.s1(i2).Z3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                evbVar.f(ki6.M0(2131748936, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                evbVar.f(ki6.M0(2131748935, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                evbVar.f(ki6.M0(2131748937, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                evbVar.g(ki6.M0(2131748939, null), ki6.M0(2131748938, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                evbVar.f(ki6.M0(2131751749, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                evbVar.f(ki6.M0(2131746870, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                evbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                evbVar.g(ki6.M0(2131747518, "NotificationsService"), ki6.M0(2131747515, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.H3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                evbVar.g(ki6.M0(2131747517, "NotificationsServiceConnection"), ki6.M0(2131747516, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().n4.I3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                evbVar.f(ki6.M0(2131753717, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                evbVar.f(ki6.M0(2131753718, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                evbVar.f(ki6.M0(2131753716, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                evbVar.f(ki6.M0(2131748934, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                evbVar.f(ki6.M0(2131743172, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                evbVar.f(ki6.M0(2131754287, "AllAccounts"), oj7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            lvb lvbVar = (lvb) hh9Var.a;
            lvbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                lvbVar.a(ki6.M0(2131745751, "ResetAllNotifications"), ki6.M0(2131743444, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    qvb qvbVar = (qvb) hh9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        qvbVar.setText(ki6.M0(2131744969, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            ywb ywbVar = (ywb) hh9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = oj7.s1(i30).Z3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", ki6.M0(2131751558, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = ki6.M0(2131747797, "NoSound");
                }
                ywbVar.c(ki6.M0(2131742795, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    ywbVar.c(ki6.M0(2131745915, "RepeatNotifications"), i32 == 0 ? ki6.M0(2131745914, "RepeatNotificationsNever") : i32 < 60 ? ki6.G(i32, "Minutes", new Object[0]) : ki6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                ywbVar.c(ki6.M0(2131743172, "Vibrate"), ki6.M0(2131743171, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                ywbVar.c(ki6.M0(2131743172, "Vibrate"), ki6.M0(2131745000, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                ywbVar.c(ki6.M0(2131743172, "Vibrate"), ki6.M0(2131743170, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                ywbVar.c(ki6.M0(2131743172, "Vibrate"), ki6.M0(2131748441, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                ywbVar.c(ki6.M0(2131743172, "Vibrate"), ki6.M0(2131747463, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        fx7 fx7Var = (fx7) hh9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = oj7.s1(i15).Z3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = ki6.M0(2131747520, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = ki6.M0(2131747574, null);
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
                        M0 = ki6.M0(2131747578, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = ki6.M0(2131747563, null);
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
                            sb.append(ki6.M0(2131747534, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(ki6.M0(2131747536, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = ki6.e1(i21);
                            sb.append(ki6.a0("NotificationsOffUntil", null, 2131747535, objArr));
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
                        sb.append(ki6.M0(2131743817, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(ki6.M0(2131747536, "NotificationsOff"));
                        } else {
                            sb.append(ki6.M0(2131747534, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(ki6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(ki6.M0(2131747536, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(ki6.M0(2131747577, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(ki6.M0(2131747576, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                fx7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = ki6.M0(2131747549, null);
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
        fx7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(hh9 hh9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = hh9Var.f;
        View view = hh9Var.a;
        boolean z = true;
        if (i9 == 0) {
            evb evbVar = (evb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                evbVar.f(ki6.M0(2131743431, null), joa.C, false);
                return;
            }
            if (i == passcodeActivity.O) {
                evbVar.f(ki6.M0(2131745481, null), joa.z, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = ki6.M0(2131742718, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    evbVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = ki6.M0(2131742719, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            evbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            ywb ywbVar = (ywb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                ywbVar.b(ki6.M0(2131752519, null), true);
                if (joa.r.isEmpty()) {
                    int i10 = gyb.y6;
                    ywbVar.setTag(Integer.valueOf(i10));
                    izb.X(ywbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = gyb.A6;
                    ywbVar.setTag(Integer.valueOf(i11));
                    izb.X(ywbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = joa.x;
                ywbVar.c(ki6.M0(2131753786, null), i12 == 0 ? ki6.a0("AutoLockDisabled", null, 2131753785, new Object[0]) : i12 < 3600 ? ki6.a0("AutoLockInTime", null, 2131753784, ki6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? ki6.a0("AutoLockInTime", null, 2131753784, ki6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : ki6.a0("AutoLockInTime", null, 2131753784, ki6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = gyb.A6;
                ywbVar.setTag(Integer.valueOf(i13));
                izb.X(ywbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                ywbVar.b(ki6.M0(2131751392, null), false);
                int i14 = gyb.k7;
                ywbVar.setTag(Integer.valueOf(i14));
                izb.X(ywbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    j78 j78Var = (j78) view;
                    j78Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    j78Var.a.d();
                    return;
                }
                return;
            }
            yl5 yl5Var = (yl5) view;
            yl5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                yl5Var.setText(ki6.M0(2131745483, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    yl5Var.setText(ki6.M0(2131742631, null));
                    return;
                }
                return;
            }
        }
        qvb qvbVar = (qvb) view;
        if (i == passcodeActivity.H) {
            qvbVar.setText(ki6.M0(2131747297, null));
            qvbVar.setBackground(null);
            qvbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            qvbVar.setText(ki6.M0(2131753783, null));
            qvbVar.getTextView().setGravity(ki6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            qvbVar.setText(ki6.M0(2131742630, null));
            qvbVar.getTextView().setGravity(ki6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            qvbVar.setText(ki6.M0(2131745482, null));
            qvbVar.getTextView().setGravity(ki6.a0 ? 5 : 3);
        }
    }

    private final void I(hh9 hh9Var, int i) {
        uh8 uh8Var = (uh8) this.e;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                eh8 eh8Var = (eh8) view;
                eh8Var.setTag(Integer.valueOf(i));
                if (i == uh8Var.E) {
                    eh8Var.a(uh8Var.O, ki6.M0(2131743670, null));
                    return;
                } else {
                    if (i == uh8Var.F) {
                        eh8Var.a(uh8Var.P, ki6.M0(2131743671, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        fh8 fh8Var = (fh8) view;
        fh8Var.setTag(Integer.valueOf(i));
        if (i == uh8Var.b) {
            fh8Var.a(ki6.M0(2131751085, null), 0, uh8Var.H);
            return;
        }
        if (i == uh8Var.r) {
            fh8Var.a(ki6.M0(2131749023, null), -100, uh8Var.Q);
            return;
        }
        if (i == uh8Var.d) {
            fh8Var.a(ki6.M0(2131751728, null), -100, uh8Var.J);
            return;
        }
        if (i == uh8Var.c) {
            fh8Var.a(ki6.M0(2131750816, null), -100, uh8Var.I);
            return;
        }
        if (i == uh8Var.f) {
            fh8Var.a(ki6.M0(2131742406, null), -100, uh8Var.K);
            return;
        }
        if (i == uh8Var.e) {
            fh8Var.a(ki6.M0(2131745587, null), -100, uh8Var.L);
            return;
        }
        if (i == uh8Var.w) {
            fh8Var.a(ki6.M0(2131743079, null), 0, uh8Var.S);
            return;
        }
        if (i == uh8Var.s) {
            fh8Var.a(ki6.M0(2131745099, null), -100, uh8Var.R);
            return;
        }
        if (i == uh8Var.x) {
            fh8Var.a(ki6.M0(2131749262, null), 0, uh8Var.T);
            return;
        }
        if (i == uh8Var.y) {
            fh8Var.a(ki6.M0(2131745001, null), 0, uh8Var.V);
        } else if (i == uh8Var.h) {
            fh8Var.a(ki6.M0(2131750805, null), 0, uh8Var.M);
        } else if (i == uh8Var.n) {
            fh8Var.a(ki6.M0(2131744927, null), 0, uh8Var.N);
        }
    }

    private final void J(hh9 hh9Var, int i) {
        boolean Q0;
        ci8 ci8Var = (ci8) this.e;
        lu6 lu6Var = ci8Var.K;
        ArrayList arrayList = ci8Var.n;
        ArrayList arrayList2 = ci8Var.c;
        HashMap hashMap = ci8Var.b;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 0) {
            wg8 wg8Var = (wg8) view;
            wg8Var.setItemSize(ci8Var.S);
            mf0 imageView = wg8Var.getImageView();
            wg8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (lu6Var != null) {
                wu6 wu6Var = (wu6) lu6Var.e.get(i);
                wg8Var.g(wu6Var, arrayList2.size() > 1, true, false, false);
                int i3 = wu6Var.C;
                wg8Var.d(ci8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(wu6Var.I);
            } else {
                av6 av6Var = (av6) ci8Var.f.get(i);
                wg8Var.h(av6Var);
                wg8Var.getVideoInfoContainer().setVisibility(4);
                wg8Var.d(ci8Var.e ? arrayList2.indexOf(av6Var.B) : -1, hashMap.containsKey(av6Var.B), false);
                Q0 = PhotoViewer.Q0(av6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            wg8Var.getCheckBox().setVisibility((ci8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = ci8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            wu6 wu6Var2 = (wu6) lu6Var.e.get(i);
            loa loaVar = (loa) view;
            loaVar.setPhotoEntry(wu6Var2);
            loaVar.b(hashMap.containsKey(Integer.valueOf(wu6Var2.C)), false);
            loaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            avb avbVar = (avb) view;
            if (i < arrayList.size()) {
                avbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                avbVar.o(R.drawable.msg_clear_recent, ki6.M0(2131752026, null), false);
            }
        }
    }

    private final void K(hh9 hh9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        hi8 hi8Var = (hi8) hh9Var.a;
        int M = bm.M(85.0f);
        int M2 = i != 0 ? bm.M(6.0f) : 0;
        hi8Var.f = M;
        yi2 yi2Var = hi8Var.c;
        mf0 mf0Var = hi8Var.a;
        gi8 gi8Var = hi8Var.e;
        hi8Var.h = M2;
        ((FrameLayout.LayoutParams) hi8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) mf0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) gi8Var.getLayoutParams()).rightMargin = M2;
        mf0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof wu6)) {
            if (obj instanceof av6) {
                av6 av6Var = (av6) obj;
                hi8Var.setTag(av6Var);
                hi8Var.setImage(av6Var);
                gi8Var.setVisibility(4);
                yi2Var.a.f(-1, true, false);
                yi2Var.setVisibility(0);
                return;
            }
            return;
        }
        wu6 wu6Var = (wu6) obj;
        int i2 = wu6Var.C;
        hi8Var.setTag(wu6Var);
        gi8Var.setVisibility(4);
        String str = wu6Var.c;
        if (str != null) {
            mf0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (wu6Var.I != null) {
            mf0Var.s(wu6Var.J, wu6Var.K, true);
            if (!wu6Var.b || wu6Var.d()) {
                StringBuilder l = ss9.l(i2, "thumb://", ":");
                l.append(wu6Var.I);
                mf0Var.p(l.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                gi8Var.setVisibility(0);
                hi8Var.d.setText(bm.h0(wu6Var.E, false, false));
                mf0Var.p("vthumb://" + i2 + ":" + wu6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            mf0Var.setImageResource(R.drawable.nophotos);
        }
        yi2Var.a.f(-1, true, false);
        yi2Var.setVisibility(0);
    }

    private final void L(hh9 hh9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = hh9Var.f;
        View view = hh9Var.a;
        switch (i4) {
            case 1:
                ywb ywbVar = (ywb) view;
                izb.X(ywbVar.getTextView(), gyb.A6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    ywbVar.b(ki6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    izb.X(ywbVar.getTextView(), gyb.j7, null);
                    ywbVar.b(ki6.M0(2131751539, null), false);
                    break;
                }
                break;
            case 2:
                yl5 yl5Var = (yl5) view;
                if (i == proxyListActivity.h) {
                    yl5Var.setText(ki6.M0(2131746247, null));
                    break;
                }
                break;
            case 3:
                evb evbVar = (evb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    evbVar.f(ki6.M0(2131743341, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    evbVar.f(ki6.M0(2131743343, null), joa.W0, true);
                    break;
                }
                break;
            case 4:
                qvb qvbVar = (qvb) view;
                if (i == proxyListActivity.y) {
                    qvbVar.setText(ki6.M0(2131746245, null));
                    break;
                }
                break;
            case 5:
                p69 p69Var = (p69) view;
                ioa ioaVar = (ioa) arrayList2.get(i - proxyListActivity.n);
                p69Var.setProxy(ioaVar);
                p69Var.setChecked(joa.x1 == ioaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                p69Var.h = contains;
                p69Var.f.a(contains, false);
                p69Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    swa swaVar = (swa) view;
                    ArrayList arrayList3 = new ArrayList(q69.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = ki6.a0(null, null, 2131746244, arrayList3.get(i5));
                    }
                    swaVar.setCallback(new ld8((byte) 14));
                    swaVar.b(joa.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(hh9 hh9Var, int i) {
        gpb gpbVar = (gpb) hh9Var.a;
        hpb hpbVar = (hpb) this.d;
        ArrayList arrayList = hpbVar.x;
        String str = arrayList == null ? null : ((oy6) arrayList.get(i)).a;
        int direction = hpbVar.getDirection();
        int i2 = gpb.h;
        gpbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            gpbVar.setImageDrawable(ry3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = gpbVar.b;
                if (!(drawable instanceof qm) || ((qm) drawable).h() != parseLong) {
                    gpbVar.setImageDrawable(qm.m(ilc.t0, parseLong, null, gpbVar.f.d()));
                }
            } catch (Exception unused) {
                gpbVar.setImageDrawable(null);
            }
        }
        if (gpbVar.d != direction) {
            gpbVar.d = direction;
            gpbVar.requestLayout();
        }
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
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
                int b2 = hh9Var.b();
                v82 v82Var = (v82) obj;
                if (b2 == v82Var.G0 || b2 == v82Var.S0 || b2 == v82Var.N0 || b2 == v82Var.R0 || b2 == v82Var.O0 || b2 == v82Var.T0 || b2 == v82Var.P0 || b2 == v82Var.Q0 || b2 == v82Var.U0 || b2 == v82Var.V0 || b2 == v82Var.Z0.b || b2 == v82Var.Y0.b || b2 == v82Var.X0) {
                    break;
                }
                break;
            case 1:
                int b3 = hh9Var.b();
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
                int b4 = hh9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b4 != dataSettingsActivity.e && b4 != dataSettingsActivity.f && b4 != dataSettingsActivity.h && b4 != dataSettingsActivity.s) {
                    i5 = dataSettingsActivity.useLessDataForCallsRow;
                    if (b4 != i5 && b4 != dataSettingsActivity.w) {
                        i6 = dataSettingsActivity.proxyRow;
                        if (b4 != i6) {
                            i7 = dataSettingsActivity.clearDraftsRow;
                            if (b4 != i7 && b4 != dataSettingsActivity.F && b4 != dataSettingsActivity.E && b4 != dataSettingsActivity.G && b4 != dataSettingsActivity.H && b4 != dataSettingsActivity.L && b4 != dataSettingsActivity.K && b4 != dataSettingsActivity.n) {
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
                if (ft8.G(3)[hh9Var.f] == 1) {
                    break;
                }
                break;
            case 6:
                int b5 = hh9Var.b();
                ro6 ro6Var = (ro6) obj;
                if (b5 == ro6Var.c || b5 == ro6Var.d || b5 == ro6Var.e || b5 == ro6Var.f || b5 == ro6Var.h || b5 == ro6Var.r) {
                    break;
                }
                break;
            case 7:
                int b6 = hh9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b6 != notificationsSettingsActivity.y && b6 != notificationsSettingsActivity.E && b6 != notificationsSettingsActivity.F && b6 != notificationsSettingsActivity.L && b6 != notificationsSettingsActivity.N && b6 != notificationsSettingsActivity.T && b6 != notificationsSettingsActivity.O && b6 != notificationsSettingsActivity.M && b6 != notificationsSettingsActivity.S && b6 != notificationsSettingsActivity.G && b6 != notificationsSettingsActivity.H && b6 != notificationsSettingsActivity.P && b6 != notificationsSettingsActivity.r && b6 != notificationsSettingsActivity.s && b6 != notificationsSettingsActivity.U && b6 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 8:
                int b7 = hh9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i12 = passcodeActivity.fingerprintRow;
                if (b7 != i12) {
                    i13 = passcodeActivity.autoLockRow;
                    if (b7 != i13 && b7 != passcodeActivity.O) {
                        i14 = passcodeActivity.changePasscodeRow;
                        if (b7 != i14) {
                            i15 = passcodeActivity.disablePasscodeRow;
                            if (b7 != i15 && b7 != passcodeActivity.K && b7 != passcodeActivity.L) {
                            }
                        }
                    }
                }
                break;
            case 11:
                ci8 ci8Var = (ci8) obj;
                if (ci8Var.K == null) {
                    if (TextUtils.isEmpty(ci8Var.w)) {
                        if (hh9Var.f != 3) {
                        }
                    } else if (hh9Var.b() >= ci8Var.f.size()) {
                    }
                }
                break;
            case 13:
                int b8 = hh9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i16 = proxyListActivity.useProxyRow;
                if (b8 != i16 && b8 != proxyListActivity.w) {
                    i17 = proxyListActivity.proxyAddRow;
                    if (b8 != i17 && b8 != proxyListActivity.E && (b8 < proxyListActivity.n || b8 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 14:
                if (hh9Var.f == 0) {
                    break;
                }
                break;
            case 16:
                if (hh9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        eva evaVar;
        eva evaVar2;
        eva evaVar3;
        eva evaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        evaVar = ((e) proxyListActivity).simpleActionBar;
        boolean M = evaVar.M();
        if (size <= 0) {
            if (M) {
                evaVar2 = ((e) proxyListActivity).simpleActionBar;
                evaVar2.L();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        evaVar3 = ((e) proxyListActivity).simpleActionBar;
        evaVar3.Y(size, M);
        if (M) {
            return;
        }
        evaVar4 = ((e) proxyListActivity).simpleActionBar;
        evaVar4.f0();
        int i2 = proxyListActivity.n;
        n(i2, proxyListActivity.r - i2, 2);
    }

    public final void F() {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        proxyListActivity.F.clear();
        int i = proxyListActivity.n;
        n(i, proxyListActivity.r - i, 1);
        E();
    }

    public final void N(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        ioa ioaVar = (ioa) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(ioaVar)) {
            arrayList.remove(ioaVar);
        } else {
            arrayList.add(ioaVar);
        }
        h(i, 1);
        E();
    }

    @Override // lg9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((v82) obj).c1;
            case 1:
                return ((DataAutoDownloadActivity) obj).y;
            case 2:
                return ((DataSettingsActivity) obj).U;
            case 3:
                return ((gk4) obj).h.size();
            case 4:
                int size = ((bl4) obj).q1.size();
                return size < 10 ? size + 1 : size;
            case 5:
                return ((jp4) obj).F.size();
            case 6:
                return ((ro6) obj).w;
            case 7:
                return ((NotificationsSettingsActivity) obj).V;
            case 8:
                return ((PasscodeActivity) obj).Q;
            case 9:
                if (((pg8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 10:
                return ((uh8) obj).G;
            case 11:
                ci8 ci8Var = (ci8) obj;
                ArrayList arrayList = ci8Var.n;
                ArrayList arrayList2 = ci8Var.f;
                lu6 lu6Var = ci8Var.K;
                if (lu6Var != null) {
                    return lu6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!ci8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(ci8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 12:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                am8 am8Var = photoViewer.d;
                if (am8Var == null || am8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 13:
                return ((ProxyListActivity) obj).e;
            case 14:
                return ek6.g() + 1;
            case 15:
                ArrayList arrayList3 = ((hpb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 16:
                return ((ArrayList) obj).size();
            default:
                return ((gtc) obj).h.size();
        }
    }

    @Override // lg9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 3:
                i2 = ((gk4) obj).m0.get(i);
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
                if (i == proxyListActivity.E) {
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
                return ((ioa) proxyListActivity.G.get(i - r2)).hashCode();
            case 15:
                if (((hpb) this.d).x == null) {
                    return 0L;
                }
                return ((oy6) r2.get(i)).a.hashCode();
            case 17:
                i2 = ((dtc) ((gtc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // lg9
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
                v82 v82Var = (v82) obj;
                if (i == v82Var.N0 || i == v82Var.R0 || i == v82Var.S0 || i == v82Var.O0 || i == v82Var.P0 || i == v82Var.Q0 || i == v82Var.T0 || i == v82Var.Y0.b || i == v82Var.Z0.b) {
                    return 10;
                }
                if (i == v82Var.x0 || i == v82Var.E0 || i == v82Var.I0 || i == v82Var.A0) {
                    return 0;
                }
                if (i == v82Var.D0) {
                    return 1;
                }
                if (i == v82Var.H0 || i == v82Var.J0 || i == v82Var.C0 || i == v82Var.W0) {
                    return 2;
                }
                if (i == v82Var.G0 || i == v82Var.U0 || i == v82Var.X0) {
                    return 3;
                }
                if (i == v82Var.y0) {
                    return 4;
                }
                if (i == v82Var.z0) {
                    return 11;
                }
                if (i == v82Var.B0) {
                    return 7;
                }
                if (i == v82Var.K0 || i == v82Var.L0 || i == v82Var.V0) {
                    return 6;
                }
                if (i == v82Var.M0) {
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
                if (i == dataSettingsActivity.r || i == dataSettingsActivity.x || i == dataSettingsActivity.O || i == dataSettingsActivity.Q || i == dataSettingsActivity.M || i == dataSettingsActivity.R || i == dataSettingsActivity.T) {
                    return 0;
                }
                if (i == dataSettingsActivity.d || i == dataSettingsActivity.y || i == dataSettingsActivity.N || i == 0 || i == dataSettingsActivity.P || i == dataSettingsActivity.J || i == dataSettingsActivity.S) {
                    return 2;
                }
                if (i == dataSettingsActivity.F || i == dataSettingsActivity.E || i == dataSettingsActivity.G || i == dataSettingsActivity.H || i == dataSettingsActivity.K || i == dataSettingsActivity.L) {
                    return 3;
                }
                if (i == dataSettingsActivity.I) {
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
                return ft8.F(((bp4) ((jp4) obj).F.get(i)).b);
            case 6:
                ro6 ro6Var = (ro6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == ro6Var.c || i == ro6Var.d || i == ro6Var.e || i == ro6Var.f || i == ro6Var.h) {
                    return 1;
                }
                if (i == ro6Var.n) {
                    return 2;
                }
                return i != ro6Var.r ? 4 : 3;
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (i == notificationsSettingsActivity.L || i == notificationsSettingsActivity.N || i == notificationsSettingsActivity.T || i == notificationsSettingsActivity.H || i == notificationsSettingsActivity.O || i == notificationsSettingsActivity.F || i == notificationsSettingsActivity.y || i == notificationsSettingsActivity.r) {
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
                                                    if (i != i20 && i != notificationsSettingsActivity.Q) {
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
                                                                                if (i == notificationsSettingsActivity.K || i == notificationsSettingsActivity.E || i == notificationsSettingsActivity.M || i == notificationsSettingsActivity.S || i == notificationsSettingsActivity.G || i == notificationsSettingsActivity.P || i == notificationsSettingsActivity.U) {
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
                if (i != i28 && i != passcodeActivity.O && i != passcodeActivity.L && i != passcodeActivity.K) {
                    i29 = passcodeActivity.changePasscodeRow;
                    if (i != i29) {
                        i30 = passcodeActivity.autoLockRow;
                        if (i != i30) {
                            i31 = passcodeActivity.disablePasscodeRow;
                            if (i != i31) {
                                if (i == passcodeActivity.I || i == passcodeActivity.P || i == passcodeActivity.H || i == passcodeActivity.M) {
                                    return 2;
                                }
                                if (i == passcodeActivity.N || i == passcodeActivity.J) {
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
                uh8 uh8Var = (uh8) obj;
                return (i == uh8Var.E || i == uh8Var.F) ? 1 : 0;
            case 11:
                ci8 ci8Var = (ci8) obj;
                ArrayList arrayList = ci8Var.f;
                if (ci8Var.Z) {
                    return 2;
                }
                if (ci8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i == ci8Var.n.size() ? 4 : 3;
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
                if (i == i32 || i == proxyListActivity.E) {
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        boolean z;
        String i0;
        int i2;
        int i3;
        int i4;
        int i5;
        String M0;
        int i6;
        int i7;
        kt3 o;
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
        kt3 o2;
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
        avb avbVar;
        int i32;
        TextView textView;
        ftc ftcVar;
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
                v82 v82Var = (v82) obj2;
                boolean z8 = v82Var.q0;
                pnc pncVar = v82Var.Y0;
                pnc pncVar2 = v82Var.Z0;
                cyb cybVar = v82Var.c;
                boolean z9 = v82Var.J;
                int i35 = hh9Var.f;
                View view = hh9Var.a;
                if (i35 != 0) {
                    if (i35 != 6) {
                        if (i35 != 2) {
                            if (i35 != 3) {
                                if (i35 != 9) {
                                    if (i35 == 10) {
                                        uq8 uq8Var = (uq8) view;
                                        uq8Var.setDivider(false);
                                        if (i == v82Var.N0) {
                                            uq8Var.a(ki6.M0(2131746766, null), ki6.M0(2131746765, null), bs5.c, R.drawable.filled_poll_view_24, !v82Var.m0);
                                        } else {
                                            if (i == v82Var.R0) {
                                                uq8Var.a(ki6.M0(2131746791, null), ki6.M0(2131746790, null), bs5.f, R.drawable.filled_poll_multiple_24, v82Var.n0);
                                            } else if (i == v82Var.P0) {
                                                uq8Var.a(ki6.M0(2131746789, null), ki6.M0(2131746788, null), bs5.w, R.drawable.filled_poll_revote_24, v82Var.g0);
                                            } else if (i == v82Var.O0) {
                                                uq8Var.a(ki6.M0(2131746793, null), ki6.M0(2131746792, null), bs5.s, R.drawable.filled_poll_add_24, v82Var.i0);
                                            } else if (i == v82Var.Q0) {
                                                uq8Var.a(ki6.M0(2131746764, null), ki6.M0(2131746763, null), bs5.h, R.drawable.filled_poll_shuffle_24, v82Var.h0);
                                            } else if (i == v82Var.S0) {
                                                uq8Var.a(ki6.M0(2131746768, null), ki6.M0(2131746767, null), bs5.n, R.drawable.filled_poll_correct_24, v82Var.o0);
                                            } else if (i == pncVar2.b) {
                                                uq8Var.a(ki6.M0(2131746779, null), ki6.M0(2131746778, null), bs5.e, R.drawable.filled_location, pncVar2.a);
                                            } else if (i == pncVar.b) {
                                                uq8Var.a(ki6.M0(2131746771, null), ki6.M0(2131746770, null), bs5.d, R.drawable.msg_folders_groups, pncVar.a);
                                            } else if (i == v82Var.T0) {
                                                uq8Var.a(ki6.M0(2131746777, null), ki6.M0(2131746776, null), bs5.r, R.drawable.filled_poll_deadline_24, (v82Var.j0 == 0 && v82Var.k0 == 0) ? false : true);
                                                uq8Var = uq8Var;
                                                uq8Var.setDivider((v82Var.j0 == 0 && v82Var.k0 == 0) ? false : true);
                                            }
                                            uq8Var = uq8Var;
                                        }
                                        if (i == v82Var.S0) {
                                            uq8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == v82Var.O0) {
                                            Switch checkBox = uq8Var.getCheckBox();
                                            if (!v82Var.o0 && !v82Var.m0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            uq8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view.requestLayout();
                                    break;
                                }
                            } else {
                                avb avbVar2 = (avb) view;
                                if (i == v82Var.X0) {
                                    String M04 = ki6.M0(2131746787, null);
                                    ArrayList arrayList = v82Var.b1;
                                    if (arrayList.isEmpty()) {
                                        i0 = ki6.M0(2131745451, null);
                                        z = false;
                                    } else {
                                        z = false;
                                        i0 = arrayList.size() == 1 ? ki6.i0(2131750475, (String) arrayList.get(0)) : ki6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    avbVar2.q(M04, i0, z, true);
                                    break;
                                } else if (i == v82Var.U0) {
                                    v82Var.j0(avbVar2, false);
                                    break;
                                } else {
                                    avbVar2.g(-1, gyb.Rl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int u0 = gyb.u0(gyb.H6, cybVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(u0, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.e7, cybVar), mode));
                                    v82Var.A1 = drawable;
                                    v82Var.B1 = drawable2;
                                    avbVar2.p(ki6.M0(z9 ? 2131743624 : 2131754464, null), new lp2(drawable, drawable2), false);
                                    avbVar2.y = 20;
                                    avbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            qvb qvbVar = (qvb) view;
                            qvbVar.setFixedSize(0);
                            new lp2(new ColorDrawable(gyb.u0(gyb.U6, cybVar)), gyb.W0(context, R.drawable.greydivider_bottom, gyb.V6)).x = true;
                            if (i == v82Var.C0) {
                                qvbVar.setText(ki6.M0(2131754465, null));
                                break;
                            } else if (i == v82Var.J0) {
                                qvbVar.setFixedSize(12);
                                qvbVar.setText(null);
                                break;
                            } else {
                                int i36 = v82Var.V - v82Var.b0;
                                if (i36 <= 0) {
                                    qvbVar.setText(ki6.M0(z9 ? 2131743664 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    qvbVar.setText(ki6.H(',', "TodoNewTaskInfo", i36));
                                    break;
                                } else if (i == v82Var.W0) {
                                    qvbVar.setText(ki6.M0(2131746780, null));
                                    break;
                                } else {
                                    qvbVar.setText(ki6.a0(null, null, 2131754463, ki6.G(i36, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        evb evbVar = (evb) view;
                        if (i == v82Var.K0) {
                            evbVar.f(ki6.M0(2131743649, null), v82Var.r0, v82Var.L0 != -1);
                            evbVar.e(null, true);
                            break;
                        } else if (i == v82Var.L0) {
                            evbVar.f(ki6.M0(2131743648, null), v82Var.s0, false);
                            evbVar.e(null, true);
                            break;
                        } else if (i == v82Var.V0) {
                            evbVar.f(ki6.M0(2131746781, null), v82Var.l0, false);
                            evbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    yl5 yl5Var = (yl5) view;
                    if (i == v82Var.x0) {
                        yl5Var.getTextView().setGravity(19);
                        yl5Var.setText(ki6.M0(z9 ? 2131743610 : 2131746807, null));
                        break;
                    } else if (i == v82Var.A0) {
                        yl5Var.getTextView().setGravity(19);
                        yl5Var.setText(ki6.M0(2131754466, null));
                        break;
                    } else {
                        yl5Var.getTextView().setGravity((ki6.a0 ? 5 : 3) | 16);
                        if (i == v82Var.E0) {
                            if (z8) {
                                yl5Var.setText(ki6.M0(2131746089, null));
                                break;
                            } else {
                                yl5Var.setText(ki6.M0(z9 ? 2131743628 : 2131754231, null));
                                break;
                            }
                        } else if (i == v82Var.I0) {
                            yl5Var.setText(ki6.M0(2131745129, null));
                            break;
                        }
                    }
                }
                break;
            case 1:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i37 = dataAutoDownloadActivity.f;
                kt3 kt3Var = dataAutoDownloadActivity.H;
                int i38 = hh9Var.f;
                View view2 = hh9Var.a;
                if (i38 != 0) {
                    if (i38 != 2) {
                        if (i38 != 3) {
                            if (i38 != 4) {
                                if (i38 == 5) {
                                    qvb qvbVar2 = (qvb) view2;
                                    if (i == dataAutoDownloadActivity.x) {
                                        qvbVar2.setText(ki6.M0(2131753829, null));
                                        qvbVar2.setFixedSize(0);
                                        qvbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i37 == 0) {
                                                qvbVar2.setText(ki6.M0(2131753809, null));
                                            } else if (i37 == 1) {
                                                qvbVar2.setText(ki6.M0(2131753804, null));
                                            } else if (i37 == 2) {
                                                qvbVar2.setText(ki6.M0(2131753807, null));
                                            }
                                            qvbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            qvbVar2.setText(null);
                                            qvbVar2.setFixedSize(12);
                                            qvbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                fx7 fx7Var = (fx7) view2;
                                fx7Var.setDrawLine(true);
                                i3 = dataAutoDownloadActivity.photosRow;
                                if (i == i3) {
                                    M0 = ki6.M0(2131753803, null);
                                    i6 = 1;
                                } else {
                                    i4 = dataAutoDownloadActivity.videosRow;
                                    if (i == i4) {
                                        M0 = ki6.M0(2131753792, null);
                                        i6 = 4;
                                    } else {
                                        i5 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i5) {
                                            M0 = ki6.M0(2131753795, null);
                                            fx7Var.setDrawLine(false);
                                            i6 = -1;
                                        } else {
                                            M0 = ki6.M0(2131753824, null);
                                            i6 = 8;
                                        }
                                    }
                                }
                                if (i37 == 0) {
                                    i14 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = lt3.q(i14).n();
                                } else if (i37 == 1) {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = lt3.q(i8).p();
                                } else {
                                    i7 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = lt3.q(i7).o();
                                }
                                long j = o.b[lt3.x(i6)];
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
                                                    sb.append(ki6.M0(2131753827, null));
                                                } else if (i39 == 1) {
                                                    sb.append(ki6.M0(2131753800, null));
                                                } else if (i39 == 2) {
                                                    sb.append(ki6.M0(2131753821, null));
                                                } else if (i39 == 3) {
                                                    sb.append(ki6.M0(2131753828, null));
                                                }
                                                i10++;
                                            }
                                            i39++;
                                        } else if (i10 == 4) {
                                            sb.setLength(0);
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            if (i == i12) {
                                                sb.append(ki6.M0(2131753812, null));
                                            } else {
                                                sb.append(ki6.a0("AutoDownloadUpToOnAllChats", null, 2131753793, bm.j0(j, false, false)));
                                            }
                                        } else if (i10 == 0) {
                                            sb.append(ki6.M0(2131753814, null));
                                        } else {
                                            i11 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i11 ? new StringBuilder(ki6.a0("AutoDownloadOnFor", null, 2131753811, sb.toString())) : new StringBuilder(ki6.a0("AutoDownloadOnUpToFor", null, 2131753806, bm.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(ki6.a0("AutoDownloadOn", null, 2131753813, sb.toString()));
                                    i10 = 1;
                                } else {
                                    sb = new StringBuilder(ki6.a0("AutoDownloadOff", null, 2131753814, sb.toString()));
                                    i10 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    fx7Var.setChecked(i10 != 0);
                                }
                                boolean z10 = i10 != 0;
                                i13 = dataAutoDownloadActivity.storiesRow;
                                fx7Var.b(M0, sb, 0, z10, 0, true, i != i13, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.s0((swa) view2);
                            break;
                        }
                    } else {
                        yl5 yl5Var2 = (yl5) view2;
                        if (i == dataAutoDownloadActivity.r) {
                            yl5Var2.setText(ki6.M0(2131753825, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            yl5Var2.setText(ki6.M0(2131753794, null));
                            break;
                        }
                    }
                } else {
                    evb evbVar2 = (evb) view2;
                    i2 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i2) {
                        evbVar2.setDrawCheckRipple(true);
                        evbVar2.f(ki6.M0(2131753816, null), kt3Var.g, false);
                        evbVar2.setTag(Integer.valueOf(kt3Var.g ? gyb.Z5 : gyb.Y5));
                        izb.h(kt3Var.g ? gyb.Z5 : gyb.Y5, null, evbVar2);
                        break;
                    }
                }
                break;
            case 2:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i40 = hh9Var.f;
                View view3 = hh9Var.a;
                switch (i40) {
                    case 1:
                        ywb ywbVar = (ywb) view3;
                        ywbVar.setCanDisable(false);
                        izb.X(ywbVar.getTextView(), gyb.A6, null);
                        i15 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i15) {
                            ywbVar.setIcon(0);
                            int i41 = oj7.e1().getInt("VoipDataSaving", lvc.c());
                            ywbVar.c(ki6.M0(2131742783, null), i41 != 0 ? i41 != 1 ? i41 != 2 ? i41 != 3 ? null : ki6.M0(2131743351, null) : ki6.M0(2131743354, null) : ki6.M0(2131743352, null) : ki6.M0(2131743353, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i16 = dataSettingsActivity.proxyRow;
                            if (i == i16) {
                                ywbVar.setIcon(0);
                                ywbVar.b(ki6.M0(2131746243, null), false);
                                break;
                            } else {
                                i17 = dataSettingsActivity.resetDownloadRow;
                                if (i == i17) {
                                    ywbVar.setIcon(0);
                                    ywbVar.setCanDisable(true);
                                    izb.X(ywbVar.getTextView(), gyb.j7, null);
                                    ywbVar.b(ki6.M0(2131745750, null), false);
                                    break;
                                } else {
                                    i18 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i18) {
                                        ywbVar.setIcon(0);
                                        ywbVar.b(ki6.M0(2131746485, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        yl5 yl5Var3 = (yl5) view3;
                        if (i == dataSettingsActivity.d) {
                            yl5Var3.setText(ki6.M0(2131753753, null));
                            break;
                        } else if (i == 0) {
                            yl5Var3.setText(ki6.M0(2131751635, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            yl5Var3.setText(ki6.M0(2131752571, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            yl5Var3.setText(ki6.M0(2131746253, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            yl5Var3.setText(ki6.M0(2131743994, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            yl5Var3.setText(ki6.M0(2131753750, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            yl5Var3.setText(ki6.M0(2131745558, null));
                            break;
                        }
                        break;
                    case 3:
                        evb evbVar3 = (evb) view3;
                        if (i == dataSettingsActivity.E) {
                            evbVar3.f(ki6.M0(2131751103, null), joa.w0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                evbVar3.f("(beta only) Show MKV as Video", joa.y0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                evbVar3.f("(beta only) Stream All Videos", joa.x0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = ki6.M0(2131753751, null);
                                boolean z11 = joa.a;
                                evbVar3.f(M05, bf6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = ki6.M0(2131753749, null);
                                boolean z12 = joa.a;
                                evbVar3.f(M06, bf6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        qvb qvbVar3 = (qvb) view3;
                        if (i == dataSettingsActivity.I) {
                            qvbVar3.setText(ki6.M0(2131751117, null));
                            break;
                        }
                        break;
                    case 5:
                        fx7 fx7Var2 = (fx7) view3;
                        i19 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i19) {
                            M03 = ki6.M0(2131745559, null);
                            k2a k2aVar = t9f.a;
                            i31 = ((e) dataSettingsActivity).currentAccount;
                            c = k2aVar.c(i31);
                            a = t9f.a.a();
                        } else {
                            i20 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i20) {
                                M03 = ki6.M0(2131745566, null);
                                k2a k2aVar2 = t9f.b;
                                i30 = ((e) dataSettingsActivity).currentAccount;
                                c = k2aVar2.c(i30);
                                a = t9f.b.a();
                            } else {
                                i21 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i21) {
                                    M03 = ki6.M0(2131745568, null);
                                    k2a k2aVar3 = t9f.c;
                                    i29 = ((e) dataSettingsActivity).currentAccount;
                                    c = k2aVar3.c(i29);
                                    z3 = t9f.c.a();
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
                                                    sb2.append(ki6.M0(2131747843, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(ki6.M0(2131753802, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(ki6.M0(2131753791, null));
                                                        sb2.append(String.format(" (%1$s)", bm.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(ki6.M0(2131753823, null));
                                                        sb2.append(String.format(" (%1$s)", bm.j0(jArr[lt3.x(8)], true, false)));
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
                                    fx7Var2.setAnimationsEnabled(true);
                                    fx7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = ki6.M0(2131742341, null);
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = lt3.q(i27).N.g;
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = lt3.q(i28).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = ki6.M0(2131742343, null);
                                        i25 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = lt3.q(i25).O.g;
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = lt3.q(i26).p();
                                    } else {
                                        M02 = ki6.M0(2131742342, null);
                                        i22 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = lt3.q(i22).P.g;
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = lt3.q(i23).o();
                                        i24 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i24 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        fx7Var2.setAnimationsEnabled(true);
                                        fx7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    fx7Var2.setAnimationsEnabled(true);
                                    fx7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        fx7Var2.setAnimationsEnabled(true);
                        fx7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        avb avbVar3 = (avb) view3;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                avbVar3.r(ki6.M0(2131744376, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                avbVar = avbVar3;
                                avbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                avbVar = avbVar3;
                                String M07 = ki6.M0(2131744376, null);
                                long j2 = dataSettingsActivity.Y;
                                avbVar.r(M07, j2 <= 0 ? "" : bm.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                avbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            avbVar = avbVar3;
                            if (i == dataSettingsActivity.w) {
                                i32 = ((e) dataSettingsActivity).currentAccount;
                                zbb c4 = zbb.c(i32);
                                avbVar.r(ki6.M0(2131748009, null), bm.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(joa.d0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i34 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i34)).getAbsolutePath();
                                                if (absolutePath2.startsWith(joa.d0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i34++;
                                                }
                                            }
                                        }
                                    }
                                    avbVar.r(ki6.M0(2131744380, null), ki6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748909 : 2131745480, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                avbVar = avbVar;
                            }
                        }
                        avbVar.setOffsetFromImage(64);
                        break;
                }
            case 3:
                ek4 ek4Var = (ek4) hh9Var.a;
                int id = ek4Var.b != null ? ek4Var.getId() : -1;
                ck4 ck4Var = (ck4) ((gk4) obj2).h.get(i);
                ek4Var.b = ck4Var;
                ek4Var.e = i;
                ek4Var.setContentDescription(ck4Var.b);
                ek4Var.requestLayout();
                boolean z18 = ek4Var.n;
                ck4 ck4Var2 = ek4Var.b;
                if (z18 != (ck4Var2 != null && ck4Var2.g)) {
                    bn.release(ek4Var, ek4Var.r);
                    bn.release(ek4Var, ek4Var.P);
                    bn.release(ek4Var, ek4Var.R);
                    bn.release(ek4Var, ek4Var.T);
                    if (ek4Var.m0) {
                        ek4Var.r = bn.update(ek4Var.b.g ? 26 : 0, ek4Var, ek4Var.r, ek4Var.s);
                        ek4Var.P = bn.update(ek4Var.b.g ? 26 : 0, ek4Var, ek4Var.P, ek4Var.Q);
                        ek4Var.R = bn.update(ek4Var.b.g ? 26 : 0, ek4Var, ek4Var.R, ek4Var.S);
                        ek4Var.T = bn.update(ek4Var.b.g ? 26 : 0, ek4Var, ek4Var.T, ek4Var.U);
                    }
                    ek4Var.n = ek4Var.b.g;
                }
                if (id != ek4Var.getId()) {
                    ek4Var.l0 = ek4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 4:
                Activity activity = (Activity) obj;
                py0 py0Var = (py0) hh9Var.a;
                bl4 bl4Var = (bl4) obj2;
                ArrayList arrayList2 = bl4Var.r1;
                ArrayList arrayList3 = bl4Var.q1;
                if (i < arrayList3.size()) {
                    izb.s(py0Var.getImageView(), gyb.D5, null, PorterDuff.Mode.MULTIPLY);
                    ti7 ti7Var = (ti7) arrayList3.get(i);
                    izb.X(py0Var.getTextView(), gyb.d5, null);
                    int i44 = ti7Var.g;
                    int i45 = oj7.x5;
                    int i46 = i44 & 31;
                    py0Var.a(db7.E5(ry3.m(ti7Var.b, py0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), ti7Var.c, py0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new or4(bl4Var.getContext(), i46 == 3 ? R.drawable.msg_openprofile : ((i44 & 64) == 0 || i46 != 31) ? i46 == 8 ? R.drawable.msg_channel : i46 == 4 ? R.drawable.msg_groups : i46 == 1 ? R.drawable.msg_contacts : i46 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, ti7Var.m), false);
                    py0Var.getTextView().setEmojiColor(gyb.u0(gyb.xi, bl4Var.H0));
                    for (int i47 = 0; i47 < arrayList2.size(); i47++) {
                        if (!ti7Var.a(k5.a(bl4Var.a), ((Long) arrayList2.get(i47)).longValue())) {
                            z7 = false;
                        }
                    }
                    py0Var.setChecked(z7);
                    break;
                } else {
                    py0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = py0Var.getImageView();
                    int i48 = gyb.H6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    izb.x(imageView, drawable3, i48, null, mode2);
                    izb.x(py0Var.getImageView(), drawable4, gyb.e7, null, mode2);
                    lp2 lp2Var = new lp2(drawable3, drawable4);
                    izb.X(py0Var.getTextView(), gyb.k6, null);
                    py0Var.a(ki6.M0(2131751675, null), 0, lp2Var, false);
                    break;
                }
                break;
            case 5:
                View view4 = hh9Var.a;
                bp4 bp4Var = (bp4) ((jp4) obj2).F.get(i);
                int i49 = bp4Var.b;
                so soVar = bp4Var.f;
                String str2 = bp4Var.a;
                int F = ft8.F(i49);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            ip4 ip4Var = (ip4) view4;
                            ip4Var.f = str2.toString();
                            ip4Var.d = ((Float) soVar.get(null)).floatValue();
                            ip4Var.b = bp4Var.d;
                            ip4Var.c = bp4Var.e;
                            ip4Var.e = soVar;
                            ip4Var.invalidate();
                            break;
                        }
                    } else {
                        yl5 yl5Var4 = (yl5) view4;
                        yl5Var4.setTextColor(gyb.v0(null, gyb.F6, false));
                        yl5Var4.setText(str2);
                        break;
                    }
                } else {
                    md mdVar = (md) view4;
                    mdVar.setTextColor(gyb.v0(null, gyb.d5, false));
                    mdVar.a(0, str2);
                    break;
                }
                break;
            case 6:
                ro6 ro6Var = (ro6) obj2;
                int i50 = hh9Var.f;
                View view5 = hh9Var.a;
                if (i50 != 0) {
                    if (i50 != 1) {
                        if (i50 != 3) {
                            if (i50 == 4) {
                                qvb qvbVar4 = (qvb) view5;
                                if (i == ro6Var.s) {
                                    qvbVar4.setText(ki6.M0(2131748460, null));
                                    break;
                                }
                            }
                        } else {
                            ywb ywbVar2 = (ywb) view5;
                            if (i == ro6Var.r) {
                                izb.X(ywbVar2.getTextView(), gyb.j7, null);
                                ywbVar2.b(ki6.M0(2131748459, null), false);
                                break;
                            }
                        }
                    } else {
                        lvb lvbVar = (lvb) view5;
                        if (i == ro6Var.c) {
                            lvbVar.b(R.drawable.msg_contact_add, ki6.M0(2131754461, null), ki6.M0(2131754460, null), true);
                            break;
                        } else if (i == ro6Var.d) {
                            lvbVar.b(R.drawable.msg_permissions, ki6.M0(2131745155, null), ki6.M0(2131745154, null), true);
                            break;
                        } else if (i == ro6Var.e) {
                            lvbVar.b(R.drawable.msg_clearcache, ki6.M0(2131752057, null), ki6.M0(2131752053, null), true);
                            break;
                        } else if (i == ro6Var.f) {
                            lvbVar.b(R.drawable.msg_newphone, ki6.M0(2131752512, null), ki6.M0(2131752511, null), true);
                            break;
                        } else if (i == ro6Var.h) {
                            lvbVar.b(R.drawable.msg_help, ki6.M0(2131751742, null), ki6.M0(2131751741, null), false);
                            break;
                        }
                    }
                } else {
                    yl5 yl5Var5 = (yl5) view5;
                    if (i == 0) {
                        yl5Var5.setText(ki6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 7:
                G(hh9Var, i);
                break;
            case 8:
                H(hh9Var, i);
                break;
            case 9:
                fi8 fi8Var = (fi8) hh9Var.a;
                pg8 pg8Var = (pg8) obj2;
                fi8Var.setAlbumsCount(pg8Var.n);
                while (true) {
                    byte b2 = pg8Var.n;
                    if (i33 >= b2) {
                        fi8Var.requestLayout();
                        break;
                    } else {
                        int i51 = (b2 * i) + i33;
                        if (i51 < pg8Var.d.size()) {
                            fi8Var.a(i33, (lu6) pg8Var.d.get(i51));
                        } else {
                            fi8Var.a(i33, null);
                        }
                        i33++;
                    }
                }
            case 10:
                I(hh9Var, i);
                break;
            case 11:
                J(hh9Var, i);
                break;
            case 12:
                K(hh9Var, i);
                break;
            case 13:
                L(hh9Var, i);
                break;
            case 14:
                qta qtaVar = (qta) obj2;
                int i52 = hh9Var.f;
                if (i52 == 0) {
                    ((nta) hh9Var.a).setDialog(qta.y0(i - 1));
                    break;
                } else if (i52 == 1 && (textView = qtaVar.k1) != null) {
                    textView.setText(ki6.a0("SharingLiveLocationTitle", null, 2131745026, ki6.G(ek6.g(), "Chats", new Object[0])));
                    break;
                }
                break;
            case 15:
                M(hh9Var, i);
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) obj2;
                if (hh9Var.f == 0) {
                    ki3 ki3Var = (ki3) hh9Var.a;
                    ki3Var.s2 = i != arrayList4.size() - 1;
                    ki3Var.setDialog((fi3) arrayList4.get(i));
                    break;
                }
                break;
            default:
                etc etcVar = (etc) hh9Var.a;
                gtc gtcVar = (gtc) obj2;
                dtc dtcVar = (dtc) gtcVar.h.get(i);
                etcVar.a = dtcVar;
                etcVar.setContentDescription(dtcVar.b);
                etcVar.setAlpha(1.0f);
                etcVar.requestLayout();
                if (gtcVar.n0 && (ftcVar = gtcVar.E) != null && ftcVar.s(i)) {
                    z5 = true;
                }
                etcVar.setReordering(z5);
                break;
        }
    }

    @Override // lg9
    public final void u(hh9 hh9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = hh9Var.f;
                View view = hh9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    p69 p69Var = (p69) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != p69Var.h) {
                        p69Var.h = contains;
                        p69Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        p69Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (hh9Var.f != 3 || !list.contains(0)) {
                    t(hh9Var, i);
                    break;
                } else {
                    evb evbVar = (evb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            evbVar.setChecked(joa.W0);
                            break;
                        }
                    } else {
                        evbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.u(hh9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [o82] */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View yl5Var;
        View view;
        FrameLayout frameLayout;
        View view2;
        View yl5Var2;
        cyb cybVar;
        cyb cybVar2;
        cyb cybVar3;
        cyb cybVar4;
        cyb cybVar5;
        View evbVar;
        eh8 eh8Var;
        ViewGroup viewGroup2;
        View cmaVar;
        FrameLayout frameLayout2;
        byte b = this.c;
        byte b2 = 6;
        byte b3 = 4;
        byte b4 = 3;
        Object obj = this.e;
        final byte b5 = 2;
        final byte b6 = 1;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj2;
                v82 v82Var = (v82) obj;
                boolean z = v82Var.J;
                cyb cybVar6 = v82Var.c;
                switch (i) {
                    case 0:
                        yl5Var = new yl5((Context) obj2, gyb.F6, 21, 15, false, v82Var.c);
                        break;
                    case 1:
                        View cmaVar2 = new cma(context, (ss9) null);
                        new lp2(new ColorDrawable(gyb.u0(gyb.U6, cybVar6)), gyb.W0(context, R.drawable.greydivider, gyb.V6)).x = true;
                        yl5Var = cmaVar2;
                        break;
                    case 2:
                        yl5Var = new qvb(context, cybVar6);
                        break;
                    case 3:
                        yl5Var = new avb(context, cybVar6);
                        break;
                    case 4:
                    case 11:
                        p82 p82Var = new p82(this, (Context) obj2, v82Var.U ? 1 : 0, v82Var.c, i);
                        if (i == 11 && !z) {
                            p82Var.setTextRight(98);
                            vp8 b7 = p82Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b7.setOnClickListener(new View.OnClickListener(this) { // from class: o82
                                public final /* synthetic */ t82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b8 = z2;
                                    t82 t82Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((v82) t82Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((v82) t82Var.e).t0(-3);
                                            break;
                                        default:
                                            ((v82) t82Var.e).m0(view3, (wq8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        p82Var.e();
                        p82Var.setIconsColor(gyb.i7);
                        p82Var.c(new q82(this, p82Var, i));
                        yl5Var = p82Var;
                        break;
                    case 5:
                    default:
                        s82 s82Var = new s82(this, (Context) obj2, v82Var.U ? 1 : 0, new View.OnClickListener(this) { // from class: o82
                            public final /* synthetic */ t82 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view3) {
                                byte b8 = b5;
                                t82 t82Var = this.b;
                                switch (b8) {
                                    case 0:
                                        ((v82) t82Var.e).t0(-2);
                                        break;
                                    case 1:
                                        ((v82) t82Var.e).t0(-3);
                                        break;
                                    default:
                                        ((v82) t82Var.e).m0(view3, (wq8) view3.getParent(), true);
                                        break;
                                }
                            }
                        }, v82Var.c);
                        if (!z) {
                            s82Var.setTextRight(uv7.V1);
                            s82Var.b().setOnClickListener(new fd1((Object) this, (Object) s82Var, (byte) 12));
                        }
                        int i2 = gyb.i7;
                        s82Var.setIconsColor(i2);
                        yi2 yi2Var = s82Var.r;
                        if (yi2Var != null) {
                            yi2Var.getCheckBoxBase().i(bm.M(6.0f));
                            CheckBoxBase checkBoxBase = yi2Var.getCheckBoxBase();
                            float f = s82Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        s82Var.getCheckBox().b(-1, i2, gyb.e7);
                        s82Var.c(new b00(this, s82Var, b5));
                        s82Var.setShowNextButton(true);
                        EditTextBoldCursor textView = s82Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new cg(this, s82Var, b5));
                        textView.setOnKeyListener(new y6(s82Var, b5));
                        yl5Var = s82Var;
                        break;
                    case 6:
                        yl5Var = new evb(context, cybVar6);
                        break;
                    case 7:
                        r82 r82Var = new r82(this, context, v82Var.U ? 1 : 0);
                        r82Var.e();
                        if (!z) {
                            r82Var.setTextRight(98);
                            r82Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: o82
                                public final /* synthetic */ t82 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    byte b8 = b6;
                                    t82 t82Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((v82) t82Var.e).t0(-2);
                                            break;
                                        case 1:
                                            ((v82) t82Var.e).t0(-3);
                                            break;
                                        default:
                                            ((v82) t82Var.e).m0(view3, (wq8) view3.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        r82Var.setIconsColor(gyb.i7);
                        r82Var.c(new b00(this, r82Var, b6));
                        yl5Var = r82Var;
                        break;
                    case 8:
                        View n82Var = new n82(context, false ? 1 : 0);
                        n82Var.setTag(-33024);
                        yl5Var = n82Var;
                        break;
                    case 9:
                        View wbVar = new wb(b2, context, this);
                        wbVar.setTag(-33024);
                        yl5Var = wbVar;
                        break;
                    case 10:
                        uq8 uq8Var = new uq8(context, cybVar6);
                        uq8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        yl5Var = uq8Var;
                        break;
                }
                return g37.h(yl5Var, yl5Var, -1, -2);
            case 1:
                Context context2 = (Context) obj2;
                if (i == 0) {
                    evb evbVar2 = new evb(context2);
                    evbVar2.d(gyb.a6, gyb.I6, gyb.J6, gyb.K6, gyb.L6);
                    evbVar2.setTypeface(bm.o());
                    evbVar2.setHeight(56);
                    view = evbVar2;
                } else if (i == 1) {
                    view = new cma(context2, (ss9) null);
                } else if (i == 2) {
                    view = new yl5(context2);
                } else if (i != 3) {
                    view = i != 4 ? new qvb(context2) : new fx7(context2);
                } else {
                    swa swaVar = new swa(context2, null);
                    swaVar.setCallback(new ow2(this, (byte) 13));
                    view = swaVar;
                }
                return g37.h(view, view, -1, -2);
            case 2:
                Context context3 = (Context) obj2;
                View avbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new avb(context3) : new fx7(context3) : new qvb(context3) : new evb(context3) : new yl5(context3, 22) : new ywb(context3) : new cma(context3, (ss9) null);
                return g37.h(avbVar, avbVar, -1, -2);
            case 3:
                return new qf9(new ek4((gk4) obj, (Context) obj2));
            case 4:
                py0 py0Var = new py0(0, null, (Activity) obj2);
                py0Var.setBackground(null);
                py0Var.setLayoutParams(new tg9(-1, -2));
                return new qf9(py0Var);
            case 5:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = ft8.F(ft8.G(3)[i]);
                if (F == 1) {
                    frameLayout = new yl5(launchActivity);
                } else if (F != 2) {
                    frameLayout = new md(launchActivity, null);
                } else {
                    ip4 ip4Var = new ip4(launchActivity);
                    ip4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    ip4Var.h = textPaint;
                    textPaint.setTextSize(bm.M(16.0f));
                    v7a v7aVar = new v7a(launchActivity);
                    ip4Var.a = v7aVar;
                    v7aVar.setReportChanges(true);
                    v7aVar.setDelegate(new yl4(ip4Var, b6));
                    v7aVar.setImportantForAccessibility(2);
                    ip4Var.addView(v7aVar, l3f.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout = ip4Var;
                }
                frameLayout.setLayoutParams(new tg9(-1, -2));
                return new qf9(frameLayout);
            case 6:
                Context context4 = (Context) obj2;
                if (i == 0) {
                    View yl5Var3 = new yl5(context4);
                    izb.h(gyb.X5, null, yl5Var3);
                    view2 = yl5Var3;
                } else if (i == 1) {
                    lvb lvbVar = new lvb(context4);
                    lvbVar.setMultilineDetail(true);
                    izb.h(gyb.X5, null, lvbVar);
                    view2 = lvbVar;
                } else if (i == 2) {
                    view2 = new cma(context4, (ss9) null);
                } else if (i != 3) {
                    view2 = new qvb(context4);
                } else {
                    View ywbVar = new ywb(context4);
                    izb.h(gyb.X5, null, ywbVar);
                    view2 = ywbVar;
                }
                return g37.h(view2, view2, -1, -2);
            case 7:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context5 = (Context) obj2;
                if (i == 0) {
                    cybVar = ((e) notificationsSettingsActivity).resourceProvider;
                    yl5Var2 = new yl5(context5, cybVar);
                } else if (i == 1) {
                    cybVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    yl5Var2 = new evb(context5, cybVar2);
                } else if (i == 2) {
                    yl5Var2 = new lvb(context5);
                } else if (i == 3) {
                    cybVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    yl5Var2 = new fx7((Context) obj2, 21, 64, true, cybVar3);
                } else if (i == 4) {
                    yl5Var2 = new cma(context5, (ss9) null);
                } else if (i != 5) {
                    cybVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    yl5Var2 = new qvb(context5, cybVar5);
                } else {
                    cybVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    yl5Var2 = new ywb(0, cybVar4, context5);
                }
                return new qf9(yl5Var2);
            case 8:
                Context context6 = (Context) obj2;
                if (i == 0) {
                    evbVar = new evb(context6);
                } else if (i == 1) {
                    evbVar = new ywb(context6);
                } else if (i == 3) {
                    evbVar = new yl5(context6);
                } else if (i != 4) {
                    evbVar = new qvb(context6);
                } else {
                    evbVar = new j78(context6);
                    evbVar.setTag(-33024);
                }
                return new qf9(evbVar);
            case 9:
                Context context7 = (Context) obj2;
                fi8 fi8Var = new fi8(context7);
                fi8Var.e = new Paint();
                fi8Var.b = new lu6[4];
                fi8Var.a = new di8[4];
                for (int i3 = 0; i3 < 4; i3++) {
                    fi8Var.a[i3] = new di8(fi8Var, context7);
                    fi8Var.addView(fi8Var.a[i3]);
                    fi8Var.a[i3].setVisibility(4);
                    fi8Var.a[i3].setTag(Integer.valueOf(i3));
                    fi8Var.a[i3].setOnClickListener(new gc7(fi8Var, (byte) 18));
                }
                fi8Var.setDelegate(new a88(this, b4));
                return new qf9(fi8Var);
            case 10:
                Context context8 = (Context) obj2;
                if (i == 0) {
                    cyb cybVar7 = ((uh8) obj).J0;
                    fh8 fh8Var = new fh8(context8);
                    fh8Var.e = new jd7(fh8Var, r10);
                    TextView textView2 = new TextView(context8);
                    fh8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    fh8Var.addView(textView2, l3f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context8);
                    fh8Var.b = textView3;
                    izb.X(textView3, gyb.ig, cybVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    fh8Var.addView(textView3, l3f.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    hh8 hh8Var = new hh8(context8);
                    Paint paint = new Paint();
                    hh8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    hh8Var.b = paint2;
                    hh8Var.c = bm.M(16.0f);
                    hh8Var.d = 0;
                    hh8Var.e = 0.0f;
                    hh8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    fh8Var.c = hh8Var;
                    fh8Var.addView(hh8Var, l3f.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    fh8Var.setSeekBarDelegate(new a88(this, b3));
                    eh8Var = fh8Var;
                } else {
                    eh8 eh8Var2 = new eh8(context8);
                    eh8Var2.setOnClickListener(new gc7(this, (byte) 16));
                    eh8Var = eh8Var2;
                }
                return new qf9(eh8Var);
            case 11:
                ci8 ci8Var = (ci8) obj;
                boolean z3 = ci8Var.s0;
                Context context9 = (Context) obj2;
                if (i == 0) {
                    wg8 wg8Var = new wg8(context9, null);
                    wg8Var.setDelegate(new zh8(this));
                    wg8Var.getCheckFrame().setVisibility(ci8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = wg8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout3 = new FrameLayout(context9);
                    frameLayout3.setLayoutParams(new tg9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context9, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout3.addView(radialProgressView, l3f.c(-1.0f, -1));
                    viewGroup2 = frameLayout3;
                } else if (i == 2) {
                    viewGroup2 = new loa(1, null, context9);
                } else if (i != 3) {
                    hs3 hs3Var = new hs3(context9, null);
                    hs3Var.setForceDarkTheme(z3);
                    viewGroup2 = hs3Var;
                } else {
                    avb avbVar2 = new avb(23, context9, true);
                    avbVar2.setLayoutParams(new tg9(-1, -2));
                    viewGroup2 = avbVar2;
                    if (z3) {
                        izb.W(avbVar2.a, ci8Var.w0, null);
                        izb.s(avbVar2.e, gyb.ah, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = avbVar2;
                    }
                }
                return new qf9(viewGroup2);
            case 12:
                Context context10 = (Context) obj2;
                hi8 hi8Var = new hi8(context10);
                hi8Var.setWillNotDraw(false);
                mf0 mf0Var = new mf0(context10);
                hi8Var.a = mf0Var;
                mf0Var.setRoundRadius(bm.M(4.0f));
                hi8Var.addView(mf0Var, l3f.c(-1.0f, -1));
                FrameLayout frameLayout4 = new FrameLayout(context10);
                hi8Var.b = frameLayout4;
                hi8Var.addView(frameLayout4, l3f.e(42, 42, 53));
                gi8 gi8Var = new gi8(context10);
                hi8Var.e = gi8Var;
                gi8Var.setWillNotDraw(false);
                gi8Var.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
                hi8Var.addView(gi8Var, l3f.e(-1, 16, 83));
                gi8Var.addView(jo4.k(context10, R.drawable.ic_video), l3f.e(-2, -2, 19));
                TextView textView4 = new TextView(context10);
                hi8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                gi8Var.addView(textView4, l3f.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                yi2 yi2Var2 = new yi2(24, null, context10);
                hi8Var.c = yi2Var2;
                yi2Var2.setDrawBackgroundAsArc(11);
                yi2Var2.b(gyb.Q9, gyb.R9, gyb.P9);
                hi8Var.addView(yi2Var2, l3f.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                yi2Var2.setVisibility(0);
                hi8Var.setFocusable(true);
                frameLayout4.setOnClickListener(new gc7(this, (byte) 20));
                return new qf9(hi8Var);
            case 13:
                Context context11 = (Context) obj2;
                if (i == 0) {
                    cmaVar = new cma(context11, (ss9) null);
                } else if (i == 1) {
                    cmaVar = new ywb(context11);
                    izb.h(gyb.X5, null, cmaVar);
                } else if (i == 2) {
                    cmaVar = new yl5(context11);
                    izb.h(gyb.X5, null, cmaVar);
                } else if (i == 3) {
                    cmaVar = new evb(context11);
                    izb.h(gyb.X5, null, cmaVar);
                } else if (i == 4) {
                    cmaVar = new qvb(context11);
                } else if (i != 6) {
                    cmaVar = new p69((ProxyListActivity) obj, context11);
                    izb.h(gyb.X5, null, cmaVar);
                } else {
                    cmaVar = new swa(context11, null);
                    izb.h(gyb.X5, null, cmaVar);
                }
                return g37.h(cmaVar, cmaVar, -1, -2);
            case 14:
                Context context12 = (Context) obj2;
                qta qtaVar = (qta) obj;
                if (i != 0) {
                    FrameLayout m09Var = new m09(context12, r10);
                    m09Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context12);
                    qtaVar.k1 = textView5;
                    izb.X(textView5, gyb.D5, qtaVar.H0);
                    qtaVar.k1.setTextSize(1, 14.0f);
                    qtaVar.k1.setGravity(17);
                    qtaVar.k1.setPadding(0, 0, 0, bm.M(8.0f));
                    m09Var.addView(qtaVar.k1, l3f.c(40.0f, -1));
                    frameLayout2 = m09Var;
                } else {
                    frameLayout2 = new nta(54, qtaVar.H0, context12, false);
                }
                return new qf9(frameLayout2);
            case 15:
                return new qf9(new gpb((hpb) obj, ((hpb) obj2).getContext()));
            case 16:
                Context context13 = (Context) obj2;
                View ki3Var = i == 0 ? new ki3(context13, false) : new ph6(context13);
                ki3Var.setLayoutParams(new tg9(-1, -2));
                return new qf9(ki3Var);
            default:
                return new qf9(new etc((gtc) obj, (Context) obj2));
        }
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                v82 v82Var = (v82) obj;
                fq8 fq8Var = v82Var.z1;
                boolean z = v82Var.J;
                int i2 = hh9Var.f;
                View view = hh9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                wq8 wq8Var = (wq8) view;
                                wq8Var.setTag(1);
                                CharSequence charSequence = v82Var.e0;
                                wq8Var.o(charSequence != null ? charSequence : "", ki6.M0(2131754467, null), false);
                                wq8Var.setTag(null);
                                if (!z) {
                                    wq8Var.e.a(fq8Var.b(-3), false);
                                }
                                v82Var.x0(hh9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = hh9Var.b();
                            wq8 wq8Var2 = (wq8) view;
                            wq8Var2.setTag(1);
                            wq8Var2.a.a(v82Var.n0, false);
                            int i3 = b2 - v82Var.F0;
                            wq8Var2.o(v82Var.W[i3], ki6.M0(z ? 2131743611 : 2131747416, null), true);
                            wq8Var2.setTag(null);
                            if (v82Var.w0 == b2) {
                                EditTextBoldCursor textView = wq8Var2.getTextView();
                                textView.requestFocus();
                                v82Var.d.w(textView);
                                v82Var.w0 = -1;
                            }
                            if (!z) {
                                wq8Var2.e.a(fq8Var.b(i3), false);
                            }
                            v82Var.x0(b2, view);
                            break;
                        }
                    } else {
                        wq8 wq8Var3 = (wq8) view;
                        wq8Var3.setTag(1);
                        CharSequence charSequence2 = v82Var.d0;
                        wq8Var3.o(charSequence2 != null ? charSequence2 : "", ki6.M0(2131746091, null), false);
                        wq8Var3.setTag(null);
                        wq8Var3.e.a(fq8Var.b(-2), false);
                        v82Var.x0(hh9Var.b(), view);
                        break;
                    }
                } else {
                    wq8 wq8Var4 = (wq8) view;
                    wq8Var4.setTag(1);
                    CharSequence charSequence3 = v82Var.c0;
                    wq8Var4.o(charSequence3 != null ? charSequence3 : "", ki6.M0(z ? 2131743609 : 2131746090, null), true);
                    wq8Var4.setTag(null);
                    v82Var.x0(hh9Var.b(), view);
                    break;
                }
                break;
            case 2:
                if (hh9Var.f == 3) {
                    evb evbVar = (evb) hh9Var.a;
                    int b3 = hh9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = joa.a;
                                            evbVar.setChecked(bf6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = joa.a;
                                        evbVar.setChecked(bf6.e(2048));
                                        break;
                                    }
                                } else {
                                    evbVar.setChecked(joa.y0);
                                    break;
                                }
                            } else {
                                evbVar.setChecked(joa.x0);
                                break;
                            }
                        } else {
                            evbVar.setChecked(joa.w0);
                            break;
                        }
                    } else {
                        evbVar.setChecked(joa.z0);
                        break;
                    }
                }
                break;
            case 13:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (hh9Var.f == 3) {
                    evb evbVar2 = (evb) hh9Var.a;
                    int b4 = hh9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            evbVar2.setChecked(joa.W0);
                            break;
                        }
                    } else {
                        evbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // lg9
    public final void z(hh9 hh9Var) {
        switch (this.c) {
            case 0:
                v82 v82Var = (v82) this.e;
                int i = hh9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((wq8) hh9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (v82Var.U) {
                            m82 m82Var = v82Var.O;
                            if (m82Var != null) {
                                m82Var.f();
                            }
                            v82Var.o0(true);
                        }
                        v82Var.s1 = null;
                        textView.clearFocus();
                        v82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public t82(jp4 jp4Var, LaunchActivity launchActivity) {
        this.c = (byte) 5;
        this.e = jp4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ t82(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public t82(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 13;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
