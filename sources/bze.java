// default package

import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class bze {
    public static boolean a(LinearLayout linearLayout, MotionEvent motionEvent, int i) {
        float f = i;
        return motionEvent.getX() >= f && motionEvent.getY() >= f && motionEvent.getX() <= ((float) (linearLayout.getWidth() - i)) && motionEvent.getY() <= ((float) (linearLayout.getHeight() - i));
    }

    public static boolean b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        if (str != null) {
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            String trim = (str2 == null ? "" : str2.toLowerCase(locale)).trim();
            if (trim.isEmpty()) {
                return true;
            }
            for (int i = 0; i < lowerCase.length(); i++) {
                if ((i == 0 || Character.isWhitespace(lowerCase.charAt(i - 1))) && lowerCase.startsWith(trim, i)) {
                    return true;
                }
            }
        }
        return false;
    }
}
