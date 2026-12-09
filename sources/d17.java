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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d17 extends mf9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public final /* synthetic */ e17 r;

    public d17(e17 e17Var) {
        this.r = e17Var;
        Context context = e17Var.n;
        this.d = LayoutInflater.from(context);
        this.e = y2f.d(context, R.attr.mediaRouteDefaultIconDrawable);
        this.f = y2f.d(context, R.attr.mediaRouteTvIconDrawable);
        this.h = y2f.d(context, R.attr.mediaRouteSpeakerIconDrawable);
        this.n = y2f.d(context, R.attr.mediaRouteSpeakerGroupIconDrawable);
        D();
    }

    public final void D() {
        ArrayList arrayList = this.c;
        arrayList.clear();
        e17 e17Var = this.r;
        arrayList.add(new b17(e17Var.n.getString(R.string.mr_chooser_title)));
        ArrayList arrayList2 = e17Var.s;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(new b17((b27) obj));
        }
        f();
    }

    @Override // mf9
    public final int b() {
        return this.c.size();
    }

    @Override // mf9
    public final int d(int i) {
        return ((b17) this.c.get(i)).b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        Drawable createFromStream;
        int d = d(i);
        b17 b17Var = (b17) this.c.get(i);
        byte b = 1;
        if (d == 1) {
            ((a17) ig9Var).v.setText(b17Var.a.toString());
            return;
        }
        if (d != 2) {
            Log.w("RecyclerAdapter", "Cannot bind item to ViewHolder because of wrong view type");
            return;
        }
        c17 c17Var = (c17) ig9Var;
        b27 b27Var = (b27) b17Var.a;
        View view = c17Var.v;
        view.setVisibility(0);
        c17Var.x.setVisibility(4);
        view.setOnClickListener(new if3(c17Var, b27Var, b));
        c17Var.y.setText(b27Var.d);
        ImageView imageView = c17Var.w;
        d17 d17Var = c17Var.z;
        Uri uri = b27Var.f;
        if (uri != null) {
            try {
                createFromStream = Drawable.createFromStream(d17Var.r.n.getContentResolver().openInputStream(uri), null);
            } catch (IOException e) {
                Log.w("RecyclerAdapter", "Failed to load " + uri, e);
            }
        }
        int i2 = b27Var.n;
        createFromStream = i2 != 1 ? i2 != 2 ? b27Var.e() ? d17Var.n : d17Var.e : d17Var.h : d17Var.f;
        imageView.setImageDrawable(createFromStream);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i == 2) {
                return new c17(this, layoutInflater.inflate(R.layout.mr_picker_route_item, viewGroup, false));
            }
            bqb.b();
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.mr_picker_header_item, viewGroup, false);
        a17 a17Var = new a17(inflate);
        a17Var.v = (TextView) inflate.findViewById(R.id.mr_picker_header_name);
        return a17Var;
    }
}
