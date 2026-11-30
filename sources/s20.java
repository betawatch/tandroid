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
import org.telegram.messenger.MediaController;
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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s20 extends qa9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public s20(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        vf3 vf3Var = new vf3();
        vf3Var.a = xd6.M0(2131743816, null);
        vf3Var.b = xd6.M0(2131743808, null);
        vf3Var.c = (byte) 0;
        vf3Var.d = (byte) 0;
        vf3Var.e = true;
        vf3Var.f = false;
        vf3Var.g = (byte) 0;
        vf3Var.h = currentTimeMillis;
        vf3Var.i = false;
        vf3Var.j = false;
        vf3Var.k = 2;
        arrayList.add(vf3Var);
        vf3 vf3Var2 = new vf3();
        vf3Var2.a = xd6.M0(2131743815, null);
        vf3Var2.b = xd6.M0(2131743807, null);
        vf3Var2.c = (byte) 1;
        vf3Var2.d = (byte) 2;
        vf3Var2.e = false;
        vf3Var2.f = false;
        vf3Var2.g = (byte) 0;
        vf3Var2.h = currentTimeMillis - 3600;
        vf3Var2.i = false;
        vf3Var2.j = false;
        vf3Var2.k = -1;
        arrayList.add(vf3Var2);
        vf3 vf3Var3 = new vf3();
        vf3Var3.a = xd6.M0(2131743814, null);
        vf3Var3.b = xd6.M0(2131743806, null);
        vf3Var3.c = (byte) 2;
        vf3Var3.d = (byte) 3;
        vf3Var3.e = false;
        vf3Var3.f = true;
        vf3Var3.g = (byte) 0;
        vf3Var3.h = currentTimeMillis - 7200;
        vf3Var3.i = false;
        vf3Var3.j = true;
        vf3Var3.k = -1;
        arrayList.add(vf3Var3);
        vf3 vf3Var4 = new vf3();
        vf3Var4.a = xd6.M0(2131743813, null);
        vf3Var4.b = xd6.M0(2131743805, null);
        vf3Var4.c = (byte) 3;
        vf3Var4.d = (byte) 0;
        vf3Var4.e = false;
        vf3Var4.f = false;
        vf3Var4.g = (byte) 2;
        vf3Var4.h = currentTimeMillis - 10800;
        vf3Var4.i = false;
        vf3Var4.j = false;
        vf3Var4.k = -1;
        arrayList.add(vf3Var4);
        vf3 vf3Var5 = new vf3();
        vf3Var5.a = xd6.M0(2131743812, null);
        vf3Var5.b = xd6.M0(2131743804, null);
        vf3Var5.c = (byte) 4;
        vf3Var5.d = (byte) 0;
        vf3Var5.e = false;
        vf3Var5.f = false;
        vf3Var5.g = (byte) 1;
        vf3Var5.h = currentTimeMillis - 14400;
        vf3Var5.i = false;
        vf3Var5.j = false;
        vf3Var5.k = 2;
        arrayList.add(vf3Var5);
        vf3 vf3Var6 = new vf3();
        vf3Var6.a = xd6.M0(2131743811, null);
        vf3Var6.b = xd6.M0(2131743803, null);
        vf3Var6.c = (byte) 5;
        vf3Var6.d = (byte) 0;
        vf3Var6.e = false;
        vf3Var6.f = false;
        vf3Var6.g = (byte) 0;
        vf3Var6.h = currentTimeMillis - 18000;
        vf3Var6.i = false;
        vf3Var6.j = false;
        vf3Var6.k = -1;
        arrayList.add(vf3Var6);
        vf3 vf3Var7 = new vf3();
        vf3Var7.a = xd6.M0(2131743810, null);
        vf3Var7.b = xd6.M0(2131743802, null);
        vf3Var7.c = (byte) 6;
        vf3Var7.d = (byte) 0;
        vf3Var7.e = false;
        vf3Var7.f = false;
        vf3Var7.g = (byte) 0;
        vf3Var7.h = currentTimeMillis - 21600;
        vf3Var7.i = true;
        vf3Var7.j = false;
        vf3Var7.k = -1;
        arrayList.add(vf3Var7);
        vf3 vf3Var8 = new vf3();
        vf3Var8.a = xd6.M0(2131743809, null);
        vf3Var8.b = xd6.M0(2131743801, null);
        vf3Var8.c = (byte) 0;
        vf3Var8.d = (byte) 0;
        vf3Var8.e = false;
        vf3Var8.f = false;
        vf3Var8.g = (byte) 0;
        vf3Var8.h = currentTimeMillis - 25200;
        vf3Var8.i = true;
        vf3Var8.j = false;
        vf3Var8.k = -1;
        arrayList.add(vf3Var8);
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
    private final void G(ub9 ub9Var, int i) {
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
        int i31 = ub9Var.f;
        if (i31 == 0) {
            oh5 oh5Var = (oh5) ub9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                oh5Var.setText(xd6.M0(2131747628, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                oh5Var.setText(xd6.M0(2131748965, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                oh5Var.setText(xd6.M0(2131750842, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                oh5Var.setText(xd6.M0(2131747610, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                oh5Var.setText(xd6.M0(2131745837, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                oh5Var.setText(xd6.M0(2131742923, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                oh5Var.setText(xd6.M0(2131753718, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    oh5Var.setText(xd6.M0(2131745056, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            tob tobVar = (tob) ub9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = ef7.s1(i2).X3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                tobVar.f(xd6.M0(2131748961, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                tobVar.f(xd6.M0(2131748960, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                tobVar.f(xd6.M0(2131748962, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                tobVar.g(xd6.M0(2131748964, null), xd6.M0(2131748963, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                tobVar.f(xd6.M0(2131751747, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                tobVar.f(xd6.M0(2131746947, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                tobVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                tobVar.g(xd6.M0(2131747595, "NotificationsService"), xd6.M0(2131747592, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().l4.H3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                tobVar.g(xd6.M0(2131747594, "NotificationsServiceConnection"), xd6.M0(2131747593, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().l4.I3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                tobVar.f(xd6.M0(2131753716, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                tobVar.f(xd6.M0(2131753717, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                tobVar.f(xd6.M0(2131753715, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                tobVar.f(xd6.M0(2131748959, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                tobVar.f(xd6.M0(2131743261, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                tobVar.f(xd6.M0(2131754287, "AllAccounts"), ef7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            apb apbVar = (apb) ub9Var.a;
            apbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                apbVar.a(xd6.M0(2131745831, "ResetAllNotifications"), xd6.M0(2131743533, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    fpb fpbVar = (fpb) ub9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        fpbVar.setText(xd6.M0(2131745055, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            oqb oqbVar = (oqb) ub9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = ef7.s1(i30).X3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", xd6.M0(2131751556, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = xd6.M0(2131747874, "NoSound");
                }
                oqbVar.c(xd6.M0(2131742885, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    oqbVar.c(xd6.M0(2131745994, "RepeatNotifications"), i32 == 0 ? xd6.M0(2131745993, "RepeatNotificationsNever") : i32 < 60 ? xd6.G(i32, "Minutes", new Object[0]) : xd6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                oqbVar.c(xd6.M0(2131743261, "Vibrate"), xd6.M0(2131743260, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                oqbVar.c(xd6.M0(2131743261, "Vibrate"), xd6.M0(2131745086, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                oqbVar.c(xd6.M0(2131743261, "Vibrate"), xd6.M0(2131743259, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                oqbVar.c(xd6.M0(2131743261, "Vibrate"), xd6.M0(2131748469, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                oqbVar.c(xd6.M0(2131743261, "Vibrate"), xd6.M0(2131747540, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        wr7 wr7Var = (wr7) ub9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = ef7.s1(i15).X3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = xd6.M0(2131747597, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = xd6.M0(2131747651, null);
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
                        M0 = xd6.M0(2131747655, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = xd6.M0(2131747640, null);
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
                            sb.append(xd6.M0(2131747611, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(xd6.M0(2131747613, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = xd6.e1(i21);
                            sb.append(xd6.a0("NotificationsOffUntil", null, 2131747612, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(xd6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(xd6.M0(2131743906, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(xd6.M0(2131747613, "NotificationsOff"));
                        } else {
                            sb.append(xd6.M0(2131747611, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(xd6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(xd6.M0(2131747613, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(xd6.M0(2131747654, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(xd6.M0(2131747653, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                wr7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = xd6.M0(2131747626, null);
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
        wr7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(ub9 ub9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = ub9Var.f;
        View view = ub9Var.a;
        boolean z = true;
        if (i9 == 0) {
            tob tobVar = (tob) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                tobVar.f(xd6.M0(2131743520, null), qia.C, false);
                return;
            }
            if (i == passcodeActivity.O) {
                tobVar.f(xd6.M0(2131745561, null), qia.z, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = xd6.M0(2131742808, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    tobVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = xd6.M0(2131742809, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            tobVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            oqb oqbVar = (oqb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                oqbVar.b(xd6.M0(2131752517, null), true);
                if (qia.r.isEmpty()) {
                    int i10 = xrb.E6;
                    oqbVar.setTag(Integer.valueOf(i10));
                    vsb.X(oqbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = xrb.G6;
                    oqbVar.setTag(Integer.valueOf(i11));
                    vsb.X(oqbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = qia.x;
                oqbVar.c(xd6.M0(2131753785, null), i12 == 0 ? xd6.a0("AutoLockDisabled", null, 2131753784, new Object[0]) : i12 < 3600 ? xd6.a0("AutoLockInTime", null, 2131753783, xd6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? xd6.a0("AutoLockInTime", null, 2131753783, xd6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : xd6.a0("AutoLockInTime", null, 2131753783, xd6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = xrb.G6;
                oqbVar.setTag(Integer.valueOf(i13));
                vsb.X(oqbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                oqbVar.b(xd6.M0(2131751390, null), false);
                int i14 = xrb.q7;
                oqbVar.setTag(Integer.valueOf(i14));
                vsb.X(oqbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    x18 x18Var = (x18) view;
                    x18Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    x18Var.a.d();
                    return;
                }
                return;
            }
            oh5 oh5Var = (oh5) view;
            oh5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                oh5Var.setText(xd6.M0(2131745563, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    oh5Var.setText(xd6.M0(2131742721, null));
                    return;
                }
                return;
            }
        }
        fpb fpbVar = (fpb) view;
        if (i == passcodeActivity.H) {
            fpbVar.setText(xd6.M0(2131747374, null));
            fpbVar.setBackground(null);
            fpbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            fpbVar.setText(xd6.M0(2131753782, null));
            fpbVar.getTextView().setGravity(xd6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            fpbVar.setText(xd6.M0(2131742720, null));
            fpbVar.getTextView().setGravity(xd6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            fpbVar.setText(xd6.M0(2131745562, null));
            fpbVar.getTextView().setGravity(xd6.a0 ? 5 : 3);
        }
    }

    private final void I(ub9 ub9Var, int i) {
        hc8 hc8Var = (hc8) this.e;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                qb8 qb8Var = (qb8) view;
                qb8Var.setTag(Integer.valueOf(i));
                if (i == hc8Var.E) {
                    qb8Var.a(hc8Var.O, xd6.M0(2131743759, null));
                    return;
                } else {
                    if (i == hc8Var.F) {
                        qb8Var.a(hc8Var.P, xd6.M0(2131743760, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        tb8 tb8Var = (tb8) view;
        tb8Var.setTag(Integer.valueOf(i));
        if (i == hc8Var.b) {
            tb8Var.a(xd6.M0(2131751083, null), 0, hc8Var.H);
            return;
        }
        if (i == hc8Var.r) {
            tb8Var.a(xd6.M0(2131749048, null), -100, hc8Var.Q);
            return;
        }
        if (i == hc8Var.d) {
            tb8Var.a(xd6.M0(2131751726, null), -100, hc8Var.J);
            return;
        }
        if (i == hc8Var.c) {
            tb8Var.a(xd6.M0(2131750814, null), -100, hc8Var.I);
            return;
        }
        if (i == hc8Var.f) {
            tb8Var.a(xd6.M0(2131742499, null), -100, hc8Var.K);
            return;
        }
        if (i == hc8Var.e) {
            tb8Var.a(xd6.M0(2131745667, null), -100, hc8Var.L);
            return;
        }
        if (i == hc8Var.w) {
            tb8Var.a(xd6.M0(2131743168, null), 0, hc8Var.S);
            return;
        }
        if (i == hc8Var.s) {
            tb8Var.a(xd6.M0(2131745185, null), -100, hc8Var.R);
            return;
        }
        if (i == hc8Var.x) {
            tb8Var.a(xd6.M0(2131749287, null), 0, hc8Var.T);
            return;
        }
        if (i == hc8Var.y) {
            tb8Var.a(xd6.M0(2131745087, null), 0, hc8Var.V);
        } else if (i == hc8Var.h) {
            tb8Var.a(xd6.M0(2131750803, null), 0, hc8Var.M);
        } else if (i == hc8Var.n) {
            tb8Var.a(xd6.M0(2131745013, null), 0, hc8Var.N);
        }
    }

    private final void J(ub9 ub9Var, int i) {
        boolean Q0;
        qc8 qc8Var = (qc8) this.e;
        kq6 kq6Var = qc8Var.K;
        ArrayList arrayList = qc8Var.n;
        ArrayList arrayList2 = qc8Var.c;
        HashMap hashMap = qc8Var.b;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            ib8 ib8Var = (ib8) view;
            ib8Var.setItemSize(qc8Var.S);
            de0 imageView = ib8Var.getImageView();
            ib8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (kq6Var != null) {
                uq6 uq6Var = (uq6) kq6Var.e.get(i);
                ib8Var.d(uq6Var, arrayList2.size() > 1, true, false, false);
                int i3 = uq6Var.C;
                ib8Var.b(qc8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(uq6Var.I);
            } else {
                yq6 yq6Var = (yq6) qc8Var.f.get(i);
                ib8Var.e(yq6Var);
                ib8Var.getVideoInfoContainer().setVisibility(4);
                ib8Var.b(qc8Var.e ? arrayList2.indexOf(yq6Var.B) : -1, hashMap.containsKey(yq6Var.B), false);
                Q0 = PhotoViewer.Q0(yq6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            ib8Var.getCheckBox().setVisibility((qc8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = qc8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            uq6 uq6Var2 = (uq6) kq6Var.e.get(i);
            sia siaVar = (sia) view;
            siaVar.setPhotoEntry(uq6Var2);
            siaVar.b(hashMap.containsKey(Integer.valueOf(uq6Var2.C)), false);
            siaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            pob pobVar = (pob) view;
            if (i < arrayList.size()) {
                pobVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                pobVar.o(R.drawable.msg_clear_recent, xd6.M0(2131752024, null), false);
            }
        }
    }

    private final void K(ub9 ub9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        vc8 vc8Var = (vc8) ub9Var.a;
        int M = hl.M(85.0f);
        int M2 = i != 0 ? hl.M(6.0f) : 0;
        vc8Var.f = M;
        yg2 yg2Var = vc8Var.c;
        de0 de0Var = vc8Var.a;
        uc8 uc8Var = vc8Var.e;
        vc8Var.h = M2;
        ((FrameLayout.LayoutParams) vc8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) de0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) uc8Var.getLayoutParams()).rightMargin = M2;
        de0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof uq6)) {
            if (obj instanceof yq6) {
                yq6 yq6Var = (yq6) obj;
                vc8Var.setTag(yq6Var);
                vc8Var.setImage(yq6Var);
                uc8Var.setVisibility(4);
                yg2Var.a.f(-1, true, false);
                yg2Var.setVisibility(0);
                return;
            }
            return;
        }
        uq6 uq6Var = (uq6) obj;
        int i2 = uq6Var.C;
        vc8Var.setTag(uq6Var);
        uc8Var.setVisibility(4);
        String str = uq6Var.c;
        if (str != null) {
            de0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (uq6Var.I != null) {
            de0Var.s(uq6Var.J, uq6Var.K, true);
            if (!uq6Var.b || uq6Var.d()) {
                StringBuilder l = jl9.l(i2, "thumb://", ":");
                l.append(uq6Var.I);
                de0Var.p(l.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                uc8Var.setVisibility(0);
                vc8Var.d.setText(hl.h0(uq6Var.E, false, false));
                de0Var.p("vthumb://" + i2 + ":" + uq6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            de0Var.setImageResource(R.drawable.nophotos);
        }
        yg2Var.a.f(-1, true, false);
        yg2Var.setVisibility(0);
    }

    private final void L(ub9 ub9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = ub9Var.f;
        View view = ub9Var.a;
        switch (i4) {
            case 1:
                oqb oqbVar = (oqb) view;
                vsb.X(oqbVar.getTextView(), xrb.G6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    oqbVar.b(xd6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    vsb.X(oqbVar.getTextView(), xrb.p7, null);
                    oqbVar.b(xd6.M0(2131751537, null), false);
                    break;
                }
                break;
            case 2:
                oh5 oh5Var = (oh5) view;
                if (i == proxyListActivity.h) {
                    oh5Var.setText(xd6.M0(2131746324, null));
                    break;
                }
                break;
            case 3:
                tob tobVar = (tob) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    tobVar.f(xd6.M0(2131743430, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    tobVar.f(xd6.M0(2131743432, null), qia.W0, true);
                    break;
                }
                break;
            case 4:
                fpb fpbVar = (fpb) view;
                if (i == proxyListActivity.y) {
                    fpbVar.setText(xd6.M0(2131746322, null));
                    break;
                }
                break;
            case 5:
                w09 w09Var = (w09) view;
                pia piaVar = (pia) arrayList2.get(i - proxyListActivity.n);
                w09Var.setProxy(piaVar);
                w09Var.setChecked(qia.x1 == piaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                w09Var.h = contains;
                w09Var.f.a(contains, false);
                w09Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    uqa uqaVar = (uqa) view;
                    ArrayList arrayList3 = new ArrayList(x09.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = xd6.a0(null, null, 2131746321, arrayList3.get(i5));
                    }
                    uqaVar.setCallback(new vd8((byte) 10));
                    uqaVar.b(qia.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(ub9 ub9Var, int i) {
        TextView textView;
        wna wnaVar = (wna) this.e;
        int i2 = ub9Var.f;
        if (i2 == 0) {
            ((tna) ub9Var.a).setDialog(wna.E0(i - 1));
        } else {
            if (i2 != 1 || (textView = wnaVar.o1) == null) {
                return;
            }
            textView.setText(xd6.a0("SharingLiveLocationTitle", null, 2131745112, xd6.G(rf6.g(), "Chats", new Object[0])));
        }
    }

    private final void N(ub9 ub9Var, int i) {
        wib wibVar = (wib) ub9Var.a;
        xib xibVar = (xib) this.d;
        ArrayList arrayList = xibVar.x;
        String str = arrayList == null ? null : ((mu6) arrayList.get(i)).a;
        int direction = xibVar.getDirection();
        int i2 = wib.h;
        wibVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            wibVar.setImageDrawable(bw3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = wibVar.b;
                if (!(drawable instanceof wl) || ((wl) drawable).h() != parseLong) {
                    wibVar.setImageDrawable(wl.m(wec.t0, parseLong, null, wibVar.f.d()));
                }
            } catch (Exception unused) {
                wibVar.setImageDrawable(null);
            }
        }
        if (wibVar.d != direction) {
            wibVar.d = direction;
            wibVar.requestLayout();
        }
    }

    private final void O(ub9 ub9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (ub9Var.f == 0) {
            ag3 ag3Var = (ag3) ub9Var.a;
            ag3Var.t2 = i != arrayList.size() - 1;
            ag3Var.setDialog((vf3) arrayList.get(i));
        }
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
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
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                int b2 = ub9Var.b();
                if (b2 != 1) {
                    i = ((e) ((bt9) obj)).currentAccount;
                    if (!MediaController.v0(i) || b2 != 2) {
                    }
                }
                break;
            case 1:
                int b3 = ub9Var.b();
                h72 h72Var = (h72) obj;
                if (b3 == h72Var.v0 || b3 == h72Var.H0 || b3 == h72Var.C0 || b3 == h72Var.G0 || b3 == h72Var.D0 || b3 == h72Var.I0 || b3 == h72Var.E0 || b3 == h72Var.F0 || b3 == h72Var.J0 || b3 == h72Var.K0 || b3 == h72Var.O0.b || b3 == h72Var.N0.b || b3 == h72Var.M0) {
                    break;
                }
                break;
            case 2:
                int b4 = ub9Var.b();
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj;
                i2 = dataAutoDownloadActivity.photosRow;
                if (b4 != i2) {
                    i3 = dataAutoDownloadActivity.videosRow;
                    if (b4 != i3) {
                        i4 = dataAutoDownloadActivity.filesRow;
                        if (b4 != i4) {
                            i5 = dataAutoDownloadActivity.storiesRow;
                            if (b4 != i5) {
                            }
                        }
                    }
                }
                break;
            case 3:
                int b5 = ub9Var.b();
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                if (b5 != dataSettingsActivity.e && b5 != dataSettingsActivity.f && b5 != dataSettingsActivity.h && b5 != dataSettingsActivity.s) {
                    i6 = dataSettingsActivity.useLessDataForCallsRow;
                    if (b5 != i6 && b5 != dataSettingsActivity.w) {
                        i7 = dataSettingsActivity.proxyRow;
                        if (b5 != i7) {
                            i8 = dataSettingsActivity.clearDraftsRow;
                            if (b5 != i8 && b5 != dataSettingsActivity.F && b5 != dataSettingsActivity.E && b5 != dataSettingsActivity.G && b5 != dataSettingsActivity.H && b5 != dataSettingsActivity.L && b5 != dataSettingsActivity.K && b5 != dataSettingsActivity.n) {
                                i9 = dataSettingsActivity.saveToGalleryGroupsRow;
                                if (b5 != i9) {
                                    i10 = dataSettingsActivity.saveToGalleryPeerRow;
                                    if (b5 != i10) {
                                        i11 = dataSettingsActivity.saveToGalleryChannelsRow;
                                        if (b5 != i11) {
                                            i12 = dataSettingsActivity.resetDownloadRow;
                                            if (b5 != i12) {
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
                if (tn8.G(3)[ub9Var.f] == 1) {
                    break;
                }
                break;
            case 7:
                int b6 = ub9Var.b();
                dk6 dk6Var = (dk6) obj;
                if (b6 == dk6Var.c || b6 == dk6Var.d || b6 == dk6Var.e || b6 == dk6Var.f || b6 == dk6Var.h || b6 == dk6Var.r) {
                    break;
                }
                break;
            case 8:
                int b7 = ub9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 != notificationsSettingsActivity.y && b7 != notificationsSettingsActivity.E && b7 != notificationsSettingsActivity.F && b7 != notificationsSettingsActivity.L && b7 != notificationsSettingsActivity.N && b7 != notificationsSettingsActivity.T && b7 != notificationsSettingsActivity.O && b7 != notificationsSettingsActivity.M && b7 != notificationsSettingsActivity.S && b7 != notificationsSettingsActivity.G && b7 != notificationsSettingsActivity.H && b7 != notificationsSettingsActivity.P && b7 != notificationsSettingsActivity.r && b7 != notificationsSettingsActivity.s && b7 != notificationsSettingsActivity.U && b7 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 9:
                int b8 = ub9Var.b();
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                i13 = passcodeActivity.fingerprintRow;
                if (b8 != i13) {
                    i14 = passcodeActivity.autoLockRow;
                    if (b8 != i14 && b8 != passcodeActivity.O) {
                        i15 = passcodeActivity.changePasscodeRow;
                        if (b8 != i15) {
                            i16 = passcodeActivity.disablePasscodeRow;
                            if (b8 != i16 && b8 != passcodeActivity.K && b8 != passcodeActivity.L) {
                            }
                        }
                    }
                }
                break;
            case 12:
                qc8 qc8Var = (qc8) obj;
                if (qc8Var.K == null) {
                    if (TextUtils.isEmpty(qc8Var.w)) {
                        if (ub9Var.f != 3) {
                        }
                    } else if (ub9Var.b() >= qc8Var.f.size()) {
                    }
                }
                break;
            case 14:
                int b9 = ub9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i17 = proxyListActivity.useProxyRow;
                if (b9 != i17 && b9 != proxyListActivity.w) {
                    i18 = proxyListActivity.proxyAddRow;
                    if (b9 != i18 && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 15:
                if (ub9Var.f == 0) {
                    break;
                }
                break;
            case 17:
                if (ub9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        cpa cpaVar;
        cpa cpaVar2;
        cpa cpaVar3;
        cpa cpaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        cpaVar = ((e) proxyListActivity).simpleActionBar;
        boolean y = cpaVar.y();
        if (size <= 0) {
            if (y) {
                cpaVar2 = ((e) proxyListActivity).simpleActionBar;
                cpaVar2.x();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        cpaVar3 = ((e) proxyListActivity).simpleActionBar;
        cpaVar3.H(size, y);
        if (y) {
            return;
        }
        cpaVar4 = ((e) proxyListActivity).simpleActionBar;
        cpaVar4.L();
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

    public final void P(int i) {
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        int i2 = proxyListActivity.n;
        if (i < i2 || i >= proxyListActivity.r) {
            return;
        }
        pia piaVar = (pia) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(piaVar)) {
            arrayList.remove(piaVar);
        } else {
            arrayList.add(piaVar);
        }
        h(i, 1);
        E();
    }

    @Override // xa9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return 4;
            case 1:
                return ((h72) obj).R0;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((ih4) obj).h.size();
            case 5:
                int size = ((ei4) obj).u1.size();
                return size < 10 ? size + 1 : size;
            case 6:
                return ((mm4) obj).F.size();
            case 7:
                return ((dk6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                if (((bb8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 11:
                return ((hc8) obj).G;
            case 12:
                qc8 qc8Var = (qc8) obj;
                ArrayList arrayList = qc8Var.n;
                ArrayList arrayList2 = qc8Var.f;
                kq6 kq6Var = qc8Var.K;
                if (kq6Var != null) {
                    return kq6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!qc8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(qc8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                mg8 mg8Var = photoViewer.d;
                if (mg8Var == null || mg8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return rf6.g() + 1;
            case 16:
                ArrayList arrayList3 = ((xib) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((tmc) obj).h.size();
        }
    }

    @Override // xa9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((ih4) obj).m0.get(i);
                break;
            case 11:
            case 12:
                return i;
            case 14:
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
                return ((pia) proxyListActivity.G.get(i - r2)).hashCode();
            case 16:
                if (((xib) this.d).x == null) {
                    return 0L;
                }
                return ((mu6) r2.get(i)).a.hashCode();
            case 18:
                i2 = ((qmc) ((tmc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // xa9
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
                if (i == 0) {
                    return 0;
                }
                if (i == 1) {
                    return 1;
                }
                return i == 2 ? 2 : 3;
            case 1:
                h72 h72Var = (h72) obj;
                if (i == h72Var.C0 || i == h72Var.G0 || i == h72Var.H0 || i == h72Var.D0 || i == h72Var.E0 || i == h72Var.F0 || i == h72Var.I0 || i == h72Var.N0.b || i == h72Var.O0.b) {
                    return 10;
                }
                if (i == h72Var.m0 || i == h72Var.t0 || i == h72Var.x0 || i == h72Var.p0) {
                    return 0;
                }
                if (i == h72Var.s0) {
                    return 1;
                }
                if (i == h72Var.w0 || i == h72Var.y0 || i == h72Var.r0 || i == h72Var.L0) {
                    return 2;
                }
                if (i == h72Var.v0 || i == h72Var.J0 || i == h72Var.M0) {
                    return 3;
                }
                if (i == h72Var.n0) {
                    return 4;
                }
                if (i == h72Var.o0) {
                    return 11;
                }
                if (i == h72Var.q0) {
                    return 7;
                }
                if (i == h72Var.z0 || i == h72Var.A0 || i == h72Var.K0) {
                    return 6;
                }
                if (i == h72Var.B0) {
                    return 8;
                }
                return i == 0 ? 9 : 5;
            case 2:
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
            case 3:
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
            case 4:
            case 5:
                return 0;
            case 6:
                return tn8.F(((em4) ((mm4) obj).F.get(i)).b);
            case 7:
                dk6 dk6Var = (dk6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == dk6Var.c || i == dk6Var.d || i == dk6Var.e || i == dk6Var.f || i == dk6Var.h) {
                    return 1;
                }
                if (i == dk6Var.n) {
                    return 2;
                }
                return i == dk6Var.r ? 3 : 4;
            case 8:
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
            case 9:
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
            case 10:
                return 0;
            case 11:
                hc8 hc8Var = (hc8) obj;
                return (i == hc8Var.E || i == hc8Var.F) ? 1 : 0;
            case 12:
                qc8 qc8Var = (qc8) obj;
                ArrayList arrayList = qc8Var.f;
                if (qc8Var.Z) {
                    return 2;
                }
                if (qc8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i != qc8Var.n.size() ? 3 : 4;
                    }
                    if (i >= arrayList.size()) {
                        return 1;
                    }
                }
                return 0;
            case 13:
                return 0;
            case 14:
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
            case 15:
                return i != 0 ? 0 : 1;
            case 16:
            default:
                return super.d(i);
            case 17:
                return i != ((ArrayList) obj).size() ? 0 : 1;
            case 18:
                return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0654  */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        int i2;
        boolean z;
        String G;
        int i3;
        int i4;
        int i5;
        int i6;
        String M0;
        int i7;
        int i8;
        xq3 o;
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
        String M02;
        int i23;
        int i24;
        xq3 o2;
        int i25;
        boolean z2;
        boolean z3;
        int i26;
        boolean z4;
        int i27;
        String str;
        CharSequence charSequence;
        int i28;
        int i29;
        String M03;
        int i30;
        CharSequence c;
        int i31;
        boolean a;
        CharSequence charSequence2;
        int i32;
        pob pobVar;
        int i33;
        smc smcVar;
        byte b = this.c;
        Object obj = this.d;
        char c2 = 4;
        Object obj2 = this.e;
        r8 = false;
        r8 = false;
        boolean z5 = false;
        int i34 = 0;
        int i35 = 0;
        r8 = false;
        boolean z6 = false;
        boolean z7 = true;
        switch (b) {
            case 0:
                i2 = ((e) ((bt9) obj2)).currentAccount;
                boolean v0 = MediaController.v0(i2);
                int i36 = ub9Var.f;
                View view = ub9Var.a;
                if (i36 == 0) {
                    ((oh5) view).setText(xd6.M0(2131753909, null));
                    break;
                } else if (i36 == 1) {
                    ((tob) view).f(xd6.M0(2131753903, null), v0, false);
                    break;
                } else if (i36 == 2) {
                    oqb oqbVar = (oqb) view;
                    oqbVar.setEnabled(v0);
                    oqbVar.c(xd6.M0(2131753907, null), xd6.M0(((e30) gmd.c.a()) == e30.b ? 2131753905 : 2131753906, null), false, false);
                    break;
                } else {
                    ((fpb) view).setText(xd6.M0(2131753908, null));
                    break;
                }
            case 1:
                Context context = (Context) obj;
                h72 h72Var = (h72) obj2;
                boolean z8 = h72Var.f0;
                ahc ahcVar = h72Var.N0;
                ahc ahcVar2 = h72Var.O0;
                trb trbVar = h72Var.a;
                boolean z9 = h72Var.n;
                int i37 = ub9Var.f;
                View view2 = ub9Var.a;
                if (i37 != 0) {
                    if (i37 != 6) {
                        if (i37 != 2) {
                            if (i37 != 3) {
                                if (i37 != 9) {
                                    if (i37 == 10) {
                                        il8 il8Var = (il8) view2;
                                        il8Var.setDivider(false);
                                        if (i == h72Var.C0) {
                                            il8Var.a(xd6.M0(2131746843, null), xd6.M0(2131746842, null), rn5.c, R.drawable.filled_poll_view_24, !h72Var.b0);
                                        } else {
                                            if (i == h72Var.G0) {
                                                il8Var.a(xd6.M0(2131746868, null), xd6.M0(2131746867, null), rn5.f, R.drawable.filled_poll_multiple_24, h72Var.c0);
                                            } else if (i == h72Var.E0) {
                                                il8Var.a(xd6.M0(2131746866, null), xd6.M0(2131746865, null), rn5.w, R.drawable.filled_poll_revote_24, h72Var.S);
                                            } else if (i == h72Var.D0) {
                                                il8Var.a(xd6.M0(2131746870, null), xd6.M0(2131746869, null), rn5.s, R.drawable.filled_poll_add_24, h72Var.U);
                                            } else if (i == h72Var.F0) {
                                                il8Var.a(xd6.M0(2131746841, null), xd6.M0(2131746840, null), rn5.h, R.drawable.filled_poll_shuffle_24, h72Var.T);
                                            } else if (i == h72Var.H0) {
                                                il8Var.a(xd6.M0(2131746845, null), xd6.M0(2131746844, null), rn5.n, R.drawable.filled_poll_correct_24, h72Var.d0);
                                            } else if (i == ahcVar2.b) {
                                                il8Var.a(xd6.M0(2131746856, null), xd6.M0(2131746855, null), rn5.e, R.drawable.filled_location, ahcVar2.a);
                                            } else if (i == ahcVar.b) {
                                                il8Var.a(xd6.M0(2131746848, null), xd6.M0(2131746847, null), rn5.d, R.drawable.msg_folders_groups, ahcVar.a);
                                            } else if (i == h72Var.I0) {
                                                il8Var.a(xd6.M0(2131746854, null), xd6.M0(2131746853, null), rn5.r, R.drawable.filled_poll_deadline_24, (h72Var.V == 0 && h72Var.W == 0) ? false : true);
                                                il8Var = il8Var;
                                                il8Var.setDivider((h72Var.V == 0 && h72Var.W == 0) ? false : true);
                                            }
                                            il8Var = il8Var;
                                        }
                                        if (i == h72Var.H0) {
                                            il8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == h72Var.D0) {
                                            Switch checkBox = il8Var.getCheckBox();
                                            if (!h72Var.d0 && !h72Var.b0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            il8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view2.requestLayout();
                                    break;
                                }
                            } else {
                                pob pobVar2 = (pob) view2;
                                if (i == h72Var.M0) {
                                    String M04 = xd6.M0(2131746864, null);
                                    ArrayList arrayList = h72Var.Q0;
                                    if (arrayList.isEmpty()) {
                                        G = xd6.M0(2131745531, null);
                                        z = false;
                                    } else if (arrayList.size() == 1) {
                                        z = false;
                                        G = xd6.i0(2131750473, (String) arrayList.get(0));
                                    } else {
                                        z = false;
                                        G = xd6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    pobVar2.q(M04, G, z, true);
                                    break;
                                } else if (i == h72Var.J0) {
                                    h72Var.T(pobVar2, false);
                                    break;
                                } else {
                                    pobVar2.g(-1, xrb.Zl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int v02 = xrb.v0(xrb.N6, trbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(v02, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.k7, trbVar), mode));
                                    h72Var.o1 = drawable;
                                    h72Var.p1 = drawable2;
                                    pobVar2.p(xd6.M0(z9 ? 2131743713 : 2131754464, null), new jn2(drawable, drawable2), false);
                                    pobVar2.x = 20;
                                    pobVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            fpb fpbVar = (fpb) view2;
                            fpbVar.setFixedSize(0);
                            new jn2(new ColorDrawable(xrb.v0(xrb.a7, trbVar)), xrb.W0(context, R.drawable.greydivider_bottom, xrb.b7)).x = true;
                            if (i == h72Var.r0) {
                                fpbVar.setText(xd6.M0(2131754465, null));
                                break;
                            } else if (i == h72Var.y0) {
                                fpbVar.setFixedSize(12);
                                fpbVar.setText(null);
                                break;
                            } else {
                                int i38 = h72Var.K - h72Var.N;
                                if (i38 <= 0) {
                                    fpbVar.setText(xd6.M0(z9 ? 2131743753 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    fpbVar.setText(xd6.H(',', "TodoNewTaskInfo", i38));
                                    break;
                                } else if (i == h72Var.L0) {
                                    fpbVar.setText(xd6.M0(2131746857, null));
                                    break;
                                } else {
                                    fpbVar.setText(xd6.a0(null, null, 2131754463, xd6.G(i38, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        tob tobVar = (tob) view2;
                        if (i == h72Var.z0) {
                            tobVar.f(xd6.M0(2131743738, null), h72Var.g0, h72Var.A0 != -1);
                            tobVar.e(null, true);
                            break;
                        } else if (i == h72Var.A0) {
                            tobVar.f(xd6.M0(2131743737, null), h72Var.h0, false);
                            tobVar.e(null, true);
                            break;
                        } else if (i == h72Var.K0) {
                            tobVar.f(xd6.M0(2131746858, null), h72Var.a0, false);
                            tobVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    oh5 oh5Var = (oh5) view2;
                    if (i == h72Var.m0) {
                        oh5Var.getTextView().setGravity(19);
                        oh5Var.setText(xd6.M0(z9 ? 2131743699 : 2131746884, null));
                        break;
                    } else if (i == h72Var.p0) {
                        oh5Var.getTextView().setGravity(19);
                        oh5Var.setText(xd6.M0(2131754466, null));
                        break;
                    } else {
                        oh5Var.getTextView().setGravity((xd6.a0 ? 5 : 3) | 16);
                        if (i == h72Var.t0) {
                            if (z8) {
                                oh5Var.setText(xd6.M0(2131746166, null));
                                break;
                            } else {
                                oh5Var.setText(xd6.M0(z9 ? 2131743717 : 2131754231, null));
                                break;
                            }
                        } else if (i == h72Var.x0) {
                            oh5Var.setText(xd6.M0(2131745215, null));
                            break;
                        }
                    }
                }
                break;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i39 = dataAutoDownloadActivity.f;
                xq3 xq3Var = dataAutoDownloadActivity.H;
                int i40 = ub9Var.f;
                View view3 = ub9Var.a;
                if (i40 != 0) {
                    if (i40 != 2) {
                        if (i40 != 3) {
                            if (i40 != 4) {
                                if (i40 == 5) {
                                    fpb fpbVar2 = (fpb) view3;
                                    if (i == dataAutoDownloadActivity.x) {
                                        fpbVar2.setText(xd6.M0(2131753828, null));
                                        fpbVar2.setFixedSize(0);
                                        fpbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i39 == 0) {
                                                fpbVar2.setText(xd6.M0(2131753808, null));
                                            } else if (i39 == 1) {
                                                fpbVar2.setText(xd6.M0(2131753803, null));
                                            } else if (i39 == 2) {
                                                fpbVar2.setText(xd6.M0(2131753806, null));
                                            }
                                            fpbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            fpbVar2.setText(null);
                                            fpbVar2.setFixedSize(12);
                                            fpbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                wr7 wr7Var = (wr7) view3;
                                wr7Var.setDrawLine(true);
                                i4 = dataAutoDownloadActivity.photosRow;
                                if (i == i4) {
                                    M0 = xd6.M0(2131753802, null);
                                    i7 = 1;
                                } else {
                                    i5 = dataAutoDownloadActivity.videosRow;
                                    if (i == i5) {
                                        M0 = xd6.M0(2131753791, null);
                                        i7 = 4;
                                    } else {
                                        i6 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i6) {
                                            M0 = xd6.M0(2131753794, null);
                                            wr7Var.setDrawLine(false);
                                            i7 = -1;
                                        } else {
                                            M0 = xd6.M0(2131753823, null);
                                            i7 = 8;
                                        }
                                    }
                                }
                                if (i39 == 0) {
                                    i15 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = yq3.q(i15).n();
                                } else if (i39 == 1) {
                                    i9 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = yq3.q(i9).p();
                                } else {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = yq3.q(i8).o();
                                }
                                long j = o.b[yq3.x(i7)];
                                StringBuilder sb = new StringBuilder();
                                i10 = dataAutoDownloadActivity.storiesRow;
                                if (i != i10) {
                                    i11 = 0;
                                    int i41 = 0;
                                    while (true) {
                                        int[] iArr = o.a;
                                        if (i41 < iArr.length) {
                                            if ((iArr[i41] & i7) != 0) {
                                                if (sb.length() != 0) {
                                                    sb.append(", ");
                                                }
                                                if (i41 == 0) {
                                                    sb.append(xd6.M0(2131753826, null));
                                                } else if (i41 == 1) {
                                                    sb.append(xd6.M0(2131753799, null));
                                                } else if (i41 == 2) {
                                                    sb.append(xd6.M0(2131753820, null));
                                                } else if (i41 == 3) {
                                                    sb.append(xd6.M0(2131753827, null));
                                                }
                                                i11++;
                                            }
                                            i41++;
                                        } else if (i11 == 4) {
                                            sb.setLength(0);
                                            i13 = dataAutoDownloadActivity.photosRow;
                                            if (i == i13) {
                                                sb.append(xd6.M0(2131753811, null));
                                            } else {
                                                sb.append(xd6.a0("AutoDownloadUpToOnAllChats", null, 2131753792, hl.j0(j, false, false)));
                                            }
                                        } else if (i11 == 0) {
                                            sb.append(xd6.M0(2131753813, null));
                                        } else {
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i12 ? new StringBuilder(xd6.a0("AutoDownloadOnFor", null, 2131753810, sb.toString())) : new StringBuilder(xd6.a0("AutoDownloadOnUpToFor", null, 2131753805, hl.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(xd6.a0("AutoDownloadOn", null, 2131753812, sb.toString()));
                                    i11 = 1;
                                } else {
                                    sb = new StringBuilder(xd6.a0("AutoDownloadOff", null, 2131753813, sb.toString()));
                                    i11 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    wr7Var.setChecked(i11 != 0);
                                }
                                boolean z10 = i11 != 0;
                                i14 = dataAutoDownloadActivity.storiesRow;
                                wr7Var.b(M0, sb, 0, z10, 0, true, i != i14, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.q0((uqa) view3);
                            break;
                        }
                    } else {
                        oh5 oh5Var2 = (oh5) view3;
                        if (i == dataAutoDownloadActivity.r) {
                            oh5Var2.setText(xd6.M0(2131753824, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            oh5Var2.setText(xd6.M0(2131753793, null));
                            break;
                        }
                    }
                } else {
                    tob tobVar2 = (tob) view3;
                    i3 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i3) {
                        tobVar2.setDrawCheckRipple(true);
                        tobVar2.f(xd6.M0(2131753815, null), xq3Var.g, false);
                        tobVar2.setTag(Integer.valueOf(xq3Var.g ? xrb.f6 : xrb.e6));
                        vsb.h(xq3Var.g ? xrb.f6 : xrb.e6, null, tobVar2);
                        break;
                    }
                }
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i42 = ub9Var.f;
                View view4 = ub9Var.a;
                switch (i42) {
                    case 1:
                        oqb oqbVar2 = (oqb) view4;
                        oqbVar2.setCanDisable(false);
                        vsb.X(oqbVar2.getTextView(), xrb.G6, null);
                        i16 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i16) {
                            oqbVar2.setIcon(0);
                            int i43 = ef7.e1().getInt("VoipDataSaving", yoc.c());
                            oqbVar2.c(xd6.M0(2131742873, null), i43 != 0 ? i43 != 1 ? i43 != 2 ? i43 != 3 ? null : xd6.M0(2131743440, null) : xd6.M0(2131743443, null) : xd6.M0(2131743441, null) : xd6.M0(2131743442, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i17 = dataSettingsActivity.proxyRow;
                            if (i == i17) {
                                oqbVar2.setIcon(0);
                                oqbVar2.b(xd6.M0(2131746320, null), false);
                                break;
                            } else {
                                i18 = dataSettingsActivity.resetDownloadRow;
                                if (i == i18) {
                                    oqbVar2.setIcon(0);
                                    oqbVar2.setCanDisable(true);
                                    vsb.X(oqbVar2.getTextView(), xrb.p7, null);
                                    oqbVar2.b(xd6.M0(2131745830, null), false);
                                    break;
                                } else {
                                    i19 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i19) {
                                        oqbVar2.setIcon(0);
                                        oqbVar2.b(xd6.M0(2131746562, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        oh5 oh5Var3 = (oh5) view4;
                        if (i == dataSettingsActivity.d) {
                            oh5Var3.setText(xd6.M0(2131753752, null));
                            break;
                        } else if (i == 0) {
                            oh5Var3.setText(xd6.M0(2131751633, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            oh5Var3.setText(xd6.M0(2131752569, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            oh5Var3.setText(xd6.M0(2131746330, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            oh5Var3.setText(xd6.M0(2131744083, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            oh5Var3.setText(xd6.M0(2131753749, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            oh5Var3.setText(xd6.M0(2131745638, null));
                            break;
                        }
                        break;
                    case 3:
                        tob tobVar3 = (tob) view4;
                        if (i == dataSettingsActivity.E) {
                            tobVar3.f(xd6.M0(2131751101, null), qia.x0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                tobVar3.f("(beta only) Show MKV as Video", qia.z0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                tobVar3.f("(beta only) Stream All Videos", qia.y0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = xd6.M0(2131753750, null);
                                boolean z11 = qia.a;
                                tobVar3.f(M05, oa6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = xd6.M0(2131753748, null);
                                boolean z12 = qia.a;
                                tobVar3.f(M06, oa6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        fpb fpbVar3 = (fpb) view4;
                        if (i == dataSettingsActivity.I) {
                            fpbVar3.setText(xd6.M0(2131751115, null));
                            break;
                        }
                        break;
                    case 5:
                        wr7 wr7Var2 = (wr7) view4;
                        i20 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i20) {
                            M03 = xd6.M0(2131745639, null);
                            bx9 bx9Var = y2f.a;
                            i32 = ((e) dataSettingsActivity).currentAccount;
                            c = bx9Var.c(i32);
                            a = y2f.a.a();
                        } else {
                            i21 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i21) {
                                M03 = xd6.M0(2131745646, null);
                                bx9 bx9Var2 = y2f.b;
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                c = bx9Var2.c(i31);
                                a = y2f.b.a();
                            } else {
                                i22 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i22) {
                                    M03 = xd6.M0(2131745648, null);
                                    bx9 bx9Var3 = y2f.c;
                                    i30 = ((e) dataSettingsActivity).currentAccount;
                                    c = bx9Var3.c(i30);
                                    z3 = y2f.c.a();
                                    z2 = false;
                                    str = M03;
                                    charSequence = c;
                                    o2 = null;
                                    if (o2 == null) {
                                        long[] jArr = o2.b;
                                        StringBuilder sb2 = new StringBuilder();
                                        int i44 = 0;
                                        boolean z13 = false;
                                        int i45 = 0;
                                        boolean z14 = false;
                                        boolean z15 = false;
                                        while (true) {
                                            int[] iArr2 = o2.a;
                                            char c3 = c2;
                                            boolean z16 = z13;
                                            if (i44 < iArr2.length) {
                                                if (!z13) {
                                                    z16 = z13;
                                                    if ((iArr2[i44] & 1) != 0) {
                                                        i45++;
                                                        z16 = true;
                                                    }
                                                }
                                                if (!z14 && (iArr2[i44] & 4) != 0) {
                                                    i45++;
                                                    z14 = true;
                                                }
                                                if (!z15 && (iArr2[i44] & 8) != 0) {
                                                    i45++;
                                                    z15 = true;
                                                }
                                                i44++;
                                                c2 = c3;
                                                z13 = z16;
                                                z14 = z14;
                                                z15 = z15;
                                            } else {
                                                if (!o2.g || i45 == 0) {
                                                    sb2.append(xd6.M0(2131747920, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(xd6.M0(2131753801, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(xd6.M0(2131753790, null));
                                                        sb2.append(String.format(" (%1$s)", hl.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(xd6.M0(2131753822, null));
                                                        sb2.append(String.format(" (%1$s)", hl.j0(jArr[yq3.x(8)], true, false)));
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
                                    wr7Var2.setAnimationsEnabled(true);
                                    wr7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = xd6.M0(2131742434, null);
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = yq3.q(i28).N.g;
                                        i29 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = yq3.q(i29).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = xd6.M0(2131742436, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = yq3.q(i26).O.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = yq3.q(i27).p();
                                    } else {
                                        M02 = xd6.M0(2131742435, null);
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = yq3.q(i23).P.g;
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = yq3.q(i24).o();
                                        i25 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i25 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        wr7Var2.setAnimationsEnabled(true);
                                        wr7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    wr7Var2.setAnimationsEnabled(true);
                                    wr7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        wr7Var2.setAnimationsEnabled(true);
                        wr7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        pob pobVar3 = (pob) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                pobVar3.r(xd6.M0(2131744465, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                pobVar = pobVar3;
                                pobVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                pobVar = pobVar3;
                                String M07 = xd6.M0(2131744465, null);
                                long j2 = dataSettingsActivity.Y;
                                pobVar.r(M07, j2 <= 0 ? "" : hl.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                pobVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            pobVar = pobVar3;
                            if (i == dataSettingsActivity.w) {
                                i33 = ((e) dataSettingsActivity).currentAccount;
                                u5b c4 = u5b.c(i33);
                                pobVar.r(xd6.M0(2131748044, null), hl.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(qia.e0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i35 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i35)).getAbsolutePath();
                                                if (absolutePath2.startsWith(qia.e0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i35++;
                                                }
                                            }
                                        }
                                    }
                                    pobVar.r(xd6.M0(2131744469, null), xd6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748934 : 2131745560, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                pobVar = pobVar;
                            }
                        }
                        pobVar.setOffsetFromImage(64);
                        break;
                }
            case 4:
                gh4 gh4Var = (gh4) ub9Var.a;
                int id = gh4Var.b != null ? gh4Var.getId() : -1;
                eh4 eh4Var = (eh4) ((ih4) obj2).h.get(i);
                gh4Var.b = eh4Var;
                gh4Var.e = i;
                gh4Var.setContentDescription(eh4Var.b);
                gh4Var.requestLayout();
                boolean z18 = gh4Var.n;
                eh4 eh4Var2 = gh4Var.b;
                if (z18 != (eh4Var2 != null && eh4Var2.g)) {
                    hm.release(gh4Var, gh4Var.r);
                    hm.release(gh4Var, gh4Var.P);
                    hm.release(gh4Var, gh4Var.R);
                    hm.release(gh4Var, gh4Var.T);
                    if (gh4Var.m0) {
                        gh4Var.r = hm.update(gh4Var.b.g ? 26 : 0, gh4Var, gh4Var.r, gh4Var.s);
                        gh4Var.P = hm.update(gh4Var.b.g ? 26 : 0, gh4Var, gh4Var.P, gh4Var.Q);
                        gh4Var.R = hm.update(gh4Var.b.g ? 26 : 0, gh4Var, gh4Var.R, gh4Var.S);
                        gh4Var.T = hm.update(gh4Var.b.g ? 26 : 0, gh4Var, gh4Var.T, gh4Var.U);
                    }
                    gh4Var.n = gh4Var.b.g;
                }
                if (id != gh4Var.getId()) {
                    gh4Var.l0 = gh4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 5:
                Activity activity = (Activity) obj;
                hx0 hx0Var = (hx0) ub9Var.a;
                ei4 ei4Var = (ei4) obj2;
                ArrayList arrayList2 = ei4Var.v1;
                ArrayList arrayList3 = ei4Var.u1;
                if (i < arrayList3.size()) {
                    vsb.s(hx0Var.getImageView(), xrb.J5, null, PorterDuff.Mode.MULTIPLY);
                    ke7 ke7Var = (ke7) arrayList3.get(i);
                    vsb.X(hx0Var.getTextView(), xrb.j5, null);
                    int i46 = ke7Var.g;
                    int i47 = ef7.t5;
                    int i48 = i46 & 31;
                    hx0Var.a(a77.A5(bw3.m(ke7Var.b, hx0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), ke7Var.c, hx0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new to4(ei4Var.getContext(), i48 == 3 ? R.drawable.msg_openprofile : ((i46 & 64) == 0 || i48 != 31) ? i48 == 8 ? R.drawable.msg_channel : i48 == 4 ? R.drawable.msg_groups : i48 == 1 ? R.drawable.msg_contacts : i48 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, ke7Var.m), false);
                    hx0Var.getTextView().setEmojiColor(xrb.v0(xrb.Fi, ei4Var.J0));
                    for (int i49 = 0; i49 < arrayList2.size(); i49++) {
                        if (!ke7Var.a(k5.a(ei4Var.a), ((Long) arrayList2.get(i49)).longValue())) {
                            z7 = false;
                        }
                    }
                    hx0Var.setChecked(z7);
                    break;
                } else {
                    hx0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = hx0Var.getImageView();
                    int i50 = xrb.N6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    vsb.x(imageView, drawable3, i50, null, mode2);
                    vsb.x(hx0Var.getImageView(), drawable4, xrb.k7, null, mode2);
                    jn2 jn2Var = new jn2(drawable3, drawable4);
                    vsb.X(hx0Var.getTextView(), xrb.q6, null);
                    hx0Var.a(xd6.M0(2131751673, null), 0, jn2Var, false);
                    break;
                }
                break;
            case 6:
                View view5 = ub9Var.a;
                em4 em4Var = (em4) ((mm4) obj2).F.get(i);
                int i51 = em4Var.b;
                rn rnVar = em4Var.f;
                String str2 = em4Var.a;
                int F = tn8.F(i51);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            lm4 lm4Var = (lm4) view5;
                            lm4Var.f = str2.toString();
                            lm4Var.d = ((Float) rnVar.get(null)).floatValue();
                            lm4Var.b = em4Var.d;
                            lm4Var.c = em4Var.e;
                            lm4Var.e = rnVar;
                            lm4Var.invalidate();
                            break;
                        }
                    } else {
                        oh5 oh5Var4 = (oh5) view5;
                        oh5Var4.setTextColor(xrb.w0(null, xrb.L6, false));
                        oh5Var4.setText(str2);
                        break;
                    }
                } else {
                    bd bdVar = (bd) view5;
                    bdVar.setTextColor(xrb.w0(null, xrb.j5, false));
                    bdVar.a(0, str2);
                    break;
                }
                break;
            case 7:
                dk6 dk6Var = (dk6) obj2;
                int i52 = ub9Var.f;
                View view6 = ub9Var.a;
                if (i52 != 0) {
                    if (i52 != 1) {
                        if (i52 != 3) {
                            if (i52 == 4) {
                                fpb fpbVar4 = (fpb) view6;
                                if (i == dk6Var.s) {
                                    fpbVar4.setText(xd6.M0(2131748488, null));
                                    break;
                                }
                            }
                        } else {
                            oqb oqbVar3 = (oqb) view6;
                            if (i == dk6Var.r) {
                                vsb.X(oqbVar3.getTextView(), xrb.p7, null);
                                oqbVar3.b(xd6.M0(2131748487, null), false);
                                break;
                            }
                        }
                    } else {
                        apb apbVar = (apb) view6;
                        if (i == dk6Var.c) {
                            apbVar.b(R.drawable.msg_contact_add, xd6.M0(2131754461, null), xd6.M0(2131754460, null), true);
                            break;
                        } else if (i == dk6Var.d) {
                            apbVar.b(R.drawable.msg_permissions, xd6.M0(2131745241, null), xd6.M0(2131745240, null), true);
                            break;
                        } else if (i == dk6Var.e) {
                            apbVar.b(R.drawable.msg_clearcache, xd6.M0(2131752055, null), xd6.M0(2131752051, null), true);
                            break;
                        } else if (i == dk6Var.f) {
                            apbVar.b(R.drawable.msg_newphone, xd6.M0(2131752510, null), xd6.M0(2131752509, null), true);
                            break;
                        } else if (i == dk6Var.h) {
                            apbVar.b(R.drawable.msg_help, xd6.M0(2131751740, null), xd6.M0(2131751739, null), false);
                            break;
                        }
                    }
                } else {
                    oh5 oh5Var5 = (oh5) view6;
                    if (i == 0) {
                        oh5Var5.setText(xd6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 8:
                G(ub9Var, i);
                break;
            case 9:
                H(ub9Var, i);
                break;
            case 10:
                tc8 tc8Var = (tc8) ub9Var.a;
                bb8 bb8Var = (bb8) obj2;
                tc8Var.setAlbumsCount(bb8Var.n);
                while (true) {
                    byte b2 = bb8Var.n;
                    if (i34 >= b2) {
                        tc8Var.requestLayout();
                        break;
                    } else {
                        int i53 = (b2 * i) + i34;
                        if (i53 < bb8Var.d.size()) {
                            tc8Var.a(i34, (kq6) bb8Var.d.get(i53));
                        } else {
                            tc8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 11:
                I(ub9Var, i);
                break;
            case 12:
                J(ub9Var, i);
                break;
            case 13:
                K(ub9Var, i);
                break;
            case 14:
                L(ub9Var, i);
                break;
            case 15:
                M(ub9Var, i);
                break;
            case 16:
                N(ub9Var, i);
                break;
            case 17:
                O(ub9Var, i);
                break;
            default:
                rmc rmcVar = (rmc) ub9Var.a;
                tmc tmcVar = (tmc) obj2;
                qmc qmcVar = (qmc) tmcVar.h.get(i);
                rmcVar.a = qmcVar;
                rmcVar.setContentDescription(qmcVar.b);
                rmcVar.setAlpha(1.0f);
                rmcVar.requestLayout();
                if (tmcVar.n0 && (smcVar = tmcVar.E) != null && smcVar.z(i)) {
                    z5 = true;
                }
                rmcVar.setReordering(z5);
                break;
        }
    }

    @Override // xa9
    public final void w(ub9 ub9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = ub9Var.f;
                View view = ub9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    w09 w09Var = (w09) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != w09Var.h) {
                        w09Var.h = contains;
                        w09Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        w09Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (ub9Var.f != 3 || !list.contains(0)) {
                    t(ub9Var, i);
                    break;
                } else {
                    tob tobVar = (tob) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            tobVar.setChecked(qia.W0);
                            break;
                        }
                    } else {
                        tobVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.w(ub9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [b72] */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        View oh5Var;
        int i3;
        View view;
        View view2;
        FrameLayout frameLayout2;
        View view3;
        View oh5Var2;
        trb trbVar;
        trb trbVar2;
        trb trbVar3;
        trb trbVar4;
        trb trbVar5;
        View tobVar;
        qb8 qb8Var;
        ViewGroup viewGroup2;
        View kgaVar;
        FrameLayout frameLayout3;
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
                if (i == 0) {
                    frameLayout = new oh5(context);
                } else if (i == 1) {
                    frameLayout = new tob(context);
                } else if (i == 2) {
                    oqb oqbVar = new oqb(context);
                    oqbVar.setCanDisable(true);
                    frameLayout = oqbVar;
                } else {
                    frameLayout = new fpb(context);
                }
                frameLayout.setLayoutParams(new gb9(-1, -2));
                return new ba9(frameLayout);
            case 1:
                Context context2 = (Context) obj2;
                h72 h72Var = (h72) obj;
                boolean z = h72Var.n;
                trb trbVar6 = h72Var.a;
                switch (i) {
                    case 0:
                        i2 = -1;
                        oh5Var = new oh5((Context) obj2, xrb.L6, 21, 15, false, h72Var.a);
                        break;
                    case 1:
                        i2 = -1;
                        View kgaVar2 = new kga(context2, (jl9) null);
                        new jn2(new ColorDrawable(xrb.v0(xrb.a7, trbVar6)), xrb.W0(context2, R.drawable.greydivider, xrb.b7)).x = true;
                        oh5Var = kgaVar2;
                        break;
                    case 2:
                        i3 = -1;
                        view = new fpb(context2, trbVar6);
                        i2 = i3;
                        oh5Var = view;
                        break;
                    case 3:
                        i3 = -1;
                        view = new pob(context2, trbVar6);
                        i2 = i3;
                        oh5Var = view;
                        break;
                    case 4:
                    case 11:
                        i3 = -1;
                        c72 c72Var = new c72(this, (Context) obj2, h72Var.J ? 1 : 0, h72Var.a, i);
                        if (i == 11 && !z) {
                            c72Var.setTextRight(98);
                            jk8 b7 = c72Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b7.setOnClickListener(new View.OnClickListener(this) { // from class: b72
                                public final /* synthetic */ s20 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b8 = z2;
                                    s20 s20Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((h72) s20Var.e).e0(-2);
                                            break;
                                        case 1:
                                            ((h72) s20Var.e).e0(-3);
                                            break;
                                        default:
                                            ((h72) s20Var.e).W(view4, (kl8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        c72Var.e();
                        c72Var.setIconsColor(xrb.o7);
                        c72Var.c(new d72(this, c72Var, i));
                        view = c72Var;
                        i2 = i3;
                        oh5Var = view;
                        break;
                    case 5:
                    default:
                        i3 = -1;
                        f72 f72Var = new f72(this, (Context) obj2, h72Var.J ? 1 : 0, new View.OnClickListener(this) { // from class: b72
                            public final /* synthetic */ s20 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                byte b8 = b5;
                                s20 s20Var = this.b;
                                switch (b8) {
                                    case 0:
                                        ((h72) s20Var.e).e0(-2);
                                        break;
                                    case 1:
                                        ((h72) s20Var.e).e0(-3);
                                        break;
                                    default:
                                        ((h72) s20Var.e).W(view4, (kl8) view4.getParent(), true);
                                        break;
                                }
                            }
                        }, h72Var.a);
                        if (!z) {
                            f72Var.setTextRight(lq7.V1);
                            f72Var.b().setOnClickListener(new ub1((Object) this, (Object) f72Var, (byte) 12));
                        }
                        int i4 = xrb.o7;
                        f72Var.setIconsColor(i4);
                        yg2 yg2Var = f72Var.r;
                        if (yg2Var != null) {
                            yg2Var.getCheckBoxBase().i(hl.M(6.0f));
                            CheckBoxBase checkBoxBase = yg2Var.getCheckBoxBase();
                            float f = f72Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        f72Var.getCheckBox().b(-1, i4, xrb.k7);
                        f72Var.c(new qy(this, f72Var, b5));
                        f72Var.setShowNextButton(true);
                        EditTextBoldCursor textView = f72Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new hf(this, f72Var, b5));
                        textView.setOnKeyListener(new w6(f72Var, b5));
                        view = f72Var;
                        i2 = i3;
                        oh5Var = view;
                        break;
                    case 6:
                        i3 = -1;
                        view = new tob(context2, trbVar6);
                        i2 = i3;
                        oh5Var = view;
                        break;
                    case 7:
                        i3 = -1;
                        e72 e72Var = new e72(this, context2, h72Var.J ? 1 : 0);
                        e72Var.e();
                        if (!z) {
                            e72Var.setTextRight(98);
                            e72Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: b72
                                public final /* synthetic */ s20 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b8 = b6;
                                    s20 s20Var = this.b;
                                    switch (b8) {
                                        case 0:
                                            ((h72) s20Var.e).e0(-2);
                                            break;
                                        case 1:
                                            ((h72) s20Var.e).e0(-3);
                                            break;
                                        default:
                                            ((h72) s20Var.e).W(view4, (kl8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        e72Var.setIconsColor(xrb.o7);
                        e72Var.c(new qy(this, e72Var, b6));
                        view = e72Var;
                        i2 = i3;
                        oh5Var = view;
                        break;
                    case 8:
                        i3 = -1;
                        View a72Var = new a72(context2, false ? 1 : 0);
                        a72Var.setTag(-33024);
                        view = a72Var;
                        i2 = i3;
                        oh5Var = view;
                        break;
                    case 9:
                        i3 = -1;
                        View tbVar = new tb(b2, context2, this);
                        tbVar.setTag(-33024);
                        view = tbVar;
                        i2 = i3;
                        oh5Var = view;
                        break;
                    case 10:
                        i3 = -1;
                        il8 il8Var = new il8(context2, trbVar6);
                        il8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = il8Var;
                        i2 = i3;
                        oh5Var = view;
                        break;
                }
                return uv6.h(oh5Var, oh5Var, i2, -2);
            case 2:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    tob tobVar2 = new tob(context3);
                    tobVar2.d(xrb.g6, xrb.O6, xrb.P6, xrb.Q6, xrb.R6);
                    tobVar2.setTypeface(hl.o());
                    tobVar2.setHeight(56);
                    view2 = tobVar2;
                } else if (i == 1) {
                    view2 = new kga(context3, (jl9) null);
                } else if (i == 2) {
                    view2 = new oh5(context3);
                } else if (i != 3) {
                    view2 = i != 4 ? new fpb(context3) : new wr7(context3);
                } else {
                    uqa uqaVar = new uqa(context3, null);
                    uqaVar.setCallback(new hu2(this, (byte) 13));
                    view2 = uqaVar;
                }
                return uv6.h(view2, view2, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                View pobVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new pob(context4) : new wr7(context4) : new fpb(context4) : new tob(context4) : new oh5(context4, 22) : new oqb(context4) : new kga(context4, (jl9) null);
                return uv6.h(pobVar, pobVar, -1, -2);
            case 4:
                return new ba9(new gh4((ih4) obj, (Context) obj2));
            case 5:
                hx0 hx0Var = new hx0(0, null, (Activity) obj2);
                hx0Var.setBackground(null);
                hx0Var.setLayoutParams(new gb9(-1, -2));
                return new ba9(hx0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = tn8.F(tn8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new oh5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new bd(launchActivity, null);
                } else {
                    lm4 lm4Var = new lm4(launchActivity);
                    lm4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    lm4Var.h = textPaint;
                    textPaint.setTextSize(hl.M(16.0f));
                    m2a m2aVar = new m2a(launchActivity);
                    lm4Var.a = m2aVar;
                    m2aVar.setReportChanges(true);
                    m2aVar.setDelegate(new yj3(lm4Var, b3));
                    m2aVar.setImportantForAccessibility(2);
                    lm4Var.addView(m2aVar, rwe.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = lm4Var;
                }
                frameLayout2.setLayoutParams(new gb9(-1, -2));
                return new ba9(frameLayout2);
            case 7:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    View oh5Var3 = new oh5(context5);
                    vsb.h(xrb.d6, null, oh5Var3);
                    view3 = oh5Var3;
                } else if (i == 1) {
                    apb apbVar = new apb(context5);
                    apbVar.setMultilineDetail(true);
                    vsb.h(xrb.d6, null, apbVar);
                    view3 = apbVar;
                } else if (i == 2) {
                    view3 = new kga(context5, (jl9) null);
                } else if (i != 3) {
                    view3 = new fpb(context5);
                } else {
                    View oqbVar2 = new oqb(context5);
                    vsb.h(xrb.d6, null, oqbVar2);
                    view3 = oqbVar2;
                }
                return uv6.h(view3, view3, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    trbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    oh5Var2 = new oh5(context6, trbVar);
                } else if (i == 1) {
                    trbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    oh5Var2 = new tob(context6, trbVar2);
                } else if (i == 2) {
                    oh5Var2 = new apb(context6);
                } else if (i == 3) {
                    trbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    oh5Var2 = new wr7((Context) obj2, 21, 64, true, trbVar3);
                } else if (i == 4) {
                    oh5Var2 = new kga(context6, (jl9) null);
                } else if (i != 5) {
                    trbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    oh5Var2 = new fpb(context6, trbVar5);
                } else {
                    trbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    oh5Var2 = new oqb(0, trbVar4, context6);
                }
                return new ba9(oh5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    tobVar = new tob(context7);
                } else if (i == 1) {
                    tobVar = new oqb(context7);
                } else if (i == 3) {
                    tobVar = new oh5(context7);
                } else if (i != 4) {
                    tobVar = new fpb(context7);
                } else {
                    tobVar = new x18(context7);
                    tobVar.setTag(-33024);
                }
                return new ba9(tobVar);
            case 10:
                Context context8 = (Context) obj2;
                tc8 tc8Var = new tc8(context8);
                tc8Var.e = new Paint();
                tc8Var.b = new kq6[4];
                tc8Var.a = new rc8[4];
                for (int i5 = 0; i5 < 4; i5++) {
                    tc8Var.a[i5] = new rc8(tc8Var, context8);
                    tc8Var.addView(tc8Var.a[i5]);
                    tc8Var.a[i5].setVisibility(4);
                    tc8Var.a[i5].setTag(Integer.valueOf(i5));
                    tc8Var.a[i5].setOnClickListener(new tt7(tc8Var, (byte) 14));
                }
                tc8Var.setDelegate(new o28(this, b4));
                return new ba9(tc8Var);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    trb trbVar7 = ((hc8) obj).J0;
                    tb8 tb8Var = new tb8(context9);
                    tb8Var.e = new wk7(tb8Var, (byte) 7);
                    TextView textView2 = new TextView(context9);
                    tb8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    tb8Var.addView(textView2, rwe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    tb8Var.b = textView3;
                    vsb.X(textView3, xrb.qg, trbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    tb8Var.addView(textView3, rwe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    vb8 vb8Var = new vb8(context9);
                    Paint paint = new Paint();
                    vb8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    vb8Var.b = paint2;
                    vb8Var.c = hl.M(16.0f);
                    vb8Var.d = 0;
                    vb8Var.e = 0.0f;
                    vb8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    tb8Var.c = vb8Var;
                    tb8Var.addView(vb8Var, rwe.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    tb8Var.setSeekBarDelegate(new o28(this, b3));
                    qb8Var = tb8Var;
                } else {
                    qb8 qb8Var2 = new qb8(context9);
                    qb8Var2.setOnClickListener(new tt7(this, (byte) 12));
                    qb8Var = qb8Var2;
                }
                return new ba9(qb8Var);
            case 12:
                qc8 qc8Var = (qc8) obj;
                boolean z3 = qc8Var.s0;
                Context context10 = (Context) obj2;
                if (i == 0) {
                    ib8 ib8Var = new ib8(context10, null);
                    ib8Var.setDelegate(new nc8(this));
                    ib8Var.getCheckFrame().setVisibility(qc8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = ib8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout4 = new FrameLayout(context10);
                    frameLayout4.setLayoutParams(new gb9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout4.addView(radialProgressView, rwe.c(-1.0f, -1));
                    viewGroup2 = frameLayout4;
                } else if (i == 2) {
                    viewGroup2 = new sia(1, null, context10);
                } else if (i != 3) {
                    up3 up3Var = new up3(context10, null);
                    up3Var.setForceDarkTheme(z3);
                    viewGroup2 = up3Var;
                } else {
                    pob pobVar2 = new pob(23, context10, true);
                    pobVar2.setLayoutParams(new gb9(-1, -2));
                    viewGroup2 = pobVar2;
                    if (z3) {
                        vsb.W(pobVar2.a, qc8Var.w0, null);
                        vsb.s(pobVar2.e, xrb.ih, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = pobVar2;
                    }
                }
                return new ba9(viewGroup2);
            case 13:
                Context context11 = (Context) obj2;
                vc8 vc8Var = new vc8(context11);
                vc8Var.setWillNotDraw(false);
                de0 de0Var = new de0(context11);
                vc8Var.a = de0Var;
                de0Var.setRoundRadius(hl.M(4.0f));
                vc8Var.addView(de0Var, rwe.c(-1.0f, -1));
                FrameLayout frameLayout5 = new FrameLayout(context11);
                vc8Var.b = frameLayout5;
                vc8Var.addView(frameLayout5, rwe.e(42, 42, 53));
                uc8 uc8Var = new uc8(context11);
                vc8Var.e = uc8Var;
                uc8Var.setWillNotDraw(false);
                uc8Var.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
                vc8Var.addView(uc8Var, rwe.e(-1, 16, 83));
                uc8Var.addView(se4.k(context11, R.drawable.ic_video), rwe.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                vc8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                uc8Var.addView(textView4, rwe.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                yg2 yg2Var2 = new yg2(24, null, context11);
                vc8Var.c = yg2Var2;
                yg2Var2.setDrawBackgroundAsArc(11);
                yg2Var2.b(xrb.W9, xrb.X9, xrb.V9);
                vc8Var.addView(yg2Var2, rwe.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                yg2Var2.setVisibility(0);
                vc8Var.setFocusable(true);
                frameLayout5.setOnClickListener(new tt7(this, (byte) 16));
                return new ba9(vc8Var);
            case 14:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    kgaVar = new kga(context12, (jl9) null);
                } else if (i == 1) {
                    kgaVar = new oqb(context12);
                    vsb.h(xrb.d6, null, kgaVar);
                } else if (i == 2) {
                    kgaVar = new oh5(context12);
                    vsb.h(xrb.d6, null, kgaVar);
                } else if (i == 3) {
                    kgaVar = new tob(context12);
                    vsb.h(xrb.d6, null, kgaVar);
                } else if (i == 4) {
                    kgaVar = new fpb(context12);
                } else if (i != 6) {
                    kgaVar = new w09((ProxyListActivity) obj, context12);
                    vsb.h(xrb.d6, null, kgaVar);
                } else {
                    kgaVar = new uqa(context12, null);
                    vsb.h(xrb.d6, null, kgaVar);
                }
                return uv6.h(kgaVar, kgaVar, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                wna wnaVar = (wna) obj;
                if (i != 0) {
                    FrameLayout xu8Var = new xu8(context13, r10);
                    xu8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    wnaVar.o1 = textView5;
                    vsb.X(textView5, xrb.J5, wnaVar.J0);
                    wnaVar.o1.setTextSize(1, 14.0f);
                    wnaVar.o1.setGravity(17);
                    wnaVar.o1.setPadding(0, 0, 0, hl.M(8.0f));
                    xu8Var.addView(wnaVar.o1, rwe.c(40.0f, -1));
                    frameLayout3 = xu8Var;
                } else {
                    frameLayout3 = new tna(54, wnaVar.J0, context13, false);
                }
                return new ba9(frameLayout3);
            case 16:
                return new ba9(new wib((xib) obj, ((xib) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                View ag3Var = i == 0 ? new ag3(context14, false) : new cd6(context14);
                ag3Var.setLayoutParams(new gb9(-1, -2));
                return new ba9(ag3Var);
            default:
                return new ba9(new rmc((tmc) obj, (Context) obj2));
        }
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                h72 h72Var = (h72) obj;
                tk8 tk8Var = h72Var.n1;
                boolean z = h72Var.n;
                int i2 = ub9Var.f;
                View view = ub9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                kl8 kl8Var = (kl8) view;
                                kl8Var.setTag(1);
                                CharSequence charSequence = h72Var.Q;
                                kl8Var.o(charSequence != null ? charSequence : "", xd6.M0(2131754467, null), false);
                                kl8Var.setTag(null);
                                if (!z) {
                                    kl8Var.e.a(tk8Var.b(-3), false);
                                }
                                h72Var.i0(ub9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = ub9Var.b();
                            kl8 kl8Var2 = (kl8) view;
                            kl8Var2.setTag(1);
                            kl8Var2.a.a(h72Var.c0, false);
                            int i3 = b2 - h72Var.u0;
                            kl8Var2.o(h72Var.L[i3], xd6.M0(z ? 2131743700 : 2131747493, null), true);
                            kl8Var2.setTag(null);
                            if (h72Var.l0 == b2) {
                                EditTextBoldCursor textView = kl8Var2.getTextView();
                                textView.requestFocus();
                                hl.F3(textView);
                                h72Var.l0 = -1;
                            }
                            if (!z) {
                                kl8Var2.e.a(tk8Var.b(i3), false);
                            }
                            h72Var.i0(b2, view);
                            break;
                        }
                    } else {
                        kl8 kl8Var3 = (kl8) view;
                        kl8Var3.setTag(1);
                        CharSequence charSequence2 = h72Var.P;
                        kl8Var3.o(charSequence2 != null ? charSequence2 : "", xd6.M0(2131746168, null), false);
                        kl8Var3.setTag(null);
                        kl8Var3.e.a(tk8Var.b(-2), false);
                        h72Var.i0(ub9Var.b(), view);
                        break;
                    }
                } else {
                    kl8 kl8Var4 = (kl8) view;
                    kl8Var4.setTag(1);
                    CharSequence charSequence3 = h72Var.O;
                    kl8Var4.o(charSequence3 != null ? charSequence3 : "", xd6.M0(z ? 2131743698 : 2131746167, null), true);
                    kl8Var4.setTag(null);
                    h72Var.i0(ub9Var.b(), view);
                    break;
                }
                break;
            case 3:
                if (ub9Var.f == 3) {
                    tob tobVar = (tob) ub9Var.a;
                    int b3 = ub9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = qia.a;
                                            tobVar.setChecked(oa6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = qia.a;
                                        tobVar.setChecked(oa6.e(2048));
                                        break;
                                    }
                                } else {
                                    tobVar.setChecked(qia.z0);
                                    break;
                                }
                            } else {
                                tobVar.setChecked(qia.y0);
                                break;
                            }
                        } else {
                            tobVar.setChecked(qia.x0);
                            break;
                        }
                    } else {
                        tobVar.setChecked(qia.A0);
                        break;
                    }
                }
                break;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (ub9Var.f == 3) {
                    tob tobVar2 = (tob) ub9Var.a;
                    int b4 = ub9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            tobVar2.setChecked(qia.W0);
                            break;
                        }
                    } else {
                        tobVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // xa9
    public final void z(ub9 ub9Var) {
        switch (this.c) {
            case 1:
                h72 h72Var = (h72) this.e;
                int i = ub9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((kl8) ub9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (h72Var.J) {
                            z62 z62Var = h72Var.y;
                            if (z62Var != null) {
                                z62Var.f();
                            }
                            h72Var.Z(true);
                        }
                        h72Var.h1 = null;
                        textView.clearFocus();
                        hl.u1(textView);
                        break;
                    }
                }
                break;
        }
    }

    public s20(mm4 mm4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = mm4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ s20(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public s20(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
