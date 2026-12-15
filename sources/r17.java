// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.IOException;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class r17 extends lg9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ s17 r;

    public r17(s17 s17Var) {
        this.r = s17Var;
        Context context = s17Var.n;
        this.d = LayoutInflater.from(context);
        this.e = x4f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = x4f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = x4f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = x4f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        s17 s17Var = this.r;
        arrayList.add(new p17(s17Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = s17Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new p17((p27) obj));
        }
        f();
    }

    @Override // lg9
    public final int b() {
        return this.c.size();
    }

    @Override // lg9
    public final int d(int i) {
        return ((p17) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        p17 p17Var = (p17) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((o17) hh9Var).v.setText(p17Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        q17 q17Var = (q17) hh9Var;
        p27 p27Var = (p27) p17Var.a;
        View view = q17Var.v;
        view.setVisibility(0);
        q17Var.x.setVisibility(4);
        view.setOnClickListener(new tf3(q17Var, p27Var, b));
        q17Var.y.setText(p27Var.d);
        ImageView imageView = q17Var.w;
        r17 r17Var = q17Var.z;
        Uri uri = p27Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(r17Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = p27Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? p27Var.e() ? r17Var.n : r17Var.e : r17Var.h : r17Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new q17(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            vrb.a();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        o17 o17Var = new o17(inflate);
        o17Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return o17Var;
    }
}
