// default package

import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class g4f {
    public static jjb a(jjb jjbVar) {
        return !(jjbVar instanceof ljb) ? jjbVar instanceof kjb ? jjbVar : jjbVar instanceof Serializable ? new kjb(jjbVar) : new ljb(jjbVar) : jjbVar;
    }
}
