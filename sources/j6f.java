// default package

import java.io.Serializable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class j6f {
    public static ilb a(ilb ilbVar) {
        return !(ilbVar instanceof klb) ? ilbVar instanceof jlb ? ilbVar : ilbVar instanceof Serializable ? new jlb(ilbVar) : new klb(ilbVar) : ilbVar;
    }
}
