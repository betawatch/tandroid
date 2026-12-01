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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class c30 extends sb9 {
    public final /* synthetic */ byte c;
    public final Object d;
    public final Object e;

    public c30(Context context) {
        this.c = (byte) 17;
        this.d = context;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        og3 og3Var = new og3();
        og3Var.a = ve6.M0(2131743816, null);
        og3Var.b = ve6.M0(2131743808, null);
        og3Var.c = (byte) 0;
        og3Var.d = (byte) 0;
        og3Var.e = true;
        og3Var.f = false;
        og3Var.g = (byte) 0;
        og3Var.h = currentTimeMillis;
        og3Var.i = false;
        og3Var.j = false;
        og3Var.k = 2;
        arrayList.add(og3Var);
        og3 og3Var2 = new og3();
        og3Var2.a = ve6.M0(2131743815, null);
        og3Var2.b = ve6.M0(2131743807, null);
        og3Var2.c = (byte) 1;
        og3Var2.d = (byte) 2;
        og3Var2.e = false;
        og3Var2.f = false;
        og3Var2.g = (byte) 0;
        og3Var2.h = currentTimeMillis - 3600;
        og3Var2.i = false;
        og3Var2.j = false;
        og3Var2.k = -1;
        arrayList.add(og3Var2);
        og3 og3Var3 = new og3();
        og3Var3.a = ve6.M0(2131743814, null);
        og3Var3.b = ve6.M0(2131743806, null);
        og3Var3.c = (byte) 2;
        og3Var3.d = (byte) 3;
        og3Var3.e = false;
        og3Var3.f = true;
        og3Var3.g = (byte) 0;
        og3Var3.h = currentTimeMillis - 7200;
        og3Var3.i = false;
        og3Var3.j = true;
        og3Var3.k = -1;
        arrayList.add(og3Var3);
        og3 og3Var4 = new og3();
        og3Var4.a = ve6.M0(2131743813, null);
        og3Var4.b = ve6.M0(2131743805, null);
        og3Var4.c = (byte) 3;
        og3Var4.d = (byte) 0;
        og3Var4.e = false;
        og3Var4.f = false;
        og3Var4.g = (byte) 2;
        og3Var4.h = currentTimeMillis - 10800;
        og3Var4.i = false;
        og3Var4.j = false;
        og3Var4.k = -1;
        arrayList.add(og3Var4);
        og3 og3Var5 = new og3();
        og3Var5.a = ve6.M0(2131743812, null);
        og3Var5.b = ve6.M0(2131743804, null);
        og3Var5.c = (byte) 4;
        og3Var5.d = (byte) 0;
        og3Var5.e = false;
        og3Var5.f = false;
        og3Var5.g = (byte) 1;
        og3Var5.h = currentTimeMillis - 14400;
        og3Var5.i = false;
        og3Var5.j = false;
        og3Var5.k = 2;
        arrayList.add(og3Var5);
        og3 og3Var6 = new og3();
        og3Var6.a = ve6.M0(2131743811, null);
        og3Var6.b = ve6.M0(2131743803, null);
        og3Var6.c = (byte) 5;
        og3Var6.d = (byte) 0;
        og3Var6.e = false;
        og3Var6.f = false;
        og3Var6.g = (byte) 0;
        og3Var6.h = currentTimeMillis - 18000;
        og3Var6.i = false;
        og3Var6.j = false;
        og3Var6.k = -1;
        arrayList.add(og3Var6);
        og3 og3Var7 = new og3();
        og3Var7.a = ve6.M0(2131743810, null);
        og3Var7.b = ve6.M0(2131743802, null);
        og3Var7.c = (byte) 6;
        og3Var7.d = (byte) 0;
        og3Var7.e = false;
        og3Var7.f = false;
        og3Var7.g = (byte) 0;
        og3Var7.h = currentTimeMillis - 21600;
        og3Var7.i = true;
        og3Var7.j = false;
        og3Var7.k = -1;
        arrayList.add(og3Var7);
        og3 og3Var8 = new og3();
        og3Var8.a = ve6.M0(2131743809, null);
        og3Var8.b = ve6.M0(2131743801, null);
        og3Var8.c = (byte) 0;
        og3Var8.d = (byte) 0;
        og3Var8.e = false;
        og3Var8.f = false;
        og3Var8.g = (byte) 0;
        og3Var8.h = currentTimeMillis - 25200;
        og3Var8.i = true;
        og3Var8.j = false;
        og3Var8.k = -1;
        arrayList.add(og3Var8);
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
    private final void G(yc9 yc9Var, int i) {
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
        int i31 = yc9Var.f;
        if (i31 == 0) {
            mi5 mi5Var = (mi5) yc9Var.a;
            NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity.y) {
                mi5Var.setText(ve6.M0(2131747628, "NotificationsForChats"));
                return;
            }
            if (i == notificationsSettingsActivity.F) {
                mi5Var.setText(ve6.M0(2131748965, "InAppNotifications"));
                return;
            }
            if (i == notificationsSettingsActivity.L) {
                mi5Var.setText(ve6.M0(2131750842, "Events"));
                return;
            }
            if (i == notificationsSettingsActivity.N) {
                mi5Var.setText(ve6.M0(2131747610, "NotificationsOther"));
                return;
            }
            if (i == notificationsSettingsActivity.T) {
                mi5Var.setText(ve6.M0(2131745837, "Reset"));
                return;
            }
            if (i == notificationsSettingsActivity.H) {
                mi5Var.setText(ve6.M0(2131742923, "VoipNotificationSettings"));
                return;
            } else if (i == notificationsSettingsActivity.O) {
                mi5Var.setText(ve6.M0(2131753718, "BadgeNumber"));
                return;
            } else {
                if (i == notificationsSettingsActivity.r) {
                    mi5Var.setText(ve6.M0(2131745056, "ShowNotificationsFor"));
                    return;
                }
                return;
            }
        }
        if (i31 == 1) {
            zpb zpbVar = (zpb) yc9Var.a;
            i2 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences = fg7.s1(i2).X3;
            i3 = ((NotificationsSettingsActivity) this.e).inappSoundRow;
            if (i == i3) {
                zpbVar.f(ve6.M0(2131748961, null), sharedPreferences.getBoolean("EnableInAppSounds", true), true);
                return;
            }
            i4 = ((NotificationsSettingsActivity) this.e).inappVibrateRow;
            if (i == i4) {
                zpbVar.f(ve6.M0(2131748960, null), sharedPreferences.getBoolean("EnableInAppVibrate", true), true);
                return;
            }
            i5 = ((NotificationsSettingsActivity) this.e).inappPreviewRow;
            if (i == i5) {
                zpbVar.f(ve6.M0(2131748962, null), sharedPreferences.getBoolean("EnableInAppPreview", true), true);
                return;
            }
            i6 = ((NotificationsSettingsActivity) this.e).inappPriorityRow;
            if (i == i6) {
                zpbVar.g(ve6.M0(2131748964, null), ve6.M0(2131748963, null), sharedPreferences.getBoolean("EnableInAppPopup", true), true, false);
                return;
            }
            i7 = ((NotificationsSettingsActivity) this.e).contactJoinedRow;
            if (i == i7) {
                zpbVar.f(ve6.M0(2131751747, "ContactJoined"), sharedPreferences.getBoolean("EnableContactJoined", true), true);
                return;
            }
            i8 = ((NotificationsSettingsActivity) this.e).pinnedMessageRow;
            if (i == i8) {
                zpbVar.f(ve6.M0(2131746947, "PinnedMessages"), sharedPreferences.getBoolean("PinnedMessages", true), false);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity2 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity2.Q) {
                zpbVar.f("Android Auto", sharedPreferences.getBoolean("EnableAutoNotifications", false), true);
                return;
            }
            if (i == notificationsSettingsActivity2.w) {
                zpbVar.g(ve6.M0(2131747595, "NotificationsService"), ve6.M0(2131747592, "NotificationsServiceInfo"), sharedPreferences.getBoolean("pushService", ((NotificationsSettingsActivity) this.e).getMessagesController().l4.H3.f), true, true);
                return;
            }
            if (i == notificationsSettingsActivity2.x) {
                zpbVar.g(ve6.M0(2131747594, "NotificationsServiceConnection"), ve6.M0(2131747593, "NotificationsServiceConnectionInfo"), sharedPreferences.getBoolean("pushConnection", ((NotificationsSettingsActivity) this.e).getMessagesController().l4.I3.f), true, true);
                return;
            }
            i9 = notificationsSettingsActivity2.badgeNumberShowRow;
            if (i == i9) {
                zpbVar.f(ve6.M0(2131753716, "BadgeNumberShow"), ((NotificationsSettingsActivity) this.e).getNotificationsController().S, true);
                return;
            }
            i10 = ((NotificationsSettingsActivity) this.e).badgeNumberMutedRow;
            if (i == i10) {
                zpbVar.f(ve6.M0(2131753717, "BadgeNumberMutedChats"), ((NotificationsSettingsActivity) this.e).getNotificationsController().T, true);
                return;
            }
            i11 = ((NotificationsSettingsActivity) this.e).badgeNumberMessagesRow;
            if (i == i11) {
                zpbVar.f(ve6.M0(2131753715, "BadgeNumberUnread"), ((NotificationsSettingsActivity) this.e).getNotificationsController().U, false);
                return;
            }
            i12 = ((NotificationsSettingsActivity) this.e).inchatSoundRow;
            if (i == i12) {
                zpbVar.f(ve6.M0(2131748959, "InChatSound"), sharedPreferences.getBoolean("EnableInChatSound", true), true);
                return;
            }
            NotificationsSettingsActivity notificationsSettingsActivity3 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity3.I) {
                zpbVar.f(ve6.M0(2131743261, "Vibrate"), sharedPreferences.getBoolean("EnableCallVibrate", true), true);
                return;
            }
            i13 = notificationsSettingsActivity3.accountsAllRow;
            if (i == i13) {
                zpbVar.f(ve6.M0(2131754287, "AllAccounts"), fg7.f1().getBoolean("AllAccounts", true), false);
                return;
            }
            return;
        }
        if (i31 == 2) {
            gqb gqbVar = (gqb) yc9Var.a;
            gqbVar.setMultilineDetail(true);
            i14 = ((NotificationsSettingsActivity) this.e).resetNotificationsRow;
            if (i == i14) {
                gqbVar.a(ve6.M0(2131745831, "ResetAllNotifications"), ve6.M0(2131743533, "UndoAllCustom"), false);
                return;
            }
            return;
        }
        if (i31 != 3) {
            if (i31 != 5) {
                if (i31 == 6) {
                    lqb lqbVar = (lqb) yc9Var.a;
                    if (i == ((NotificationsSettingsActivity) this.e).s) {
                        lqbVar.setText(ve6.M0(2131745055, "ShowNotificationsForInfo"));
                        return;
                    }
                    return;
                }
                return;
            }
            trb trbVar = (trb) yc9Var.a;
            i30 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
            SharedPreferences sharedPreferences2 = fg7.s1(i30).X3;
            NotificationsSettingsActivity notificationsSettingsActivity4 = (NotificationsSettingsActivity) this.e;
            if (i == notificationsSettingsActivity4.J) {
                String string = sharedPreferences2.getString("CallsRingtone", ve6.M0(2131751556, "DefaultRingtone"));
                if (string.equals("NoSound")) {
                    string = ve6.M0(2131747874, "NoSound");
                }
                trbVar.c(ve6.M0(2131742885, "VoipSettingsRingtone"), string, ((NotificationsSettingsActivity) this.e).X, false);
                ((NotificationsSettingsActivity) this.e).X = false;
                return;
            }
            if (i != notificationsSettingsActivity4.I) {
                if (i == notificationsSettingsActivity4.R) {
                    int i32 = sharedPreferences2.getInt("repeat_messages", 60);
                    trbVar.c(ve6.M0(2131745994, "RepeatNotifications"), i32 == 0 ? ve6.M0(2131745993, "RepeatNotificationsNever") : i32 < 60 ? ve6.G(i32, "Minutes", new Object[0]) : ve6.G(i32 / 60, "Hours", new Object[0]), ((NotificationsSettingsActivity) this.e).Y, false);
                    ((NotificationsSettingsActivity) this.e).Y = false;
                    return;
                }
                return;
            }
            int i33 = sharedPreferences2.getInt("vibrate_calls", 0);
            if (i33 == 0) {
                trbVar.c(ve6.M0(2131743261, "Vibrate"), ve6.M0(2131743260, "VibrationDefault"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 1) {
                trbVar.c(ve6.M0(2131743261, "Vibrate"), ve6.M0(2131745086, "Short"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 2) {
                trbVar.c(ve6.M0(2131743261, "Vibrate"), ve6.M0(2131743259, "VibrationDisabled"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 3) {
                trbVar.c(ve6.M0(2131743261, "Vibrate"), ve6.M0(2131748469, "Long"), ((NotificationsSettingsActivity) this.e).W, true);
            } else if (i33 == 4) {
                trbVar.c(ve6.M0(2131743261, "Vibrate"), ve6.M0(2131747540, "OnlyIfSilent"), ((NotificationsSettingsActivity) this.e).W, true);
            }
            ((NotificationsSettingsActivity) this.e).W = false;
            return;
        }
        zs7 zs7Var = (zs7) yc9Var.a;
        i15 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        SharedPreferences sharedPreferences3 = fg7.s1(i15).X3;
        i16 = ((e) ((NotificationsSettingsActivity) this.e)).currentAccount;
        int currentTime = ConnectionsManager.getInstance(i16).getCurrentTime();
        i17 = ((NotificationsSettingsActivity) this.e).privateRow;
        if (i == i17) {
            M0 = ve6.M0(2131747597, null);
            arrayList = ((NotificationsSettingsActivity) this.e).d;
            i21 = sharedPreferences3.getInt("EnableAll2", 0);
            i22 = R.drawable.msg_openprofile;
        } else {
            i18 = ((NotificationsSettingsActivity) this.e).groupRow;
            if (i != i18) {
                i19 = ((NotificationsSettingsActivity) this.e).storiesRow;
                int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (i == i19) {
                    M0 = ve6.M0(2131747651, null);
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
                        M0 = ve6.M0(2131747655, null);
                        i21 = (sharedPreferences3.getBoolean("EnableReactionsMessages", true) || sharedPreferences3.getBoolean("EnableReactionsStories", true)) ? 0 : Integer.MAX_VALUE;
                        arrayList = null;
                        i23 = R.drawable.msg_reactions;
                        arrayList2 = null;
                    } else {
                        M0 = ve6.M0(2131747640, null);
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
                            sb.append(ve6.M0(2131747611, "NotificationsOn"));
                        } else if (i21 - 31536000 >= currentTime) {
                            sb.append(ve6.M0(2131747613, "NotificationsOff"));
                        } else {
                            Object[] objArr = new Object[1];
                            objArr[i26] = ve6.e1(i21);
                            sb.append(ve6.a0("NotificationsOffUntil", null, 2131747612, objArr));
                        }
                        if (sb.length() != 0) {
                            sb.append(", ");
                        }
                        int size = arrayList.size();
                        i28 = ((NotificationsSettingsActivity) this.e).storiesRow;
                        if (i == i28 && !sharedPreferences3.contains("EnableAllStories") && arrayList2 != null) {
                            size += arrayList2.size();
                        }
                        sb.append(ve6.G(size, "Exception", new Object[i26]));
                    } else if (arrayList2 == null || arrayList2.isEmpty()) {
                        sb.append(ve6.M0(2131743906, "TapToChange"));
                    } else {
                        if (i21 > 0) {
                            sb.append(ve6.M0(2131747613, "NotificationsOff"));
                        } else {
                            sb.append(ve6.M0(2131747611, "NotificationsOn"));
                        }
                        if (!arrayList2.isEmpty() && !sharedPreferences3.contains("EnableAllStories")) {
                            sb.append(", ");
                            sb.append(ve6.G(arrayList2.size(), "AutoException", new Object[0]));
                        }
                    }
                    z = i24;
                } else if (i21 > 0) {
                    sb.append(ve6.M0(2131747613, "NotificationsOff"));
                    z = i26;
                } else {
                    if (sharedPreferences3.getBoolean("EnableReactionsMessages", true)) {
                        sb.append(ve6.M0(2131747654, null));
                    }
                    if (sharedPreferences3.getBoolean("EnableReactionsStories", true)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(ve6.M0(2131747653, null));
                    }
                    z = 1;
                }
                i29 = ((NotificationsSettingsActivity) this.e).reactionsRow;
                zs7Var.b(charSequence, sb, i23, z, i25, false, i == i29, false);
            }
            M0 = ve6.M0(2131747626, null);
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
        zs7Var.b(charSequence2, sb2, i23, z, i25, false, i == i29, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ee, code lost:
    
        if (org.telegram.ui.Wallet.c.D(r7).U() == false) goto L85;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void H(yc9 yc9Var, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        PasscodeActivity passcodeActivity = (PasscodeActivity) this.e;
        int i9 = yc9Var.f;
        View view = yc9Var.a;
        boolean z = true;
        if (i9 == 0) {
            zpb zpbVar = (zpb) view;
            i2 = passcodeActivity.fingerprintRow;
            if (i == i2) {
                zpbVar.f(ve6.M0(2131743520, null), vja.C, false);
                return;
            }
            if (i == passcodeActivity.O) {
                zpbVar.f(ve6.M0(2131745561, null), vja.z, false);
                return;
            }
            if (i != passcodeActivity.L) {
                if (i == passcodeActivity.K) {
                    String M0 = ve6.M0(2131742808, null);
                    i3 = ((e) passcodeActivity).currentAccount;
                    zpbVar.f(M0, c.D(i3).V(), false);
                    return;
                }
                return;
            }
            String M02 = ve6.M0(2131742809, null);
            i4 = ((e) passcodeActivity).currentAccount;
            if (c.D(i4).e()) {
                i5 = ((e) passcodeActivity).currentAccount;
            }
            z = false;
            zpbVar.f(M02, z, false);
            return;
        }
        if (i9 == 1) {
            trb trbVar = (trb) view;
            i6 = passcodeActivity.changePasscodeRow;
            if (i == i6) {
                trbVar.b(ve6.M0(2131752517, null), true);
                if (vja.r.isEmpty()) {
                    int i10 = ctb.E6;
                    trbVar.setTag(Integer.valueOf(i10));
                    aub.X(trbVar.getTextView(), i10, null);
                    return;
                } else {
                    int i11 = ctb.G6;
                    trbVar.setTag(Integer.valueOf(i11));
                    aub.X(trbVar.getTextView(), i11, null);
                    return;
                }
            }
            i7 = passcodeActivity.autoLockRow;
            if (i == i7) {
                int i12 = vja.x;
                trbVar.c(ve6.M0(2131753785, null), i12 == 0 ? ve6.a0("AutoLockDisabled", null, 2131753784, new Object[0]) : i12 < 3600 ? ve6.a0("AutoLockInTime", null, 2131753783, ve6.G(i12 / 60, "Minutes", new Object[0])) : i12 < 86400 ? ve6.a0("AutoLockInTime", null, 2131753783, ve6.G((int) Math.ceil((i12 / 60.0f) / 60.0f), "Hours", new Object[0])) : ve6.a0("AutoLockInTime", null, 2131753783, ve6.G((int) Math.ceil(((i12 / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0])), false, true);
                int i13 = ctb.G6;
                trbVar.setTag(Integer.valueOf(i13));
                aub.X(trbVar.getTextView(), i13, null);
                return;
            }
            i8 = passcodeActivity.disablePasscodeRow;
            if (i == i8) {
                trbVar.b(ve6.M0(2131751390, null), false);
                int i14 = ctb.q7;
                trbVar.setTag(Integer.valueOf(i14));
                aub.X(trbVar.getTextView(), i14, null);
                return;
            }
            return;
        }
        if (i9 != 2) {
            if (i9 != 3) {
                if (i9 == 4) {
                    a38 a38Var = (a38) view;
                    a38Var.a.f(R.raw.utyan_passcode, 100, 100, null);
                    a38Var.a.d();
                    return;
                }
                return;
            }
            mi5 mi5Var = (mi5) view;
            mi5Var.setHeight(46);
            if (i == passcodeActivity.N) {
                mi5Var.setText(ve6.M0(2131745563, null));
                return;
            } else {
                if (i == passcodeActivity.J) {
                    mi5Var.setText(ve6.M0(2131742721, null));
                    return;
                }
                return;
            }
        }
        lqb lqbVar = (lqb) view;
        if (i == passcodeActivity.H) {
            lqbVar.setText(ve6.M0(2131747374, null));
            lqbVar.setBackground(null);
            lqbVar.getTextView().setGravity(1);
        } else if (i == passcodeActivity.I) {
            lqbVar.setText(ve6.M0(2131753782, null));
            lqbVar.getTextView().setGravity(ve6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.M) {
            lqbVar.setText(ve6.M0(2131742720, null));
            lqbVar.getTextView().setGravity(ve6.a0 ? 5 : 3);
        } else if (i == passcodeActivity.P) {
            lqbVar.setText(ve6.M0(2131745562, null));
            lqbVar.getTextView().setGravity(ve6.a0 ? 5 : 3);
        }
    }

    private final void I(yc9 yc9Var, int i) {
        ld8 ld8Var = (ld8) this.e;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                uc8 uc8Var = (uc8) view;
                uc8Var.setTag(Integer.valueOf(i));
                if (i == ld8Var.E) {
                    uc8Var.a(ld8Var.O, ve6.M0(2131743759, null));
                    return;
                } else {
                    if (i == ld8Var.F) {
                        uc8Var.a(ld8Var.P, ve6.M0(2131743760, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        wc8 wc8Var = (wc8) view;
        wc8Var.setTag(Integer.valueOf(i));
        if (i == ld8Var.b) {
            wc8Var.a(ve6.M0(2131751083, null), 0, ld8Var.H);
            return;
        }
        if (i == ld8Var.r) {
            wc8Var.a(ve6.M0(2131749048, null), -100, ld8Var.Q);
            return;
        }
        if (i == ld8Var.d) {
            wc8Var.a(ve6.M0(2131751726, null), -100, ld8Var.J);
            return;
        }
        if (i == ld8Var.c) {
            wc8Var.a(ve6.M0(2131750814, null), -100, ld8Var.I);
            return;
        }
        if (i == ld8Var.f) {
            wc8Var.a(ve6.M0(2131742499, null), -100, ld8Var.K);
            return;
        }
        if (i == ld8Var.e) {
            wc8Var.a(ve6.M0(2131745667, null), -100, ld8Var.L);
            return;
        }
        if (i == ld8Var.w) {
            wc8Var.a(ve6.M0(2131743168, null), 0, ld8Var.S);
            return;
        }
        if (i == ld8Var.s) {
            wc8Var.a(ve6.M0(2131745185, null), -100, ld8Var.R);
            return;
        }
        if (i == ld8Var.x) {
            wc8Var.a(ve6.M0(2131749287, null), 0, ld8Var.T);
            return;
        }
        if (i == ld8Var.y) {
            wc8Var.a(ve6.M0(2131745087, null), 0, ld8Var.V);
        } else if (i == ld8Var.h) {
            wc8Var.a(ve6.M0(2131750803, null), 0, ld8Var.M);
        } else if (i == ld8Var.n) {
            wc8Var.a(ve6.M0(2131745013, null), 0, ld8Var.N);
        }
    }

    private final void J(yc9 yc9Var, int i) {
        boolean Q0;
        td8 td8Var = (td8) this.e;
        ir6 ir6Var = td8Var.K;
        ArrayList arrayList = td8Var.n;
        ArrayList arrayList2 = td8Var.c;
        HashMap hashMap = td8Var.b;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 0) {
            mc8 mc8Var = (mc8) view;
            mc8Var.setItemSize(td8Var.S);
            ne0 imageView = mc8Var.getImageView();
            mc8Var.setTag(Integer.valueOf(i));
            imageView.r();
            if (ir6Var != null) {
                sr6 sr6Var = (sr6) ir6Var.e.get(i);
                mc8Var.e(sr6Var, arrayList2.size() > 1, true, false, false);
                int i3 = sr6Var.C;
                mc8Var.c(td8Var.e ? arrayList2.indexOf(Integer.valueOf(i3)) : -1, hashMap.containsKey(Integer.valueOf(i3)), false);
                Q0 = PhotoViewer.Q0(sr6Var.I);
            } else {
                wr6 wr6Var = (wr6) td8Var.f.get(i);
                mc8Var.f(wr6Var);
                mc8Var.getVideoInfoContainer().setVisibility(4);
                mc8Var.c(td8Var.e ? arrayList2.indexOf(wr6Var.B) : -1, hashMap.containsKey(wr6Var.B), false);
                Q0 = PhotoViewer.Q0(wr6Var.g());
            }
            imageView.getImageReceiver().v0(!Q0, true);
            mc8Var.getCheckBox().setVisibility((td8Var.U != 0 || Q0) ? 8 : 0);
            return;
        }
        if (i2 == 1) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = -1;
                layoutParams.height = td8Var.S;
                view.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        if (i2 == 2) {
            sr6 sr6Var2 = (sr6) ir6Var.e.get(i);
            xja xjaVar = (xja) view;
            xjaVar.setPhotoEntry(sr6Var2);
            xjaVar.b(hashMap.containsKey(Integer.valueOf(sr6Var2.C)), false);
            xjaVar.setTag(Integer.valueOf(i));
            return;
        }
        if (i2 == 3) {
            vpb vpbVar = (vpb) view;
            if (i < arrayList.size()) {
                vpbVar.o(R.drawable.msg_recent, (CharSequence) arrayList.get(i), false);
            } else {
                vpbVar.o(R.drawable.msg_clear_recent, ve6.M0(2131752024, null), false);
            }
        }
    }

    private final void K(yc9 yc9Var, int i) {
        PhotoViewer photoViewer = (PhotoViewer) this.e;
        Context context = (Context) this.d;
        yd8 yd8Var = (yd8) yc9Var.a;
        int M = gl.M(85.0f);
        int M2 = i != 0 ? gl.M(6.0f) : 0;
        yd8Var.f = M;
        qh2 qh2Var = yd8Var.c;
        ne0 ne0Var = yd8Var.a;
        xd8 xd8Var = yd8Var.e;
        yd8Var.h = M2;
        ((FrameLayout.LayoutParams) yd8Var.b.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) ne0Var.getLayoutParams()).rightMargin = M2;
        ((FrameLayout.LayoutParams) xd8Var.getLayoutParams()).rightMargin = M2;
        ne0Var.r();
        Object obj = photoViewer.d.u().get(photoViewer.d.d().get(i));
        if (!(obj instanceof sr6)) {
            if (obj instanceof wr6) {
                wr6 wr6Var = (wr6) obj;
                yd8Var.setTag(wr6Var);
                yd8Var.setImage(wr6Var);
                xd8Var.setVisibility(4);
                qh2Var.a.f(-1, true, false);
                qh2Var.setVisibility(0);
                return;
            }
            return;
        }
        sr6 sr6Var = (sr6) obj;
        int i2 = sr6Var.C;
        yd8Var.setTag(sr6Var);
        xd8Var.setVisibility(4);
        String str = sr6Var.c;
        if (str != null) {
            ne0Var.p(str, null, context.getResources().getDrawable(R.drawable.nophotos));
        } else if (sr6Var.I != null) {
            ne0Var.s(sr6Var.J, sr6Var.K, true);
            if (!sr6Var.b || sr6Var.d()) {
                StringBuilder l = mm9.l(i2, "thumb://", ":");
                l.append(sr6Var.I);
                ne0Var.p(l.toString(), null, context.getResources().getDrawable(R.drawable.nophotos));
            } else {
                xd8Var.setVisibility(0);
                yd8Var.d.setText(gl.h0(sr6Var.E, false, false));
                ne0Var.p("vthumb://" + i2 + ":" + sr6Var.I, null, context.getResources().getDrawable(R.drawable.nophotos));
            }
        } else {
            ne0Var.setImageResource(R.drawable.nophotos);
        }
        qh2Var.a.f(-1, true, false);
        qh2Var.setVisibility(0);
    }

    private final void L(yc9 yc9Var, int i) {
        int i2;
        int i3;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        ArrayList arrayList = proxyListActivity.F;
        ArrayList arrayList2 = proxyListActivity.G;
        int i4 = yc9Var.f;
        View view = yc9Var.a;
        switch (i4) {
            case 1:
                trb trbVar = (trb) view;
                aub.X(trbVar.getTextView(), ctb.G6, null);
                i2 = proxyListActivity.proxyAddRow;
                if (i == i2) {
                    trbVar.b(ve6.M0(2131754384, null), proxyListActivity.E != -1);
                    break;
                } else if (i == proxyListActivity.E) {
                    aub.X(trbVar.getTextView(), ctb.p7, null);
                    trbVar.b(ve6.M0(2131751537, null), false);
                    break;
                }
                break;
            case 2:
                mi5 mi5Var = (mi5) view;
                if (i == proxyListActivity.h) {
                    mi5Var.setText(ve6.M0(2131746324, null));
                    break;
                }
                break;
            case 3:
                zpb zpbVar = (zpb) view;
                i3 = proxyListActivity.useProxyRow;
                if (i == i3) {
                    zpbVar.f(ve6.M0(2131743430, null), proxyListActivity.d, proxyListActivity.w != -1);
                    break;
                } else if (i == proxyListActivity.w) {
                    zpbVar.f(ve6.M0(2131743432, null), vja.W0, true);
                    break;
                }
                break;
            case 4:
                lqb lqbVar = (lqb) view;
                if (i == proxyListActivity.y) {
                    lqbVar.setText(ve6.M0(2131746322, null));
                    break;
                }
                break;
            case 5:
                z19 z19Var = (z19) view;
                uja ujaVar = (uja) arrayList2.get(i - proxyListActivity.n);
                z19Var.setProxy(ujaVar);
                z19Var.setChecked(vja.x1 == ujaVar);
                boolean contains = arrayList.contains(arrayList2.get(i - proxyListActivity.n));
                z19Var.h = contains;
                z19Var.f.a(contains, false);
                z19Var.a(!arrayList.isEmpty(), false);
                break;
            case 6:
                if (i == proxyListActivity.x) {
                    yra yraVar = (yra) view;
                    ArrayList arrayList3 = new ArrayList(a29.d);
                    String[] strArr = new String[arrayList3.size()];
                    for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                        strArr[i5] = ve6.a0(null, null, 2131746321, arrayList3.get(i5));
                    }
                    yraVar.setCallback(new ze8((byte) 10));
                    yraVar.b(vja.X0, null, strArr);
                    break;
                }
                break;
        }
    }

    private final void M(yc9 yc9Var, int i) {
        TextView textView;
        dpa dpaVar = (dpa) this.e;
        int i2 = yc9Var.f;
        if (i2 == 0) {
            ((apa) yc9Var.a).setDialog(dpa.y0(i - 1));
        } else {
            if (i2 != 1 || (textView = dpaVar.k1) == null) {
                return;
            }
            textView.setText(ve6.a0("SharingLiveLocationTitle", null, 2131745112, ve6.G(pg6.g(), "Chats", new Object[0])));
        }
    }

    private final void N(yc9 yc9Var, int i) {
        bkb bkbVar = (bkb) yc9Var.a;
        ckb ckbVar = (ckb) this.d;
        ArrayList arrayList = ckbVar.x;
        String str = arrayList == null ? null : ((kv6) arrayList.get(i)).a;
        int direction = ckbVar.getDirection();
        int i2 = bkb.h;
        bkbVar.a = str;
        if (str == null || !str.startsWith("animated_")) {
            bkbVar.setImageDrawable(zw3.f(str));
        } else {
            try {
                long parseLong = Long.parseLong(str.substring(9));
                Drawable drawable = bkbVar.b;
                if (!(drawable instanceof vl) || ((vl) drawable).h() != parseLong) {
                    bkbVar.setImageDrawable(vl.m(bgc.t0, parseLong, null, bkbVar.f.d()));
                }
            } catch (Exception unused) {
                bkbVar.setImageDrawable(null);
            }
        }
        if (bkbVar.d != direction) {
            bkbVar.d = direction;
            bkbVar.requestLayout();
        }
    }

    private final void O(yc9 yc9Var, int i) {
        ArrayList arrayList = (ArrayList) this.e;
        if (yc9Var.f == 0) {
            tg3 tg3Var = (tg3) yc9Var.a;
            tg3Var.t2 = i != arrayList.size() - 1;
            tg3Var.setDialog((og3) arrayList.get(i));
        }
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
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
                int b2 = yc9Var.b();
                if (b2 != 1) {
                    i = ((e) ((du9) obj)).currentAccount;
                    if (!MediaController.v0(i) || b2 != 2) {
                    }
                }
                break;
            case 1:
                int b3 = yc9Var.b();
                b82 b82Var = (b82) obj;
                if (b3 == b82Var.G0 || b3 == b82Var.S0 || b3 == b82Var.N0 || b3 == b82Var.R0 || b3 == b82Var.O0 || b3 == b82Var.T0 || b3 == b82Var.P0 || b3 == b82Var.Q0 || b3 == b82Var.U0 || b3 == b82Var.V0 || b3 == b82Var.Z0.b || b3 == b82Var.Y0.b || b3 == b82Var.X0) {
                    break;
                }
                break;
            case 2:
                int b4 = yc9Var.b();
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
                int b5 = yc9Var.b();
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
                if (yo8.G(3)[yc9Var.f] == 1) {
                    break;
                }
                break;
            case 7:
                int b6 = yc9Var.b();
                bl6 bl6Var = (bl6) obj;
                if (b6 == bl6Var.c || b6 == bl6Var.d || b6 == bl6Var.e || b6 == bl6Var.f || b6 == bl6Var.h || b6 == bl6Var.r) {
                    break;
                }
                break;
            case 8:
                int b7 = yc9Var.b();
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                if (b7 != notificationsSettingsActivity.y && b7 != notificationsSettingsActivity.E && b7 != notificationsSettingsActivity.F && b7 != notificationsSettingsActivity.L && b7 != notificationsSettingsActivity.N && b7 != notificationsSettingsActivity.T && b7 != notificationsSettingsActivity.O && b7 != notificationsSettingsActivity.M && b7 != notificationsSettingsActivity.S && b7 != notificationsSettingsActivity.G && b7 != notificationsSettingsActivity.H && b7 != notificationsSettingsActivity.P && b7 != notificationsSettingsActivity.r && b7 != notificationsSettingsActivity.s && b7 != notificationsSettingsActivity.U && b7 != notificationsSettingsActivity.K) {
                    break;
                }
                break;
            case 9:
                int b8 = yc9Var.b();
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
                td8 td8Var = (td8) obj;
                if (td8Var.K == null) {
                    if (TextUtils.isEmpty(td8Var.w)) {
                        if (yc9Var.f != 3) {
                        }
                    } else if (yc9Var.b() >= td8Var.f.size()) {
                    }
                }
                break;
            case 14:
                int b9 = yc9Var.b();
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                i17 = proxyListActivity.useProxyRow;
                if (b9 != i17 && b9 != proxyListActivity.w) {
                    i18 = proxyListActivity.proxyAddRow;
                    if (b9 != i18 && b9 != proxyListActivity.E && (b9 < proxyListActivity.n || b9 >= proxyListActivity.r)) {
                    }
                }
                break;
            case 15:
                if (yc9Var.f == 0) {
                    break;
                }
                break;
            case 17:
                if (yc9Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        kqa kqaVar;
        kqa kqaVar2;
        kqa kqaVar3;
        kqa kqaVar4;
        ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
        int size = proxyListActivity.F.size();
        kqaVar = ((e) proxyListActivity).simpleActionBar;
        boolean N = kqaVar.N();
        if (size <= 0) {
            if (N) {
                kqaVar2 = ((e) proxyListActivity).simpleActionBar;
                kqaVar2.M();
                int i = proxyListActivity.n;
                n(i, proxyListActivity.r - i, 2);
                return;
            }
            return;
        }
        kqaVar3 = ((e) proxyListActivity).simpleActionBar;
        kqaVar3.Z(size, N);
        if (N) {
            return;
        }
        kqaVar4 = ((e) proxyListActivity).simpleActionBar;
        kqaVar4.g0();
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
        uja ujaVar = (uja) proxyListActivity.G.get(i - i2);
        if (arrayList.contains(ujaVar)) {
            arrayList.remove(ujaVar);
        } else {
            arrayList.add(ujaVar);
        }
        h(i, 1);
        E();
    }

    @Override // bc9
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return 4;
            case 1:
                return ((b82) obj).c1;
            case 2:
                return ((DataAutoDownloadActivity) obj).y;
            case 3:
                return ((DataSettingsActivity) obj).U;
            case 4:
                return ((gi4) obj).h.size();
            case 5:
                int size = ((cj4) obj).q1.size();
                return size < 10 ? size + 1 : size;
            case 6:
                return ((kn4) obj).F.size();
            case 7:
                return ((bl6) obj).w;
            case 8:
                return ((NotificationsSettingsActivity) obj).V;
            case 9:
                return ((PasscodeActivity) obj).Q;
            case 10:
                if (((fc8) obj).d != null) {
                    return (int) Math.ceil(r4.size() / r2.n);
                }
                return 0;
            case 11:
                return ((ld8) obj).G;
            case 12:
                td8 td8Var = (td8) obj;
                ArrayList arrayList = td8Var.n;
                ArrayList arrayList2 = td8Var.f;
                ir6 ir6Var = td8Var.K;
                if (ir6Var != null) {
                    return ir6Var.e.size();
                }
                if (!arrayList2.isEmpty()) {
                    return arrayList2.size() + (!td8Var.s ? 1 : 0);
                }
                if (!TextUtils.isEmpty(td8Var.w) || arrayList.isEmpty()) {
                    return 0;
                }
                return arrayList.size() + 2;
            case 13:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                qh8 qh8Var = photoViewer.d;
                if (qh8Var == null || qh8Var.d() == null) {
                    return 0;
                }
                return photoViewer.d.d().size();
            case 14:
                return ((ProxyListActivity) obj).e;
            case 15:
                return pg6.g() + 1;
            case 16:
                ArrayList arrayList3 = ((ckb) this.d).x;
                if (arrayList3 != null) {
                    return arrayList3.size();
                }
                return 0;
            case 17:
                return ((ArrayList) obj).size();
            default:
                return ((wnc) obj).h.size();
        }
    }

    @Override // bc9
    public final long c(int i) {
        int i2;
        int i3;
        int i4;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 4:
                i2 = ((gi4) obj).m0.get(i);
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
                return ((uja) proxyListActivity.G.get(i - r2)).hashCode();
            case 16:
                if (((ckb) this.d).x == null) {
                    return 0L;
                }
                return ((kv6) r2.get(i)).a.hashCode();
            case 18:
                i2 = ((tnc) ((wnc) obj).h.get(i)).a;
                break;
            default:
                return super.c(i);
        }
        return i2;
    }

    @Override // bc9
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
                b82 b82Var = (b82) obj;
                if (i == b82Var.N0 || i == b82Var.R0 || i == b82Var.S0 || i == b82Var.O0 || i == b82Var.P0 || i == b82Var.Q0 || i == b82Var.T0 || i == b82Var.Y0.b || i == b82Var.Z0.b) {
                    return 10;
                }
                if (i == b82Var.x0 || i == b82Var.E0 || i == b82Var.I0 || i == b82Var.A0) {
                    return 0;
                }
                if (i == b82Var.D0) {
                    return 1;
                }
                if (i == b82Var.H0 || i == b82Var.J0 || i == b82Var.C0 || i == b82Var.W0) {
                    return 2;
                }
                if (i == b82Var.G0 || i == b82Var.U0 || i == b82Var.X0) {
                    return 3;
                }
                if (i == b82Var.y0) {
                    return 4;
                }
                if (i == b82Var.z0) {
                    return 11;
                }
                if (i == b82Var.B0) {
                    return 7;
                }
                if (i == b82Var.K0 || i == b82Var.L0 || i == b82Var.V0) {
                    return 6;
                }
                if (i == b82Var.M0) {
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
                return yo8.F(((cn4) ((kn4) obj).F.get(i)).b);
            case 7:
                bl6 bl6Var = (bl6) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == bl6Var.c || i == bl6Var.d || i == bl6Var.e || i == bl6Var.f || i == bl6Var.h) {
                    return 1;
                }
                if (i == bl6Var.n) {
                    return 2;
                }
                return i == bl6Var.r ? 3 : 4;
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
                ld8 ld8Var = (ld8) obj;
                return (i == ld8Var.E || i == ld8Var.F) ? 1 : 0;
            case 12:
                td8 td8Var = (td8) obj;
                ArrayList arrayList = td8Var.f;
                if (td8Var.Z) {
                    return 2;
                }
                if (td8Var.K == null) {
                    if (arrayList.isEmpty()) {
                        return i != td8Var.n.size() ? 3 : 4;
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
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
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
        sr3 o;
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
        sr3 o2;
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
        vpb vpbVar;
        int i33;
        vnc vncVar;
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
                i2 = ((e) ((du9) obj2)).currentAccount;
                boolean v0 = MediaController.v0(i2);
                int i36 = yc9Var.f;
                View view = yc9Var.a;
                if (i36 == 0) {
                    ((mi5) view).setText(ve6.M0(2131753909, null));
                    break;
                } else if (i36 == 1) {
                    ((zpb) view).f(ve6.M0(2131753903, null), v0, false);
                    break;
                } else if (i36 == 2) {
                    trb trbVar = (trb) view;
                    trbVar.setEnabled(v0);
                    trbVar.c(ve6.M0(2131753907, null), ve6.M0(((o30) knd.c.a()) == o30.b ? 2131753905 : 2131753906, null), false, false);
                    break;
                } else {
                    ((lqb) view).setText(ve6.M0(2131753908, null));
                    break;
                }
            case 1:
                Context context = (Context) obj;
                b82 b82Var = (b82) obj2;
                boolean z8 = b82Var.q0;
                fic ficVar = b82Var.Y0;
                fic ficVar2 = b82Var.Z0;
                ysb ysbVar = b82Var.c;
                boolean z9 = b82Var.J;
                int i37 = yc9Var.f;
                View view2 = yc9Var.a;
                if (i37 != 0) {
                    if (i37 != 6) {
                        if (i37 != 2) {
                            if (i37 != 3) {
                                if (i37 != 9) {
                                    if (i37 == 10) {
                                        mm8 mm8Var = (mm8) view2;
                                        mm8Var.setDivider(false);
                                        if (i == b82Var.N0) {
                                            mm8Var.a(ve6.M0(2131746843, null), ve6.M0(2131746842, null), po5.c, R.drawable.filled_poll_view_24, !b82Var.m0);
                                        } else {
                                            if (i == b82Var.R0) {
                                                mm8Var.a(ve6.M0(2131746868, null), ve6.M0(2131746867, null), po5.f, R.drawable.filled_poll_multiple_24, b82Var.n0);
                                            } else if (i == b82Var.P0) {
                                                mm8Var.a(ve6.M0(2131746866, null), ve6.M0(2131746865, null), po5.w, R.drawable.filled_poll_revote_24, b82Var.g0);
                                            } else if (i == b82Var.O0) {
                                                mm8Var.a(ve6.M0(2131746870, null), ve6.M0(2131746869, null), po5.s, R.drawable.filled_poll_add_24, b82Var.i0);
                                            } else if (i == b82Var.Q0) {
                                                mm8Var.a(ve6.M0(2131746841, null), ve6.M0(2131746840, null), po5.h, R.drawable.filled_poll_shuffle_24, b82Var.h0);
                                            } else if (i == b82Var.S0) {
                                                mm8Var.a(ve6.M0(2131746845, null), ve6.M0(2131746844, null), po5.n, R.drawable.filled_poll_correct_24, b82Var.o0);
                                            } else if (i == ficVar2.b) {
                                                mm8Var.a(ve6.M0(2131746856, null), ve6.M0(2131746855, null), po5.e, R.drawable.filled_location, ficVar2.a);
                                            } else if (i == ficVar.b) {
                                                mm8Var.a(ve6.M0(2131746848, null), ve6.M0(2131746847, null), po5.d, R.drawable.msg_folders_groups, ficVar.a);
                                            } else if (i == b82Var.T0) {
                                                mm8Var.a(ve6.M0(2131746854, null), ve6.M0(2131746853, null), po5.r, R.drawable.filled_poll_deadline_24, (b82Var.j0 == 0 && b82Var.k0 == 0) ? false : true);
                                                mm8Var = mm8Var;
                                                mm8Var.setDivider((b82Var.j0 == 0 && b82Var.k0 == 0) ? false : true);
                                            }
                                            mm8Var = mm8Var;
                                        }
                                        if (i == b82Var.S0) {
                                            mm8Var.getCheckBox().a.a(z8, false);
                                            break;
                                        } else if (i == b82Var.O0) {
                                            Switch checkBox = mm8Var.getCheckBox();
                                            if (!b82Var.o0 && !b82Var.m0) {
                                                z7 = false;
                                            }
                                            checkBox.a.a(z7, false);
                                            break;
                                        } else {
                                            mm8Var.getCheckBox().a.a(false, false);
                                            break;
                                        }
                                    }
                                } else {
                                    view2.requestLayout();
                                    break;
                                }
                            } else {
                                vpb vpbVar2 = (vpb) view2;
                                if (i == b82Var.X0) {
                                    String M04 = ve6.M0(2131746864, null);
                                    ArrayList arrayList = b82Var.b1;
                                    if (arrayList.isEmpty()) {
                                        G = ve6.M0(2131745531, null);
                                        z = false;
                                    } else if (arrayList.size() == 1) {
                                        z = false;
                                        G = ve6.i0(2131750473, (String) arrayList.get(0));
                                    } else {
                                        z = false;
                                        G = ve6.G(arrayList.size(), "PollV2AllowedCountriesListManyP", new Object[0]);
                                    }
                                    vpbVar2.q(M04, G, z, true);
                                    break;
                                } else if (i == b82Var.U0) {
                                    b82Var.i0(vpbVar2, false);
                                    break;
                                } else {
                                    vpbVar2.g(-1, ctb.Zl);
                                    Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                                    int v02 = ctb.v0(ctb.N6, ysbVar);
                                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                                    drawable.setColorFilter(new PorterDuffColorFilter(v02, mode));
                                    drawable2.setColorFilter(new PorterDuffColorFilter(ctb.v0(ctb.k7, ysbVar), mode));
                                    b82Var.A1 = drawable;
                                    b82Var.B1 = drawable2;
                                    vpbVar2.p(ve6.M0(z9 ? 2131743713 : 2131754464, null), new co2(drawable, drawable2), false);
                                    vpbVar2.x = 20;
                                    vpbVar2.s = 58;
                                    break;
                                }
                            }
                        } else {
                            lqb lqbVar = (lqb) view2;
                            lqbVar.setFixedSize(0);
                            new co2(new ColorDrawable(ctb.v0(ctb.a7, ysbVar)), ctb.W0(context, R.drawable.greydivider_bottom, ctb.b7)).x = true;
                            if (i == b82Var.C0) {
                                lqbVar.setText(ve6.M0(2131754465, null));
                                break;
                            } else if (i == b82Var.J0) {
                                lqbVar.setFixedSize(12);
                                lqbVar.setText(null);
                                break;
                            } else {
                                int i38 = b82Var.V - b82Var.b0;
                                if (i38 <= 0) {
                                    lqbVar.setText(ve6.M0(z9 ? 2131743753 : 2131754462, null));
                                    break;
                                } else if (z9) {
                                    lqbVar.setText(ve6.H(',', "TodoNewTaskInfo", i38));
                                    break;
                                } else if (i == b82Var.W0) {
                                    lqbVar.setText(ve6.M0(2131746857, null));
                                    break;
                                } else {
                                    lqbVar.setText(ve6.a0(null, null, 2131754463, ve6.G(i38, "Option", new Object[0])));
                                    break;
                                }
                            }
                        }
                    } else {
                        zpb zpbVar = (zpb) view2;
                        if (i == b82Var.K0) {
                            zpbVar.f(ve6.M0(2131743738, null), b82Var.r0, b82Var.L0 != -1);
                            zpbVar.e(null, true);
                            break;
                        } else if (i == b82Var.L0) {
                            zpbVar.f(ve6.M0(2131743737, null), b82Var.s0, false);
                            zpbVar.e(null, true);
                            break;
                        } else if (i == b82Var.V0) {
                            zpbVar.f(ve6.M0(2131746858, null), b82Var.l0, false);
                            zpbVar.e(null, true);
                            break;
                        }
                    }
                } else {
                    mi5 mi5Var = (mi5) view2;
                    if (i == b82Var.x0) {
                        mi5Var.getTextView().setGravity(19);
                        mi5Var.setText(ve6.M0(z9 ? 2131743699 : 2131746884, null));
                        break;
                    } else if (i == b82Var.A0) {
                        mi5Var.getTextView().setGravity(19);
                        mi5Var.setText(ve6.M0(2131754466, null));
                        break;
                    } else {
                        mi5Var.getTextView().setGravity((ve6.a0 ? 5 : 3) | 16);
                        if (i == b82Var.E0) {
                            if (z8) {
                                mi5Var.setText(ve6.M0(2131746166, null));
                                break;
                            } else {
                                mi5Var.setText(ve6.M0(z9 ? 2131743717 : 2131754231, null));
                                break;
                            }
                        } else if (i == b82Var.I0) {
                            mi5Var.setText(ve6.M0(2131745215, null));
                            break;
                        }
                    }
                }
                break;
            case 2:
                DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) obj2;
                int i39 = dataAutoDownloadActivity.f;
                sr3 sr3Var = dataAutoDownloadActivity.H;
                int i40 = yc9Var.f;
                View view3 = yc9Var.a;
                if (i40 != 0) {
                    if (i40 != 2) {
                        if (i40 != 3) {
                            if (i40 != 4) {
                                if (i40 == 5) {
                                    lqb lqbVar2 = (lqb) view3;
                                    if (i == dataAutoDownloadActivity.x) {
                                        lqbVar2.setText(ve6.M0(2131753828, null));
                                        lqbVar2.setFixedSize(0);
                                        lqbVar2.setImportantForAccessibility(1);
                                        break;
                                    } else if (i == dataAutoDownloadActivity.n) {
                                        if (dataAutoDownloadActivity.r == -1) {
                                            if (i39 == 0) {
                                                lqbVar2.setText(ve6.M0(2131753808, null));
                                            } else if (i39 == 1) {
                                                lqbVar2.setText(ve6.M0(2131753803, null));
                                            } else if (i39 == 2) {
                                                lqbVar2.setText(ve6.M0(2131753806, null));
                                            }
                                            lqbVar2.setImportantForAccessibility(1);
                                            break;
                                        } else {
                                            lqbVar2.setText(null);
                                            lqbVar2.setFixedSize(12);
                                            lqbVar2.setImportantForAccessibility(4);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                zs7 zs7Var = (zs7) view3;
                                zs7Var.setDrawLine(true);
                                i4 = dataAutoDownloadActivity.photosRow;
                                if (i == i4) {
                                    M0 = ve6.M0(2131753802, null);
                                    i7 = 1;
                                } else {
                                    i5 = dataAutoDownloadActivity.videosRow;
                                    if (i == i5) {
                                        M0 = ve6.M0(2131753791, null);
                                        i7 = 4;
                                    } else {
                                        i6 = dataAutoDownloadActivity.storiesRow;
                                        if (i == i6) {
                                            M0 = ve6.M0(2131753794, null);
                                            zs7Var.setDrawLine(false);
                                            i7 = -1;
                                        } else {
                                            M0 = ve6.M0(2131753823, null);
                                            i7 = 8;
                                        }
                                    }
                                }
                                if (i39 == 0) {
                                    i15 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = tr3.q(i15).n();
                                } else if (i39 == 1) {
                                    i9 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = tr3.q(i9).p();
                                } else {
                                    i8 = ((e) dataAutoDownloadActivity).currentAccount;
                                    o = tr3.q(i8).o();
                                }
                                long j = o.b[tr3.x(i7)];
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
                                                    sb.append(ve6.M0(2131753826, null));
                                                } else if (i41 == 1) {
                                                    sb.append(ve6.M0(2131753799, null));
                                                } else if (i41 == 2) {
                                                    sb.append(ve6.M0(2131753820, null));
                                                } else if (i41 == 3) {
                                                    sb.append(ve6.M0(2131753827, null));
                                                }
                                                i11++;
                                            }
                                            i41++;
                                        } else if (i11 == 4) {
                                            sb.setLength(0);
                                            i13 = dataAutoDownloadActivity.photosRow;
                                            if (i == i13) {
                                                sb.append(ve6.M0(2131753811, null));
                                            } else {
                                                sb.append(ve6.a0("AutoDownloadUpToOnAllChats", null, 2131753792, gl.j0(j, false, false)));
                                            }
                                        } else if (i11 == 0) {
                                            sb.append(ve6.M0(2131753813, null));
                                        } else {
                                            i12 = dataAutoDownloadActivity.photosRow;
                                            sb = i == i12 ? new StringBuilder(ve6.a0("AutoDownloadOnFor", null, 2131753810, sb.toString())) : new StringBuilder(ve6.a0("AutoDownloadOnUpToFor", null, 2131753805, gl.j0(j, false, false), sb.toString()));
                                        }
                                    }
                                } else if (o.e) {
                                    sb = new StringBuilder(ve6.a0("AutoDownloadOn", null, 2131753812, sb.toString()));
                                    i11 = 1;
                                } else {
                                    sb = new StringBuilder(ve6.a0("AutoDownloadOff", null, 2131753813, sb.toString()));
                                    i11 = 0;
                                }
                                if (dataAutoDownloadActivity.h) {
                                    zs7Var.setChecked(i11 != 0);
                                }
                                boolean z10 = i11 != 0;
                                i14 = dataAutoDownloadActivity.storiesRow;
                                zs7Var.b(M0, sb, 0, z10, 0, true, i != i14, false);
                                break;
                            }
                        } else {
                            dataAutoDownloadActivity.q0((yra) view3);
                            break;
                        }
                    } else {
                        mi5 mi5Var2 = (mi5) view3;
                        if (i == dataAutoDownloadActivity.r) {
                            mi5Var2.setText(ve6.M0(2131753824, null));
                            break;
                        } else if (i == dataAutoDownloadActivity.w) {
                            mi5Var2.setText(ve6.M0(2131753793, null));
                            break;
                        }
                    }
                } else {
                    zpb zpbVar2 = (zpb) view3;
                    i3 = dataAutoDownloadActivity.autoDownloadRow;
                    if (i == i3) {
                        zpbVar2.setDrawCheckRipple(true);
                        zpbVar2.f(ve6.M0(2131753815, null), sr3Var.g, false);
                        zpbVar2.setTag(Integer.valueOf(sr3Var.g ? ctb.f6 : ctb.e6));
                        aub.h(sr3Var.g ? ctb.f6 : ctb.e6, null, zpbVar2);
                        break;
                    }
                }
                break;
            case 3:
                DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj2;
                int i42 = yc9Var.f;
                View view4 = yc9Var.a;
                switch (i42) {
                    case 1:
                        trb trbVar2 = (trb) view4;
                        trbVar2.setCanDisable(false);
                        aub.X(trbVar2.getTextView(), ctb.G6, null);
                        i16 = dataSettingsActivity.useLessDataForCallsRow;
                        if (i == i16) {
                            trbVar2.setIcon(0);
                            int i43 = fg7.e1().getInt("VoipDataSaving", dqc.c());
                            trbVar2.c(ve6.M0(2131742873, null), i43 != 0 ? i43 != 1 ? i43 != 2 ? i43 != 3 ? null : ve6.M0(2131743440, null) : ve6.M0(2131743443, null) : ve6.M0(2131743441, null) : ve6.M0(2131743442, null), dataSettingsActivity.V, true);
                            dataSettingsActivity.V = false;
                            break;
                        } else {
                            i17 = dataSettingsActivity.proxyRow;
                            if (i == i17) {
                                trbVar2.setIcon(0);
                                trbVar2.b(ve6.M0(2131746320, null), false);
                                break;
                            } else {
                                i18 = dataSettingsActivity.resetDownloadRow;
                                if (i == i18) {
                                    trbVar2.setIcon(0);
                                    trbVar2.setCanDisable(true);
                                    aub.X(trbVar2.getTextView(), ctb.p7, null);
                                    trbVar2.b(ve6.M0(2131745830, null), false);
                                    break;
                                } else {
                                    i19 = dataSettingsActivity.clearDraftsRow;
                                    if (i == i19) {
                                        trbVar2.setIcon(0);
                                        trbVar2.b(ve6.M0(2131746562, null), false);
                                        break;
                                    }
                                }
                            }
                        }
                        break;
                    case 2:
                        mi5 mi5Var3 = (mi5) view4;
                        if (i == dataSettingsActivity.d) {
                            mi5Var3.setText(ve6.M0(2131753752, null));
                            break;
                        } else if (i == 0) {
                            mi5Var3.setText(ve6.M0(2131751633, null));
                            break;
                        } else if (i == dataSettingsActivity.N) {
                            mi5Var3.setText(ve6.M0(2131752569, null));
                            break;
                        } else if (i == dataSettingsActivity.P) {
                            mi5Var3.setText(ve6.M0(2131746330, null));
                            break;
                        } else if (i == dataSettingsActivity.y) {
                            mi5Var3.setText(ve6.M0(2131744083, null));
                            break;
                        } else if (i == dataSettingsActivity.J) {
                            mi5Var3.setText(ve6.M0(2131753749, null));
                            break;
                        } else if (i == dataSettingsActivity.S) {
                            mi5Var3.setText(ve6.M0(2131745638, null));
                            break;
                        }
                        break;
                    case 3:
                        zpb zpbVar3 = (zpb) view4;
                        if (i == dataSettingsActivity.E) {
                            zpbVar3.f(ve6.M0(2131751101, null), vja.x0, dataSettingsActivity.G != -1);
                            break;
                        } else if (i != dataSettingsActivity.F) {
                            if (i == dataSettingsActivity.H) {
                                zpbVar3.f("(beta only) Show MKV as Video", vja.z0, true);
                                break;
                            } else if (i == dataSettingsActivity.G) {
                                zpbVar3.f("(beta only) Stream All Videos", vja.y0, false);
                                break;
                            } else if (i == dataSettingsActivity.K) {
                                String M05 = ve6.M0(2131753750, null);
                                boolean z11 = vja.a;
                                zpbVar3.f(M05, mb6.e(2048), true);
                                break;
                            } else if (i == dataSettingsActivity.L) {
                                String M06 = ve6.M0(2131753748, null);
                                boolean z12 = vja.a;
                                zpbVar3.f(M06, mb6.e(1024), false);
                                break;
                            }
                        }
                        break;
                    case 4:
                        lqb lqbVar3 = (lqb) view4;
                        if (i == dataSettingsActivity.I) {
                            lqbVar3.setText(ve6.M0(2131751115, null));
                            break;
                        }
                        break;
                    case 5:
                        zs7 zs7Var2 = (zs7) view4;
                        i20 = dataSettingsActivity.saveToGalleryPeerRow;
                        if (i == i20) {
                            M03 = ve6.M0(2131745639, null);
                            dy9 dy9Var = b4f.a;
                            i32 = ((e) dataSettingsActivity).currentAccount;
                            c = dy9Var.c(i32);
                            a = b4f.a.a();
                        } else {
                            i21 = dataSettingsActivity.saveToGalleryGroupsRow;
                            if (i == i21) {
                                M03 = ve6.M0(2131745646, null);
                                dy9 dy9Var2 = b4f.b;
                                i31 = ((e) dataSettingsActivity).currentAccount;
                                c = dy9Var2.c(i31);
                                a = b4f.b.a();
                            } else {
                                i22 = dataSettingsActivity.saveToGalleryChannelsRow;
                                if (i == i22) {
                                    M03 = ve6.M0(2131745648, null);
                                    dy9 dy9Var3 = b4f.c;
                                    i30 = ((e) dataSettingsActivity).currentAccount;
                                    c = dy9Var3.c(i30);
                                    z3 = b4f.c.a();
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
                                                    sb2.append(ve6.M0(2131747920, null));
                                                } else {
                                                    if (z13) {
                                                        sb2.append(ve6.M0(2131753801, null));
                                                    }
                                                    if (z14) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(ve6.M0(2131753790, null));
                                                        sb2.append(String.format(" (%1$s)", gl.j0(jArr[1], true, false)));
                                                    }
                                                    if (z15) {
                                                        if (sb2.length() > 0) {
                                                            sb2.append(", ");
                                                        }
                                                        sb2.append(ve6.M0(2131753822, null));
                                                        sb2.append(String.format(" (%1$s)", gl.j0(jArr[tr3.x(8)], true, false)));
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
                                    zs7Var2.setAnimationsEnabled(true);
                                    zs7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    break;
                                } else {
                                    if (i == dataSettingsActivity.e) {
                                        M02 = ve6.M0(2131742434, null);
                                        i28 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = tr3.q(i28).N.g;
                                        i29 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = tr3.q(i29).n();
                                    } else if (i == dataSettingsActivity.h) {
                                        M02 = ve6.M0(2131742436, null);
                                        i26 = ((e) dataSettingsActivity).currentAccount;
                                        z4 = tr3.q(i26).O.g;
                                        i27 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = tr3.q(i27).p();
                                    } else {
                                        M02 = ve6.M0(2131742435, null);
                                        i23 = ((e) dataSettingsActivity).currentAccount;
                                        boolean z17 = tr3.q(i23).P.g;
                                        i24 = ((e) dataSettingsActivity).currentAccount;
                                        o2 = tr3.q(i24).o();
                                        i25 = dataSettingsActivity.resetDownloadRow;
                                        z2 = i25 >= 0;
                                        z3 = z17;
                                        str = M02;
                                        charSequence = null;
                                        if (o2 == null) {
                                        }
                                        zs7Var2.setAnimationsEnabled(true);
                                        zs7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                                    }
                                    z3 = z4;
                                    z2 = true;
                                    str = M02;
                                    charSequence = null;
                                    if (o2 == null) {
                                    }
                                    zs7Var2.setAnimationsEnabled(true);
                                    zs7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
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
                        zs7Var2.setAnimationsEnabled(true);
                        zs7Var2.b(str, charSequence2, 0, z3, 0, true, z2, false);
                        break;
                    case 6:
                        vpb vpbVar3 = (vpb) view4;
                        if (i == dataSettingsActivity.s) {
                            if (dataSettingsActivity.X) {
                                vpbVar3.r(ve6.M0(2131744465, null), "", false, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                vpbVar = vpbVar3;
                                vpbVar.h(45, true, dataSettingsActivity.W);
                            } else {
                                vpbVar = vpbVar3;
                                String M07 = ve6.M0(2131744465, null);
                                long j2 = dataSettingsActivity.Y;
                                vpbVar.r(M07, j2 <= 0 ? "" : gl.j0(j2, false, false), true, R.drawable.msg_filled_storageusage, -11565578, -13276952, false);
                                vpbVar.h(45, false, dataSettingsActivity.W);
                            }
                            dataSettingsActivity.W = false;
                        } else {
                            vpbVar = vpbVar3;
                            if (i == dataSettingsActivity.w) {
                                i33 = ((e) dataSettingsActivity).currentAccount;
                                z6b c4 = z6b.c(i33);
                                vpbVar.r(ve6.M0(2131748044, null), gl.j0(c4.e(2, 6) + c4.e(1, 6) + c4.e(0, 6) + c4.d(2, 6) + c4.d(1, 6) + c4.d(0, 6), false, false), true, R.drawable.msg_filled_datausage, -11154873, -14175180, false);
                            } else {
                                if (i == dataSettingsActivity.n) {
                                    String absolutePath = ((File) dataSettingsActivity.c.get(0)).getAbsolutePath();
                                    if (!TextUtils.isEmpty(vja.e0)) {
                                        int size = dataSettingsActivity.c.size();
                                        while (true) {
                                            if (i35 < size) {
                                                String absolutePath2 = ((File) dataSettingsActivity.c.get(i35)).getAbsolutePath();
                                                if (absolutePath2.startsWith(vja.e0)) {
                                                    absolutePath = absolutePath2;
                                                } else {
                                                    i35++;
                                                }
                                            }
                                        }
                                    }
                                    vpbVar.r(ve6.M0(2131744469, null), ve6.M0((absolutePath == null || absolutePath.contains("/storage/emulated/")) ? 2131748934 : 2131745560, null), true, R.drawable.msg_filled_sdcard, -1007845, -1996271, false);
                                }
                                vpbVar = vpbVar;
                            }
                        }
                        vpbVar.setOffsetFromImage(64);
                        break;
                }
            case 4:
                ei4 ei4Var = (ei4) yc9Var.a;
                int id = ei4Var.b != null ? ei4Var.getId() : -1;
                ci4 ci4Var = (ci4) ((gi4) obj2).h.get(i);
                ei4Var.b = ci4Var;
                ei4Var.e = i;
                ei4Var.setContentDescription(ci4Var.b);
                ei4Var.requestLayout();
                boolean z18 = ei4Var.n;
                ci4 ci4Var2 = ei4Var.b;
                if (z18 != (ci4Var2 != null && ci4Var2.g)) {
                    gm.release(ei4Var, ei4Var.r);
                    gm.release(ei4Var, ei4Var.P);
                    gm.release(ei4Var, ei4Var.R);
                    gm.release(ei4Var, ei4Var.T);
                    if (ei4Var.m0) {
                        ei4Var.r = gm.update(ei4Var.b.g ? 26 : 0, ei4Var, ei4Var.r, ei4Var.s);
                        ei4Var.P = gm.update(ei4Var.b.g ? 26 : 0, ei4Var, ei4Var.P, ei4Var.Q);
                        ei4Var.R = gm.update(ei4Var.b.g ? 26 : 0, ei4Var, ei4Var.R, ei4Var.S);
                        ei4Var.T = gm.update(ei4Var.b.g ? 26 : 0, ei4Var, ei4Var.T, ei4Var.U);
                    }
                    ei4Var.n = ei4Var.b.g;
                }
                if (id != ei4Var.getId()) {
                    ei4Var.l0 = ei4Var.b.f ? 1.0f : 0.0f;
                    break;
                }
                break;
            case 5:
                Activity activity = (Activity) obj;
                sx0 sx0Var = (sx0) yc9Var.a;
                cj4 cj4Var = (cj4) obj2;
                ArrayList arrayList2 = cj4Var.r1;
                ArrayList arrayList3 = cj4Var.q1;
                if (i < arrayList3.size()) {
                    aub.s(sx0Var.getImageView(), ctb.J5, null, PorterDuff.Mode.MULTIPLY);
                    lf7 lf7Var = (lf7) arrayList3.get(i);
                    aub.X(sx0Var.getTextView(), ctb.j5, null);
                    int i46 = lf7Var.g;
                    int i47 = fg7.t5;
                    int i48 = i46 & 31;
                    sx0Var.a(a87.A5(zw3.m(lf7Var.b, sx0Var.getTextView().getPaint().getFontMetricsInt(), false, null, 0), lf7Var.c, sx0Var.getTextView().getPaint().getFontMetricsInt(), false), 0, new qp4(cj4Var.getContext(), i48 == 3 ? R.drawable.msg_openprofile : ((i46 & 64) == 0 || i48 != 31) ? i48 == 8 ? R.drawable.msg_channel : i48 == 4 ? R.drawable.msg_groups : i48 == 1 ? R.drawable.msg_contacts : i48 == 16 ? R.drawable.msg_bots : R.drawable.msg_folders : R.drawable.msg_markunread, lf7Var.m), false);
                    sx0Var.getTextView().setEmojiColor(ctb.v0(ctb.Fi, cj4Var.H0));
                    for (int i49 = 0; i49 < arrayList2.size(); i49++) {
                        if (!lf7Var.a(k5.a(cj4Var.a), ((Long) arrayList2.get(i49)).longValue())) {
                            z7 = false;
                        }
                    }
                    sx0Var.setChecked(z7);
                    break;
                } else {
                    sx0Var.getImageView().setColorFilter((ColorFilter) null);
                    Drawable drawable3 = activity.getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable4 = activity.getResources().getDrawable(R.drawable.poll_add_plus);
                    ImageView imageView = sx0Var.getImageView();
                    int i50 = ctb.N6;
                    PorterDuff.Mode mode2 = PorterDuff.Mode.MULTIPLY;
                    aub.x(imageView, drawable3, i50, null, mode2);
                    aub.x(sx0Var.getImageView(), drawable4, ctb.k7, null, mode2);
                    co2 co2Var = new co2(drawable3, drawable4);
                    aub.X(sx0Var.getTextView(), ctb.q6, null);
                    sx0Var.a(ve6.M0(2131751673, null), 0, co2Var, false);
                    break;
                }
                break;
            case 6:
                View view5 = yc9Var.a;
                cn4 cn4Var = (cn4) ((kn4) obj2).F.get(i);
                int i51 = cn4Var.b;
                qn qnVar = cn4Var.f;
                String str2 = cn4Var.a;
                int F = yo8.F(i51);
                if (F != 0) {
                    if (F != 1) {
                        if (F == 2) {
                            jn4 jn4Var = (jn4) view5;
                            jn4Var.f = str2.toString();
                            jn4Var.d = ((Float) qnVar.get(null)).floatValue();
                            jn4Var.b = cn4Var.d;
                            jn4Var.c = cn4Var.e;
                            jn4Var.e = qnVar;
                            jn4Var.invalidate();
                            break;
                        }
                    } else {
                        mi5 mi5Var4 = (mi5) view5;
                        mi5Var4.setTextColor(ctb.w0(null, ctb.L6, false));
                        mi5Var4.setText(str2);
                        break;
                    }
                } else {
                    ad adVar = (ad) view5;
                    adVar.setTextColor(ctb.w0(null, ctb.j5, false));
                    adVar.a(0, str2);
                    break;
                }
                break;
            case 7:
                bl6 bl6Var = (bl6) obj2;
                int i52 = yc9Var.f;
                View view6 = yc9Var.a;
                if (i52 != 0) {
                    if (i52 != 1) {
                        if (i52 != 3) {
                            if (i52 == 4) {
                                lqb lqbVar4 = (lqb) view6;
                                if (i == bl6Var.s) {
                                    lqbVar4.setText(ve6.M0(2131748488, null));
                                    break;
                                }
                            }
                        } else {
                            trb trbVar3 = (trb) view6;
                            if (i == bl6Var.r) {
                                aub.X(trbVar3.getTextView(), ctb.p7, null);
                                trbVar3.b(ve6.M0(2131748487, null), false);
                                break;
                            }
                        }
                    } else {
                        gqb gqbVar = (gqb) view6;
                        if (i == bl6Var.c) {
                            gqbVar.b(R.drawable.msg_contact_add, ve6.M0(2131754461, null), ve6.M0(2131754460, null), true);
                            break;
                        } else if (i == bl6Var.d) {
                            gqbVar.b(R.drawable.msg_permissions, ve6.M0(2131745241, null), ve6.M0(2131745240, null), true);
                            break;
                        } else if (i == bl6Var.e) {
                            gqbVar.b(R.drawable.msg_clearcache, ve6.M0(2131752055, null), ve6.M0(2131752051, null), true);
                            break;
                        } else if (i == bl6Var.f) {
                            gqbVar.b(R.drawable.msg_newphone, ve6.M0(2131752510, null), ve6.M0(2131752509, null), true);
                            break;
                        } else if (i == bl6Var.h) {
                            gqbVar.b(R.drawable.msg_help, ve6.M0(2131751740, null), ve6.M0(2131751739, null), false);
                            break;
                        }
                    }
                } else {
                    mi5 mi5Var5 = (mi5) view6;
                    if (i == 0) {
                        mi5Var5.setText(ve6.M0(2131754255, null));
                        break;
                    }
                }
                break;
            case 8:
                G(yc9Var, i);
                break;
            case 9:
                H(yc9Var, i);
                break;
            case 10:
                wd8 wd8Var = (wd8) yc9Var.a;
                fc8 fc8Var = (fc8) obj2;
                wd8Var.setAlbumsCount(fc8Var.n);
                while (true) {
                    byte b2 = fc8Var.n;
                    if (i34 >= b2) {
                        wd8Var.requestLayout();
                        break;
                    } else {
                        int i53 = (b2 * i) + i34;
                        if (i53 < fc8Var.d.size()) {
                            wd8Var.a(i34, (ir6) fc8Var.d.get(i53));
                        } else {
                            wd8Var.a(i34, null);
                        }
                        i34++;
                    }
                }
            case 11:
                I(yc9Var, i);
                break;
            case 12:
                J(yc9Var, i);
                break;
            case 13:
                K(yc9Var, i);
                break;
            case 14:
                L(yc9Var, i);
                break;
            case 15:
                M(yc9Var, i);
                break;
            case 16:
                N(yc9Var, i);
                break;
            case 17:
                O(yc9Var, i);
                break;
            default:
                unc uncVar = (unc) yc9Var.a;
                wnc wncVar = (wnc) obj2;
                tnc tncVar = (tnc) wncVar.h.get(i);
                uncVar.a = tncVar;
                uncVar.setContentDescription(tncVar.b);
                uncVar.setAlpha(1.0f);
                uncVar.requestLayout();
                if (wncVar.n0 && (vncVar = wncVar.E) != null && vncVar.B(i)) {
                    z5 = true;
                }
                uncVar.setReordering(z5);
                break;
        }
    }

    @Override // bc9
    public final void v(yc9 yc9Var, int i, List list) {
        int i2;
        boolean contains;
        switch (this.c) {
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) this.e;
                ArrayList arrayList = proxyListActivity.F;
                int i3 = yc9Var.f;
                View view = yc9Var.a;
                if (i3 == 5 && !list.isEmpty()) {
                    z19 z19Var = (z19) view;
                    if (list.contains(1) && (contains = arrayList.contains(proxyListActivity.G.get(i - proxyListActivity.n))) != z19Var.h) {
                        z19Var.h = contains;
                        z19Var.f.a(contains, true);
                    }
                    if (list.contains(2)) {
                        z19Var.a(!arrayList.isEmpty(), true);
                        break;
                    }
                } else if (yc9Var.f != 3 || !list.contains(0)) {
                    t(yc9Var, i);
                    break;
                } else {
                    zpb zpbVar = (zpb) view;
                    i2 = proxyListActivity.useProxyRow;
                    if (i != i2) {
                        if (i == proxyListActivity.w) {
                            zpbVar.setChecked(vja.W0);
                            break;
                        }
                    } else {
                        zpbVar.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
            default:
                super.v(yc9Var, i, list);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [v72] */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        int i2;
        View mi5Var;
        int i3;
        View view;
        View view2;
        FrameLayout frameLayout2;
        View view3;
        View mi5Var2;
        ysb ysbVar;
        ysb ysbVar2;
        ysb ysbVar3;
        ysb ysbVar4;
        ysb ysbVar5;
        View zpbVar;
        uc8 uc8Var;
        ViewGroup viewGroup2;
        View ohaVar;
        FrameLayout frameLayout3;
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
                if (i == 0) {
                    frameLayout = new mi5(context);
                } else if (i == 1) {
                    frameLayout = new zpb(context);
                } else if (i == 2) {
                    trb trbVar = new trb(context);
                    trbVar.setCanDisable(true);
                    frameLayout = trbVar;
                } else {
                    frameLayout = new lqb(context);
                }
                frameLayout.setLayoutParams(new kc9(-1, -2));
                return new db9(frameLayout);
            case 1:
                Context context2 = (Context) obj2;
                b82 b82Var = (b82) obj;
                boolean z = b82Var.J;
                ysb ysbVar6 = b82Var.c;
                switch (i) {
                    case 0:
                        i2 = -2;
                        mi5Var = new mi5((Context) obj2, ctb.L6, 21, 15, false, b82Var.c);
                        break;
                    case 1:
                        i2 = -2;
                        View ohaVar2 = new oha(context2, (mm9) null);
                        new co2(new ColorDrawable(ctb.v0(ctb.a7, ysbVar6)), ctb.W0(context2, R.drawable.greydivider, ctb.b7)).x = true;
                        mi5Var = ohaVar2;
                        break;
                    case 2:
                        i2 = -2;
                        mi5Var = new lqb(context2, ysbVar6);
                        break;
                    case 3:
                        i2 = -2;
                        mi5Var = new vpb(context2, ysbVar6);
                        break;
                    case 4:
                    case 11:
                        i2 = -2;
                        w72 w72Var = new w72(this, (Context) obj2, b82Var.U ? 1 : 0, b82Var.c, i);
                        if (i == 11 && !z) {
                            w72Var.setTextRight(98);
                            nl8 b6 = w72Var.b();
                            final boolean z2 = false ? 1 : 0;
                            b6.setOnClickListener(new View.OnClickListener(this) { // from class: v72
                                public final /* synthetic */ c30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b7 = z2;
                                    c30 c30Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((b82) c30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((b82) c30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((b82) c30Var.e).l0(view4, (om8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        w72Var.e();
                        w72Var.setIconsColor(ctb.o7);
                        w72Var.c(new x72(this, w72Var, i));
                        mi5Var = w72Var;
                        break;
                    case 5:
                    default:
                        i3 = -2;
                        z72 z72Var = new z72(this, (Context) obj2, b82Var.U ? 1 : 0, new View.OnClickListener(this) { // from class: v72
                            public final /* synthetic */ c30 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view4) {
                                byte b7 = b4;
                                c30 c30Var = this.b;
                                switch (b7) {
                                    case 0:
                                        ((b82) c30Var.e).s0(-2);
                                        break;
                                    case 1:
                                        ((b82) c30Var.e).s0(-3);
                                        break;
                                    default:
                                        ((b82) c30Var.e).l0(view4, (om8) view4.getParent(), true);
                                        break;
                                }
                            }
                        }, b82Var.c);
                        if (!z) {
                            z72Var.setTextRight(nr7.V1);
                            z72Var.b().setOnClickListener(new fc1((Object) this, (Object) z72Var, (byte) 12));
                        }
                        int i4 = ctb.o7;
                        z72Var.setIconsColor(i4);
                        qh2 qh2Var = z72Var.r;
                        if (qh2Var != null) {
                            qh2Var.getCheckBoxBase().i(gl.M(6.0f));
                            CheckBoxBase checkBoxBase = qh2Var.getCheckBoxBase();
                            float f = z72Var.a.e;
                            if (checkBoxBase.w != f) {
                                checkBoxBase.w = f;
                                checkBoxBase.b();
                            }
                        }
                        z72Var.getCheckBox().b(-1, i4, ctb.k7);
                        z72Var.c(new cz(this, z72Var, b4));
                        z72Var.setShowNextButton(true);
                        EditTextBoldCursor textView = z72Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new gf(this, z72Var, b4));
                        textView.setOnKeyListener(new w6(z72Var, b4));
                        view = z72Var;
                        i2 = i3;
                        mi5Var = view;
                        break;
                    case 6:
                        i2 = -2;
                        mi5Var = new zpb(context2, ysbVar6);
                        break;
                    case 7:
                        i2 = -2;
                        y72 y72Var = new y72(this, context2, b82Var.U ? 1 : 0);
                        y72Var.e();
                        if (!z) {
                            y72Var.setTextRight(98);
                            y72Var.b().setOnClickListener(new View.OnClickListener(this) { // from class: v72
                                public final /* synthetic */ c30 b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view4) {
                                    byte b7 = b5;
                                    c30 c30Var = this.b;
                                    switch (b7) {
                                        case 0:
                                            ((b82) c30Var.e).s0(-2);
                                            break;
                                        case 1:
                                            ((b82) c30Var.e).s0(-3);
                                            break;
                                        default:
                                            ((b82) c30Var.e).l0(view4, (om8) view4.getParent(), true);
                                            break;
                                    }
                                }
                            });
                        }
                        y72Var.setIconsColor(ctb.o7);
                        y72Var.c(new cz(this, y72Var, b5));
                        mi5Var = y72Var;
                        break;
                    case 8:
                        i3 = -2;
                        View u72Var = new u72(context2, false ? 1 : 0);
                        u72Var.setTag(-33024);
                        view = u72Var;
                        i2 = i3;
                        mi5Var = view;
                        break;
                    case 9:
                        i3 = -2;
                        View sbVar = new sb(b2, context2, this);
                        sbVar.setTag(-33024);
                        view = sbVar;
                        i2 = i3;
                        mi5Var = view;
                        break;
                    case 10:
                        i3 = -2;
                        mm8 mm8Var = new mm8(context2, ysbVar6);
                        mm8Var.getCheckBox().setIcon(R.drawable.permission_locked);
                        view = mm8Var;
                        i2 = i3;
                        mi5Var = view;
                        break;
                }
                return sw6.h(mi5Var, mi5Var, -1, i2);
            case 2:
                Context context3 = (Context) obj2;
                if (i == 0) {
                    zpb zpbVar2 = new zpb(context3);
                    zpbVar2.d(ctb.g6, ctb.O6, ctb.P6, ctb.Q6, ctb.R6);
                    zpbVar2.setTypeface(gl.o());
                    zpbVar2.setHeight(56);
                    view2 = zpbVar2;
                } else if (i == 1) {
                    view2 = new oha(context3, (mm9) null);
                } else if (i == 2) {
                    view2 = new mi5(context3);
                } else if (i != 3) {
                    view2 = i != 4 ? new lqb(context3) : new zs7(context3);
                } else {
                    yra yraVar = new yra(context3, null);
                    yraVar.setCallback(new ku2(this, (byte) 14));
                    view2 = yraVar;
                }
                return sw6.h(view2, view2, -1, -2);
            case 3:
                Context context4 = (Context) obj2;
                View vpbVar = i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new vpb(context4) : new zs7(context4) : new lqb(context4) : new zpb(context4) : new mi5(context4, 22) : new trb(context4) : new oha(context4, (mm9) null);
                return sw6.h(vpbVar, vpbVar, -1, -2);
            case 4:
                return new db9(new ei4((gi4) obj, (Context) obj2));
            case 5:
                sx0 sx0Var = new sx0(0, null, (Activity) obj2);
                sx0Var.setBackground(null);
                sx0Var.setLayoutParams(new kc9(-1, -2));
                return new db9(sx0Var);
            case 6:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                int F = yo8.F(yo8.G(3)[i]);
                if (F == 1) {
                    frameLayout2 = new mi5(launchActivity);
                } else if (F != 2) {
                    frameLayout2 = new ad(launchActivity, null);
                } else {
                    jn4 jn4Var = new jn4(launchActivity);
                    jn4Var.setWillNotDraw(false);
                    TextPaint textPaint = new TextPaint(1);
                    jn4Var.h = textPaint;
                    textPaint.setTextSize(gl.M(16.0f));
                    o3a o3aVar = new o3a(launchActivity);
                    jn4Var.a = o3aVar;
                    o3aVar.setReportChanges(true);
                    o3aVar.setDelegate(new uh4(jn4Var, b4));
                    o3aVar.setImportantForAccessibility(2);
                    jn4Var.addView(o3aVar, uxe.d(-1, 38.0f, 83, 5.0f, 29.0f, 47.0f, 0.0f));
                    frameLayout2 = jn4Var;
                }
                frameLayout2.setLayoutParams(new kc9(-1, -2));
                return new db9(frameLayout2);
            case 7:
                Context context5 = (Context) obj2;
                if (i == 0) {
                    View mi5Var3 = new mi5(context5);
                    aub.h(ctb.d6, null, mi5Var3);
                    view3 = mi5Var3;
                } else if (i == 1) {
                    gqb gqbVar = new gqb(context5);
                    gqbVar.setMultilineDetail(true);
                    aub.h(ctb.d6, null, gqbVar);
                    view3 = gqbVar;
                } else if (i == 2) {
                    view3 = new oha(context5, (mm9) null);
                } else if (i != 3) {
                    view3 = new lqb(context5);
                } else {
                    View trbVar2 = new trb(context5);
                    aub.h(ctb.d6, null, trbVar2);
                    view3 = trbVar2;
                }
                return sw6.h(view3, view3, -1, -2);
            case 8:
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) obj;
                Context context6 = (Context) obj2;
                if (i == 0) {
                    ysbVar = ((e) notificationsSettingsActivity).resourceProvider;
                    mi5Var2 = new mi5(context6, ysbVar);
                } else if (i == 1) {
                    ysbVar2 = ((e) notificationsSettingsActivity).resourceProvider;
                    mi5Var2 = new zpb(context6, ysbVar2);
                } else if (i == 2) {
                    mi5Var2 = new gqb(context6);
                } else if (i == 3) {
                    ysbVar3 = ((e) notificationsSettingsActivity).resourceProvider;
                    mi5Var2 = new zs7((Context) obj2, 21, 64, true, ysbVar3);
                } else if (i == 4) {
                    mi5Var2 = new oha(context6, (mm9) null);
                } else if (i != 5) {
                    ysbVar5 = ((e) notificationsSettingsActivity).resourceProvider;
                    mi5Var2 = new lqb(context6, ysbVar5);
                } else {
                    ysbVar4 = ((e) notificationsSettingsActivity).resourceProvider;
                    mi5Var2 = new trb(0, ysbVar4, context6);
                }
                return new db9(mi5Var2);
            case 9:
                Context context7 = (Context) obj2;
                if (i == 0) {
                    zpbVar = new zpb(context7);
                } else if (i == 1) {
                    zpbVar = new trb(context7);
                } else if (i == 3) {
                    zpbVar = new mi5(context7);
                } else if (i != 4) {
                    zpbVar = new lqb(context7);
                } else {
                    zpbVar = new a38(context7);
                    zpbVar.setTag(-33024);
                }
                return new db9(zpbVar);
            case 10:
                Context context8 = (Context) obj2;
                wd8 wd8Var = new wd8(context8);
                wd8Var.e = new Paint();
                wd8Var.b = new ir6[4];
                wd8Var.a = new ud8[4];
                for (int i5 = 0; i5 < 4; i5++) {
                    wd8Var.a[i5] = new ud8(wd8Var, context8);
                    wd8Var.addView(wd8Var.a[i5]);
                    wd8Var.a[i5].setVisibility(4);
                    wd8Var.a[i5].setTag(Integer.valueOf(i5));
                    wd8Var.a[i5].setOnClickListener(new xu7(wd8Var, (byte) 14));
                }
                wd8Var.setDelegate(new d38(this, b3));
                return new db9(wd8Var);
            case 11:
                Context context9 = (Context) obj2;
                if (i == 0) {
                    ysb ysbVar7 = ((ld8) obj).J0;
                    wc8 wc8Var = new wc8(context9);
                    wc8Var.e = new g87(wc8Var, (byte) 9);
                    TextView textView2 = new TextView(context9);
                    wc8Var.a = textView2;
                    textView2.setGravity(5);
                    textView2.setTextColor(-1);
                    textView2.setTextSize(1, 12.0f);
                    textView2.setMaxLines(1);
                    textView2.setSingleLine(true);
                    textView2.setEllipsize(TextUtils.TruncateAt.END);
                    wc8Var.addView(textView2, uxe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    TextView textView3 = new TextView(context9);
                    wc8Var.b = textView3;
                    aub.X(textView3, ctb.qg, ysbVar7);
                    textView3.setTextSize(1, 12.0f);
                    textView3.setGravity(5);
                    textView3.setSingleLine(true);
                    wc8Var.addView(textView3, uxe.d(80, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
                    yc8 yc8Var = new yc8(context9);
                    Paint paint = new Paint();
                    yc8Var.a = paint;
                    Paint paint2 = new Paint(1);
                    yc8Var.b = paint2;
                    yc8Var.c = gl.M(16.0f);
                    yc8Var.d = 0;
                    yc8Var.e = 0.0f;
                    yc8Var.f = false;
                    paint.setColor(-11711155);
                    paint2.setColor(-1);
                    wc8Var.c = yc8Var;
                    wc8Var.addView(yc8Var, uxe.d(-1, 40.0f, 19, 96.0f, 0.0f, 24.0f, 0.0f));
                    wc8Var.setSeekBarDelegate(new d38((Object) this, (byte) 5));
                    uc8Var = wc8Var;
                } else {
                    uc8 uc8Var2 = new uc8(context9);
                    uc8Var2.setOnClickListener(new xu7(this, (byte) 12));
                    uc8Var = uc8Var2;
                }
                return new db9(uc8Var);
            case 12:
                td8 td8Var = (td8) obj;
                boolean z3 = td8Var.s0;
                Context context10 = (Context) obj2;
                if (i == 0) {
                    mc8 mc8Var = new mc8(context10, null);
                    mc8Var.setDelegate(new qd8(this));
                    mc8Var.getCheckFrame().setVisibility(td8Var.U == 0 ? (byte) 0 : (byte) 8);
                    viewGroup2 = mc8Var;
                } else if (i == 1) {
                    ViewGroup frameLayout4 = new FrameLayout(context10);
                    frameLayout4.setLayoutParams(new kc9(-1, -2));
                    RadialProgressView radialProgressView = new RadialProgressView(context10, null);
                    radialProgressView.setProgressColor(-11371101);
                    frameLayout4.addView(radialProgressView, uxe.c(-1.0f, -1));
                    viewGroup2 = frameLayout4;
                } else if (i == 2) {
                    viewGroup2 = new xja(1, null, context10);
                } else if (i != 3) {
                    oq3 oq3Var = new oq3(context10, null);
                    oq3Var.setForceDarkTheme(z3);
                    viewGroup2 = oq3Var;
                } else {
                    vpb vpbVar2 = new vpb(23, context10, true);
                    vpbVar2.setLayoutParams(new kc9(-1, -2));
                    viewGroup2 = vpbVar2;
                    if (z3) {
                        aub.W(vpbVar2.a, td8Var.w0, null);
                        aub.s(vpbVar2.e, ctb.ih, null, PorterDuff.Mode.MULTIPLY);
                        viewGroup2 = vpbVar2;
                    }
                }
                return new db9(viewGroup2);
            case 13:
                Context context11 = (Context) obj2;
                yd8 yd8Var = new yd8(context11);
                yd8Var.setWillNotDraw(false);
                ne0 ne0Var = new ne0(context11);
                yd8Var.a = ne0Var;
                ne0Var.setRoundRadius(gl.M(4.0f));
                yd8Var.addView(ne0Var, uxe.c(-1.0f, -1));
                FrameLayout frameLayout5 = new FrameLayout(context11);
                yd8Var.b = frameLayout5;
                yd8Var.addView(frameLayout5, uxe.e(42, 42, 53));
                xd8 xd8Var = new xd8(context11);
                yd8Var.e = xd8Var;
                xd8Var.setWillNotDraw(false);
                xd8Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
                yd8Var.addView(xd8Var, uxe.e(-1, 16, 83));
                xd8Var.addView(of4.k(context11, R.drawable.ic_video), uxe.e(-2, -2, 19));
                TextView textView4 = new TextView(context11);
                yd8Var.d = textView4;
                textView4.setTextColor(-1);
                textView4.setTextSize(1, 12.0f);
                textView4.setImportantForAccessibility(2);
                xd8Var.addView(textView4, uxe.d(-2, -2.0f, 19, 18.0f, -0.7f, 0.0f, 0.0f));
                qh2 qh2Var2 = new qh2(24, null, context11);
                yd8Var.c = qh2Var2;
                qh2Var2.setDrawBackgroundAsArc(11);
                qh2Var2.b(ctb.W9, ctb.X9, ctb.V9);
                yd8Var.addView(qh2Var2, uxe.d(26, 26.0f, 51, 55.0f, 4.0f, 0.0f, 0.0f));
                qh2Var2.setVisibility(0);
                yd8Var.setFocusable(true);
                frameLayout5.setOnClickListener(new xu7(this, (byte) 16));
                return new db9(yd8Var);
            case 14:
                Context context12 = (Context) obj2;
                if (i == 0) {
                    ohaVar = new oha(context12, (mm9) null);
                } else if (i == 1) {
                    ohaVar = new trb(context12);
                    aub.h(ctb.d6, null, ohaVar);
                } else if (i == 2) {
                    ohaVar = new mi5(context12);
                    aub.h(ctb.d6, null, ohaVar);
                } else if (i == 3) {
                    ohaVar = new zpb(context12);
                    aub.h(ctb.d6, null, ohaVar);
                } else if (i == 4) {
                    ohaVar = new lqb(context12);
                } else if (i != 6) {
                    ohaVar = new z19((ProxyListActivity) obj, context12);
                    aub.h(ctb.d6, null, ohaVar);
                } else {
                    ohaVar = new yra(context12, null);
                    aub.h(ctb.d6, null, ohaVar);
                }
                return sw6.h(ohaVar, ohaVar, -1, -2);
            case 15:
                Context context13 = (Context) obj2;
                dpa dpaVar = (dpa) obj;
                if (i != 0) {
                    FrameLayout aw8Var = new aw8(context13, r11);
                    aw8Var.setWillNotDraw(false);
                    TextView textView5 = new TextView(context13);
                    dpaVar.k1 = textView5;
                    aub.X(textView5, ctb.J5, dpaVar.H0);
                    dpaVar.k1.setTextSize(1, 14.0f);
                    dpaVar.k1.setGravity(17);
                    dpaVar.k1.setPadding(0, 0, 0, gl.M(8.0f));
                    aw8Var.addView(dpaVar.k1, uxe.c(40.0f, -1));
                    frameLayout3 = aw8Var;
                } else {
                    frameLayout3 = new apa(54, dpaVar.H0, context13, false);
                }
                return new db9(frameLayout3);
            case 16:
                return new db9(new bkb((ckb) obj, ((ckb) obj2).getContext()));
            case 17:
                Context context14 = (Context) obj2;
                View tg3Var = i == 0 ? new tg3(context14, false) : new ae6(context14);
                tg3Var.setLayoutParams(new kc9(-1, -2));
                return new db9(tg3Var);
            default:
                return new db9(new unc((wnc) obj, (Context) obj2));
        }
    }

    @Override // bc9
    public final void y(yc9 yc9Var) {
        int i;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 1:
                b82 b82Var = (b82) obj;
                xl8 xl8Var = b82Var.z1;
                boolean z = b82Var.J;
                int i2 = yc9Var.f;
                View view = yc9Var.a;
                if (i2 != 4) {
                    if (i2 != 11) {
                        if (i2 != 5) {
                            if (i2 == 7) {
                                om8 om8Var = (om8) view;
                                om8Var.setTag(1);
                                CharSequence charSequence = b82Var.e0;
                                om8Var.o(charSequence != null ? charSequence : "", ve6.M0(2131754467, null), false);
                                om8Var.setTag(null);
                                if (!z) {
                                    om8Var.e.a(xl8Var.b(-3), false);
                                }
                                b82Var.w0(yc9Var.b(), view);
                                break;
                            }
                        } else {
                            int b2 = yc9Var.b();
                            om8 om8Var2 = (om8) view;
                            om8Var2.setTag(1);
                            om8Var2.a.a(b82Var.n0, false);
                            int i3 = b2 - b82Var.F0;
                            om8Var2.o(b82Var.W[i3], ve6.M0(z ? 2131743700 : 2131747493, null), true);
                            om8Var2.setTag(null);
                            if (b82Var.w0 == b2) {
                                EditTextBoldCursor textView = om8Var2.getTextView();
                                textView.requestFocus();
                                b82Var.d.w(textView);
                                b82Var.w0 = -1;
                            }
                            if (!z) {
                                om8Var2.e.a(xl8Var.b(i3), false);
                            }
                            b82Var.w0(b2, view);
                            break;
                        }
                    } else {
                        om8 om8Var3 = (om8) view;
                        om8Var3.setTag(1);
                        CharSequence charSequence2 = b82Var.d0;
                        om8Var3.o(charSequence2 != null ? charSequence2 : "", ve6.M0(2131746168, null), false);
                        om8Var3.setTag(null);
                        om8Var3.e.a(xl8Var.b(-2), false);
                        b82Var.w0(yc9Var.b(), view);
                        break;
                    }
                } else {
                    om8 om8Var4 = (om8) view;
                    om8Var4.setTag(1);
                    CharSequence charSequence3 = b82Var.c0;
                    om8Var4.o(charSequence3 != null ? charSequence3 : "", ve6.M0(z ? 2131743698 : 2131746167, null), true);
                    om8Var4.setTag(null);
                    b82Var.w0(yc9Var.b(), view);
                    break;
                }
                break;
            case 3:
                if (yc9Var.f == 3) {
                    zpb zpbVar = (zpb) yc9Var.a;
                    int b3 = yc9Var.b();
                    DataSettingsActivity dataSettingsActivity = (DataSettingsActivity) obj;
                    if (b3 != dataSettingsActivity.F) {
                        if (b3 != dataSettingsActivity.E) {
                            if (b3 != dataSettingsActivity.G) {
                                if (b3 != dataSettingsActivity.H) {
                                    if (b3 != dataSettingsActivity.K) {
                                        if (b3 == dataSettingsActivity.L) {
                                            boolean z2 = vja.a;
                                            zpbVar.setChecked(mb6.e(1024));
                                            break;
                                        }
                                    } else {
                                        boolean z3 = vja.a;
                                        zpbVar.setChecked(mb6.e(2048));
                                        break;
                                    }
                                } else {
                                    zpbVar.setChecked(vja.z0);
                                    break;
                                }
                            } else {
                                zpbVar.setChecked(vja.y0);
                                break;
                            }
                        } else {
                            zpbVar.setChecked(vja.x0);
                            break;
                        }
                    } else {
                        zpbVar.setChecked(vja.A0);
                        break;
                    }
                }
                break;
            case 14:
                ProxyListActivity proxyListActivity = (ProxyListActivity) obj;
                if (yc9Var.f == 3) {
                    zpb zpbVar2 = (zpb) yc9Var.a;
                    int b4 = yc9Var.b();
                    i = proxyListActivity.useProxyRow;
                    if (b4 != i) {
                        if (b4 == proxyListActivity.w) {
                            zpbVar2.setChecked(vja.W0);
                            break;
                        }
                    } else {
                        zpbVar2.setChecked(proxyListActivity.d);
                        break;
                    }
                }
                break;
        }
    }

    @Override // bc9
    public final void z(yc9 yc9Var) {
        switch (this.c) {
            case 1:
                b82 b82Var = (b82) this.e;
                int i = yc9Var.f;
                if (i == 4 || i == 11 || i == 5) {
                    EditTextBoldCursor textView = ((om8) yc9Var.a).getTextView();
                    if (textView.isFocused()) {
                        if (b82Var.U) {
                            t72 t72Var = b82Var.O;
                            if (t72Var != null) {
                                t72Var.f();
                            }
                            b82Var.n0(true);
                        }
                        b82Var.s1 = null;
                        textView.clearFocus();
                        b82Var.d.j(textView);
                        break;
                    }
                }
                break;
        }
    }

    public c30(kn4 kn4Var, LaunchActivity launchActivity) {
        this.c = (byte) 6;
        this.e = kn4Var;
        this.d = launchActivity;
    }

    public /* synthetic */ c30(Object obj, Object obj2, byte b) {
        this.c = b;
        this.e = obj;
        this.d = obj2;
    }

    public c30(ProxyListActivity proxyListActivity, Context context) {
        this.c = (byte) 14;
        this.e = proxyListActivity;
        this.d = context;
        C(true);
    }
}
