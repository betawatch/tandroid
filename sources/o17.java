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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class o17 extends ig9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ p17 r;

    public o17(p17 p17Var) {
        this.r = p17Var;
        Context context = p17Var.n;
        this.d = LayoutInflater.from(context);
        this.e = t4f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = t4f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = t4f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = t4f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        p17 p17Var = this.r;
        arrayList.add(new m17(p17Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = p17Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new m17((m27) obj));
        }
        f();
    }

    @Override // ig9
    public final int b() {
        return this.c.size();
    }

    @Override // ig9
    public final int d(int i) {
        return ((m17) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        m17 m17Var = (m17) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((l17) eh9Var).v.setText(m17Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        n17 n17Var = (n17) eh9Var;
        m27 m27Var = (m27) m17Var.a;
        View view = n17Var.v;
        view.setVisibility(0);
        n17Var.x.setVisibility(4);
        view.setOnClickListener(new tf3(n17Var, m27Var, b));
        n17Var.y.setText(m27Var.d);
        ImageView imageView = n17Var.w;
        o17 o17Var = n17Var.z;
        Uri uri = m27Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(o17Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = m27Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? m27Var.e() ? o17Var.n : o17Var.e : o17Var.h : o17Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new n17(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            prb.a();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        l17 l17Var = new l17(inflate);
        l17Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return l17Var;
    }
}
