// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class mb4 extends kh0 {
    public final ArrayList d;
    public final Bitmap e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mb4(int i, hvb hvbVar, Context context) {
        super(context, hvbVar);
        SparseIntArray sparseIntArray;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.f = i;
        ArrayList arrayList2 = new ArrayList();
        kh7 s1 = kh7.s1(nic.t0);
        if (i == 0) {
            arrayList2.add(new kb4(R.drawable.msg_stories_order, 20, ag6.M0(2131746615, null), ag6.M0(2131746614, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_stealth, 15, ag6.M0(2131746609, null), ag6.M0(2131746608, null)));
            arrayList2.add(new kb4(R.drawable.menu_quality_hd, 25, ag6.M0(2131746613, null), ag6.M0(2131746612, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_views, 16, ag6.M0(2131746607, null), ag6.M0(2131746606, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_timer, 17, ag6.M0(2131746619, null), ag6.M0(2131746618, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_save, 18, ag6.M0(2131746611, null), ag6.M0(2131746610, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_caption, 21, ag6.M0(2131746621, null), ag6.M0(2131746620, null)));
            arrayList2.add(new kb4(R.drawable.msg_stories_link, 19, ag6.M0(2131746617, null), ag6.M0(2131746616, null)));
        } else if (i == 1) {
            sparseIntArray = s1.H0;
            arrayList2.add(new kb4(R.drawable.menu_premium_location, 29, ag6.M0(2131746729, null), ag6.M0(2131746728, null)));
            arrayList2.add(new kb4(R.drawable.menu_premium_clock, 30, ag6.M0(2131746727, null), ag6.M0(2131746726, null)));
            arrayList2.add(new kb4(R.drawable.menu_quickreply, 31, ag6.M0(2131746725, null), ag6.M0(2131746724, null)));
            arrayList2.add(new kb4(R.drawable.menu_feature_status, 32, ag6.M0(2131746733, null), ag6.M0(2131746732, null)));
            arrayList2.add(new kb4(R.drawable.menu_premium_away, 33, ag6.M0(2131746740, null), ag6.M0(2131746739, null)));
            arrayList2.add(new kb4(R.drawable.menu_premium_chatbot, 34, ag6.M0(2131746735, null), ag6.M0(2131746734, null)));
            arrayList2.add(new kb4(R.drawable.menu_feature_intro, 36, ag6.M0(2131746731, null), ag6.M0(2131746730, null)));
            arrayList2.add(new kb4(R.drawable.menu_premium_chatlink, 37, ag6.M0(2131746738, null), ag6.M0(2131746737, null)));
            if (sparseIntArray != null) {
                Collections.sort(arrayList2, new i01(sparseIntArray, (byte) 5));
            }
            arrayList.add(new kb4(0));
            arrayList.addAll(arrayList2);
            arrayList.add(new kb4(2));
            Bitmap createBitmap = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
            this.e = createBitmap;
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setShader(new LinearGradient(0.0f, 0.0f, createBitmap.getWidth(), 0.0f, new int[]{lvb.w0(null, lvb.Ck, false), lvb.w0(null, lvb.Dk, false), lvb.w0(null, lvb.Ek, false), lvb.w0(null, lvb.Fk, false)}, (float[]) null, Shader.TileMode.CLAMP));
            canvas.drawRect(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight(), paint);
        }
        sparseIntArray = null;
        if (sparseIntArray != null) {
        }
        arrayList.add(new kb4(0));
        arrayList.addAll(arrayList2);
        arrayList.add(new kb4(2));
        Bitmap createBitmap2 = Bitmap.createBitmap(arrayList.size(), 1, Bitmap.Config.ARGB_8888);
        this.e = createBitmap2;
        Canvas canvas2 = new Canvas(createBitmap2);
        Paint paint2 = new Paint();
        paint2.setShader(new LinearGradient(0.0f, 0.0f, createBitmap2.getWidth(), 0.0f, new int[]{lvb.w0(null, lvb.Ck, false), lvb.w0(null, lvb.Dk, false), lvb.w0(null, lvb.Ek, false), lvb.w0(null, lvb.Fk, false)}, (float[]) null, Shader.TileMode.CLAMP));
        canvas2.drawRect(0.0f, 0.0f, createBitmap2.getWidth(), createBitmap2.getHeight(), paint2);
    }
}
