// default package

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.res.Configuration;
import android.icu.text.DecimalFormatSymbols;
import android.icu.text.RelativeDateTimeFormatter;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.UserManager;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.view.FrameMetrics;
import android.view.PointerIcon;
import android.view.View;
import android.view.Window;
import j$.util.stream.IntStream;
import java.io.File;
import java.util.Locale;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class gk0 {
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    public static IntStream b(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.chars());
        return convert;
    }

    public static IntStream c(CharSequence charSequence) {
        IntStream convert;
        convert = IntStream.VivifiedWrapper.convert(charSequence.codePoints());
        return convert;
    }

    public static Context d(Context context) {
        return context.createDeviceProtectedStorageContext();
    }

    public static LocaleList e(Locale... localeArr) {
        return new LocaleList(localeArr);
    }

    public static String f(File file) {
        try {
            StorageManager storageManager = (StorageManager) a.b.getSystemService("storage");
            StorageVolume storageVolume = storageManager != null ? storageManager.getStorageVolume(file) : null;
            if (storageVolume != null) {
                return storageVolume.getDescription(a.b);
            }
            return null;
        } catch (Exception e) {
            rk4.g(e, true);
            return null;
        }
    }

    public static String g(long j, Locale locale) {
        RelativeDateTimeFormatter.RelativeUnit relativeUnit;
        RelativeDateTimeFormatter relativeDateTimeFormatter = RelativeDateTimeFormatter.getInstance(locale);
        boolean z = j > 0;
        long max = Math.max(1L, Math.round(Math.abs(j) / 1000.0d));
        if (max < 60) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.SECONDS;
        } else if (max < 3600) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.MINUTES;
            max = Math.round(max / 60.0d);
        } else if (max < 86400) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.HOURS;
            max = Math.round(max / 3600.0d);
        } else if (max < 2592000) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.DAYS;
            max = Math.round(max / 86400.0d);
        } else if (max < 31536000) {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.MONTHS;
            max = Math.round(max / 2592000.0d);
        } else {
            relativeUnit = RelativeDateTimeFormatter.RelativeUnit.YEARS;
            max = Math.round(max / 3.1536E7d);
        }
        return relativeDateTimeFormatter.format(max, z ? RelativeDateTimeFormatter.Direction.NEXT : RelativeDateTimeFormatter.Direction.LAST, relativeUnit);
    }

    public static File h(Context context) {
        return context.createDeviceProtectedStorageContext().getCodeCacheDir();
    }

    public static DecimalFormatSymbols i(Locale locale) {
        return DecimalFormatSymbols.getInstance(locale);
    }

    public static LocaleList j(Configuration configuration) {
        return configuration.getLocales();
    }

    public static boolean k(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static void m(View view, String str) {
        int i;
        str.getClass();
        i = 0;
        switch (str) {
            case "col-resize":
            case "ew-resize":
            case "e-resize":
            case "w-resize":
                i = 1014;
                break;
            case "se-resize":
            case "nw-resize":
            case "nwse-resize":
                i = 1017;
                break;
            case "n-resize":
            case "s-resize":
            case "row-resize":
            case "ns-resize":
                i = 1015;
                break;
            case "vertical-text":
                i = 1009;
                break;
            case "progress":
            case "wait":
                i = 1004;
                break;
            case "ne-resize":
            case "sw-resize":
            case "nesw-resize":
                i = 1016;
                break;
            case "pointer":
                i = 1002;
                break;
            case "zoom-in":
                i = 1018;
                break;
            case "cell":
                i = 1006;
                break;
            case "copy":
                i = 1011;
                break;
            case "grab":
                i = 1020;
                break;
            case "help":
                i = 1003;
                break;
            case "move":
            case "all-scroll":
                i = 1013;
                break;
            case "none":
                break;
            case "text":
                i = 1008;
                break;
            case "grabbing":
                i = 1021;
                break;
            case "alias":
                i = 1010;
                break;
            case "not-allowed":
            case "no-drop":
                i = 1012;
                break;
            case "zoom-out":
                i = 1019;
                break;
            case "context-menu":
                i = 1001;
                break;
            case "crosshair":
                i = 1007;
                break;
            default:
                view.setPointerIcon(null);
                return;
        }
        view.setPointerIcon(PointerIcon.getSystemIcon(view.getContext(), i));
    }

    public static void n(Notification.Action.Builder builder, boolean z) {
        builder.setAllowGeneratedReplies(z);
    }

    public static void o(Notification.Builder builder) {
        builder.setRemoteInputHistory(null);
    }

    public static void p(Window window, p36 p36Var) {
        window.removeOnFrameMetricsAvailableListener(p36Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.Window$OnFrameMetricsAvailableListener, p36] */
    public static p36 q(Window window, final jq3 jq3Var) {
        ?? r0 = new Window.OnFrameMetricsAvailableListener() { // from class: p36
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public final void onFrameMetricsAvailable(Window window2, FrameMetrics frameMetrics, int i) {
                jq3.this.a(Long.valueOf(frameMetrics.getMetric(8)));
            }
        };
        window.addOnFrameMetricsAvailableListener(r0, new Handler(Looper.getMainLooper()));
        return r0;
    }
}
